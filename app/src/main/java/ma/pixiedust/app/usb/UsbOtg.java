package ma.pixiedust.app.usb;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.usb.UsbConfiguration;
import android.hardware.usb.UsbConstants;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbDeviceConnection;
import android.hardware.usb.UsbEndpoint;
import android.hardware.usb.UsbInterface;
import android.hardware.usb.UsbManager;
import android.os.Build;
import android.util.Log;

import androidx.core.content.ContextCompat;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

import ma.pixiedust.app.core.Data;

/**
 * OTG plumbing: device discovery, runtime permission and the single open
 * {@link UsbDeviceConnection} whose file descriptor the Python engine borrows.
 */
public final class UsbOtg {

    private static final String TAG = "PixieDust";

    public static final String ACTION_USB_PERMISSION = "ma.pixiedust.app.USB_PERMISSION";

    public static final class Opened {
        public final UsbDeviceConnection connection;
        public final int fd;

        Opened(UsbDeviceConnection connection, int fd) {
            this.connection = connection;
            this.fd = fd;
        }
    }

    private final Context context;
    private final UsbManager manager;
    private final Object lock = new Object();

    private UsbDeviceConnection connection;
    private UsbDevice connectedDevice;
    private boolean registered;

    private volatile CountDownLatch permissionLatch;
    private volatile UsbDevice permissionDevice;
    private volatile Runnable detachListener;
    private volatile Runnable attachListener;
    private final AtomicInteger permissionRequestSeq = new AtomicInteger(1);

    private final BroadcastReceiver receiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context ctx, Intent intent) {
            String action = intent == null ? null : intent.getAction();
            if (action == null) {
                return;
            }
            if (ACTION_USB_PERMISSION.equals(action)) {
                UsbDevice device = getDevice(intent);
                UsbDevice pending = permissionDevice;
                // A stale broadcast for a different device must not wake up the
                // request that is waiting for its own adapter.
                if (pending != null && device != null && !sameDevice(pending, device)) {
                    Log.i(TAG, "USB permission result ignored for unrelated device: "
                            + describeForLog(device));
                    return;
                }
                boolean granted = intent.getBooleanExtra(
                        UsbManager.EXTRA_PERMISSION_GRANTED, false);
                if (!granted && device != null) {
                    granted = hasPermission(device);
                }
                Log.i(TAG, "USB permission " + (granted ? "granted" : "denied")
                        + " for " + describeForLog(device != null ? device : pending));
                CountDownLatch latch = permissionLatch;
                if (latch != null) {
                    latch.countDown();
                }
            } else if (UsbManager.ACTION_USB_DEVICE_DETACHED.equals(action)) {
                UsbDevice gone = getDevice(intent);
                Log.i(TAG, "USB detached: " + describeForLog(gone));
                UsbDevice pending = permissionDevice;
                if (pending != null && (gone == null || sameDevice(pending, gone))) {
                    permissionDevice = null;
                    CountDownLatch latch = permissionLatch;
                    if (latch != null) {
                        latch.countDown();
                    }
                }
                boolean active;
                synchronized (lock) {
                    active = connection != null && connectedDevice != null
                            && (gone == null || sameDevice(connectedDevice, gone));
                }
                if (active) {
                    Runnable listener = detachListener;
                    if (listener != null) {
                        listener.run();
                    }
                } else if (gone != null) {
                    // A flash drive, hub or another accessory leaving the OTG
                    // port must not tear down the Wi-Fi adapter session.
                    Log.i(TAG, "USB detach ignored (not the active adapter): "
                            + describeForLog(gone));
                }
            } else if (UsbManager.ACTION_USB_DEVICE_ATTACHED.equals(action)) {
                // MIUI re-enumerates an MT7601U on a brown-out, so this line is the
                // only way to tell a dropped link from a driver-side timeout.
                UsbDevice added = getDevice(intent);
                Log.i(TAG, "USB attached: " + describeForLog(added));
                Runnable listener = attachListener;
                if (listener != null) {
                    listener.run();
                }
            }
        }
    };

    public UsbOtg(Context context) {
        this.context = context.getApplicationContext();
        this.manager = (UsbManager) this.context.getSystemService(Context.USB_SERVICE);
    }

    public void setDetachListener(Runnable listener) {
        this.detachListener = listener;
    }

    public void setAttachListener(Runnable listener) {
        this.attachListener = listener;
    }

    public void register() {
        if (registered || manager == null) {
            return;
        }
        IntentFilter filter = new IntentFilter();
        filter.addAction(ACTION_USB_PERMISSION);
        filter.addAction(UsbManager.ACTION_USB_DEVICE_ATTACHED);
        filter.addAction(UsbManager.ACTION_USB_DEVICE_DETACHED);
        ContextCompat.registerReceiver(context, receiver, filter, ContextCompat.RECEIVER_EXPORTED);
        registered = true;
    }

    public void unregister() {
        if (!registered) {
            return;
        }
        try {
            context.unregisterReceiver(receiver);
        } catch (IllegalArgumentException ignored) {
            // already gone
        }
        registered = false;
    }

    /**
     * A supported adapter if one is present; otherwise a plausible unknown
     * adapter (vendor-specific device, or a ZeroCD stub waiting to be ejected).
     * Storage, hubs and HID accessories are skipped so a flash drive, dock or
     * mouse cannot hide the phone's own Wi-Fi or pretend to be a radio.
     */
    public UsbDevice findAttached() {
        if (manager == null) {
            return null;
        }
        UsbDevice known = findAdapter();
        if (known != null) {
            return known;
        }
        HashMap<String, UsbDevice> devices;
        try {
            devices = manager.getDeviceList();
        } catch (Exception e) {
            return null;
        }
        UsbDevice best = null;
        for (Map.Entry<String, UsbDevice> entry : devices.entrySet()) {
            UsbDevice device = entry.getValue();
            if (isObviousAccessory(device)
                    && !Adapters.isZeroCdStub(device.getVendorId(), device.getProductId())) {
                continue;
            }
            if (best == null || compareDevices(device, best) < 0) {
                best = device;
            }
        }
        return best;
    }

    /**
     * Only a device this build knows how to drive. A flash drive or a hub on
     * the OTG port must not hide the phone's own Wi-Fi as a radio. When more
     * than one supported adapter is attached, prefer one that already has USB
     * permission and pick deterministically otherwise.
     */
    public UsbDevice findAdapter() {
        if (manager == null) {
            return null;
        }
        try {
            UsbDevice best = null;
            boolean bestPermitted = false;
            for (UsbDevice device : manager.getDeviceList().values()) {
                if (Adapters.find(device.getVendorId(), device.getProductId()) == null) {
                    continue;
                }
                boolean permitted = hasPermission(device);
                if (best == null) {
                    best = device;
                    bestPermitted = permitted;
                    continue;
                }
                if (permitted != bestPermitted) {
                    if (permitted) {
                        best = device;
                        bestPermitted = true;
                    }
                    continue;
                }
                if (compareDevices(device, best) < 0) {
                    best = device;
                }
            }
            return best;
        } catch (Exception ignored) {
            // Treat a failing enumeration as "no adapter".
            return null;
        }
    }

    /** A mass-storage ZeroCD stub (e.g. 0bda:1a2b) that still needs ejecting. */
    public UsbDevice findZeroCdStub() {
        if (manager == null) {
            return null;
        }
        try {
            UsbDevice best = null;
            for (UsbDevice device : manager.getDeviceList().values()) {
                if (!Adapters.isZeroCdStub(device.getVendorId(), device.getProductId())) {
                    continue;
                }
                if (best == null || compareDevices(device, best) < 0) {
                    best = device;
                }
            }
            return best;
        } catch (Exception ignored) {
            return null;
        }
    }

    private static boolean isObviousAccessory(UsbDevice device) {
        int cls = device.getDeviceClass();
        if (cls == UsbConstants.USB_CLASS_MASS_STORAGE
                || cls == UsbConstants.USB_CLASS_HUB
                || cls == UsbConstants.USB_CLASS_HID) {
            return true;
        }
        try {
            for (int i = 0; i < device.getInterfaceCount(); i++) {
                UsbInterface intf = device.getInterface(i);
                if (intf == null) {
                    continue;
                }
                int ic = intf.getInterfaceClass();
                if (ic == UsbConstants.USB_CLASS_MASS_STORAGE
                        || ic == UsbConstants.USB_CLASS_HUB
                        || ic == UsbConstants.USB_CLASS_HID) {
                    return true;
                }
            }
        } catch (Exception ignored) {
            // Fall back to the device class only.
        }
        return false;
    }

    public boolean hasPermission(UsbDevice device) {
        try {
            return device != null && manager != null && manager.hasPermission(device);
        } catch (Exception e) {
            return false;
        }
    }

    /** Requests access and blocks the engine thread until the user answers (or 15 s pass). */
    public boolean awaitPermission(UsbDevice device, long timeoutMs) {
        if (device == null) {
            return false;
        }
        if (hasPermission(device)) {
            return true;
        }
        CountDownLatch latch = new CountDownLatch(1);
        permissionLatch = latch;
        permissionDevice = device;
        try {
            requestPermission(device);
            latch.await(timeoutMs, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            if (permissionLatch == latch) {
                permissionLatch = null;
                permissionDevice = null;
            }
        }
        return hasPermission(device);
    }

    public void requestPermission(UsbDevice device) {
        if (device == null || manager == null) {
            return;
        }
        int flags = PendingIntent.FLAG_UPDATE_CURRENT;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            flags |= PendingIntent.FLAG_MUTABLE;
        }
        Intent intent = new Intent(ACTION_USB_PERMISSION).setPackage(context.getPackageName());
        intent.putExtra(UsbManager.EXTRA_DEVICE, device);
        // A fresh request code per request keeps two permission dialogs (for
        // example Scan waiting for one adapter while Diagnostics asks for
        // another) from sharing one PendingIntent and swallowing each other's
        // result.
        int requestCode = permissionRequestSeq.getAndIncrement();
        PendingIntent pending = PendingIntent.getBroadcast(context, requestCode, intent, flags);
        manager.requestPermission(device, pending);
    }

    /**
     * Sends the SCSI START STOP UNIT (eject) command over the ZeroCD stub's
     * bulk pipe so it re-enumerates as its real Wi-Fi device. Mirrors
     * {@code wifit3.device.zerocd}; requires USB permission.
     */
    public boolean ejectZeroCd(UsbDevice device) {
        if (device == null || manager == null || !hasPermission(device)) {
            return false;
        }
        UsbDeviceConnection conn = null;
        UsbInterface intf = null;
        try {
            conn = manager.openDevice(device);
            if (conn == null) {
                Log.w(TAG, "ZeroCD open failed: " + describeForLog(device));
                return false;
            }
            UsbConfiguration config = device.getConfiguration(0);
            if (config == null || config.getInterfaceCount() == 0) {
                return false;
            }
            intf = config.getInterface(0);
            if (intf == null) {
                return false;
            }
            try {
                conn.setConfiguration(config);
            } catch (Exception ignored) {
                // already configured
            }
            boolean claimed = conn.claimInterface(intf, true);
            Log.i(TAG, "ZeroCD claim iface0 -> " + claimed);
            if (!claimed) {
                return false;
            }
            UsbEndpoint out = null;
            UsbEndpoint in = null;
            for (int i = 0; i < intf.getEndpointCount(); i++) {
                UsbEndpoint ep = intf.getEndpoint(i);
                if (ep == null || ep.getType() != UsbConstants.USB_ENDPOINT_XFER_BULK) {
                    continue;
                }
                if (ep.getDirection() == UsbConstants.USB_DIR_OUT && out == null) {
                    out = ep;
                } else if (ep.getDirection() == UsbConstants.USB_DIR_IN && in == null) {
                    in = ep;
                }
            }
            if (out == null) {
                Log.w(TAG, "ZeroCD: no bulk OUT endpoint on " + describeForLog(device));
                return false;
            }
            byte[] cbw = zeroCdEjectCbw();
            int sent = conn.bulkTransfer(out, cbw, cbw.length, 1500);
            Log.i(TAG, "ZeroCD eject CBW -> " + sent + " bytes");
            if (sent < 0) {
                return false;
            }
            if (in != null) {
                try {
                    byte[] csw = new byte[13];
                    conn.bulkTransfer(in, csw, csw.length, 1000);
                } catch (Exception ignored) {
                    // The stub may drop off the bus before answering.
                }
            }
            return true;
        } catch (Exception e) {
            Log.w(TAG, "ZeroCD eject failed: " + describeForLog(device), e);
            return false;
        } finally {
            if (conn != null) {
                if (intf != null) {
                    try {
                        conn.releaseInterface(intf);
                    } catch (Exception ignored) {
                        // interface may already be gone
                    }
                }
                try {
                    conn.close();
                } catch (Exception ignored) {
                    // nothing useful to do
                }
            }
        }
    }

    /** 31-byte Bulk-Only Mass Storage CBW wrapping SCSI START STOP UNIT (eject). */
    private static byte[] zeroCdEjectCbw() {
        byte[] cbw = new byte[31];
        cbw[0] = 'U';
        cbw[1] = 'S';
        cbw[2] = 'B';
        cbw[3] = 'C';
        // CBW tag 0x77696669 ("wifi"), little-endian.
        cbw[4] = 0x69;
        cbw[5] = 0x66;
        cbw[6] = 0x69;
        cbw[7] = 0x77;
        // Data transfer length = 0, flags = 0, LUN = 0.
        cbw[14] = 6;      // CDB length
        cbw[15] = 0x1B;   // SCSI START STOP UNIT
        cbw[19] = 0x02;   // LoEj = 1, Start = 0
        return cbw;
    }

    public Data.UsbAdapter describe(UsbDevice device) {
        if (device == null) {
            return null;
        }
        Data.UsbAdapter out = new Data.UsbAdapter();
        out.vid = device.getVendorId();
        out.pid = device.getProductId();
        out.deviceName = device.getDeviceName();
        out.hasPermission = hasPermission(device);
        Adapters.Info info = Adapters.find(out.vid, out.pid);
        out.supported = info != null;
        if (info != null) {
            out.chipset = info.chipset;
            out.driverModule = info.chipset.toLowerCase();
            out.productName = info.name;
        } else {
            out.chipset = "?";
            out.driverModule = "auto";
            out.productName = safeProductName(device);
        }
        out.serial = safeSerial(device);
        return out;
    }

    private String safeProductName(UsbDevice device) {
        try {
            String name = device.getProductName();
            return name == null ? "" : name;
        } catch (Exception e) {
            return "";
        }
    }

    private String safeSerial(UsbDevice device) {
        try {
            String serial = device.getSerialNumber();
            return serial == null ? "" : serial;
        } catch (Exception e) {
            return "";
        }
    }

    public Opened open(UsbDevice device) {
        synchronized (lock) {
            close();
            if (device == null || manager == null || !hasPermission(device)) {
                return null;
            }
            UsbDeviceConnection conn;
            try {
                conn = manager.openDevice(device);
            } catch (Exception e) {
                return null;
            }
            if (conn == null) {
                Log.w(TAG, "USB open failed: " + describeForLog(device));
                return null;
            }
            configureAndClaim(conn, device);
            connection = conn;
            connectedDevice = device;
            Log.i(TAG, "USB opened: " + describeForLog(device));
            return new Opened(conn, conn.getFileDescriptor());
        }
    }

    /**
     * Select the configuration and claim every interface before the engine
     * borrows the descriptor.
     *
     * <p>libusb also claims the interfaces on the wrapped fd, so this is a hint
     * rather than a requirement: some MediaTek host controllers only expose the
     * bulk pipes to a file that claimed its interface explicitly, and the
     * engine's claim then reports EBUSY, which it accepts. Claiming every
     * interface with {@code force=true} also detaches any in-kernel Wi-Fi
     * driver the phone may have bound (including on adapters whose radio
     * interface is not interface 0). Every failure here is ignored because the
     * Python side still has its own claim attempt.</p>
     */
    private static void configureAndClaim(UsbDeviceConnection conn, UsbDevice device) {
        try {
            UsbConfiguration configuration = device.getConfiguration(0);
            if (configuration == null) {
                return;
            }
            try {
                conn.setConfiguration(configuration);
            } catch (Exception ignored) {
                // already configured; the call is only a hint
            }
            int count = configuration.getInterfaceCount();
            for (int i = 0; i < count; i++) {
                UsbInterface intf = configuration.getInterface(i);
                if (intf == null) {
                    continue;
                }
                try {
                    boolean claimed = conn.claimInterface(intf, true);
                    Log.i(TAG, "USB claim iface" + intf.getId() + " force=true -> " + claimed);
                } catch (Exception e) {
                    Log.i(TAG, "USB claim iface" + intf.getId() + " failed: " + e);
                }
            }
        } catch (Exception ignored) {
            // libusb will claim the interfaces itself
        }
    }

    private static String describeForLog(UsbDevice device) {
        if (device == null) {
            return "none";
        }
        try {
            return String.format("%04x:%04x %s", device.getVendorId(), device.getProductId(),
                    device.getDeviceName());
        } catch (Exception e) {
            return "unknown";
        }
    }

    private static boolean sameDevice(UsbDevice a, UsbDevice b) {
        if (a == null || b == null) {
            return false;
        }
        String an = a.getDeviceName();
        String bn = b.getDeviceName();
        if (an != null && !an.isEmpty() && bn != null && !bn.isEmpty()) {
            return an.equals(bn);
        }
        return a.getVendorId() == b.getVendorId() && a.getProductId() == b.getProductId();
    }

    private static int compareDevices(UsbDevice a, UsbDevice b) {
        String an = a.getDeviceName() == null ? "" : a.getDeviceName();
        String bn = b.getDeviceName() == null ? "" : b.getDeviceName();
        return an.compareTo(bn);
    }

    public boolean hasConnection() {
        synchronized (lock) {
            return connection != null && connectedDevice != null;
        }
    }

    public boolean isConnectedTo(UsbDevice device) {
        synchronized (lock) {
            if (connection == null || connectedDevice == null || device == null) {
                return false;
            }
            return sameDevice(connectedDevice, device);
        }
    }

    public void close() {
        synchronized (lock) {
            if (connection != null) {
                try {
                    connection.close();
                } catch (Exception ignored) {
                    // nothing useful to do
                }
            }
            connection = null;
            connectedDevice = null;
        }
    }

    private static UsbDevice getDevice(Intent intent) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            return intent.getParcelableExtra(UsbManager.EXTRA_DEVICE, UsbDevice.class);
        }
        //noinspection deprecation
        return intent.getParcelableExtra(UsbManager.EXTRA_DEVICE);
    }
}
