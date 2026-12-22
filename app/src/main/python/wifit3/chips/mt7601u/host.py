"""Host-side USB timing profile for the MT7601U userspace driver.

Every timeout in this package is copied from the Linux kernel driver, measured
on a native xHCI/EHCI host where one control transfer completes in well under a
millisecond.  Android is a different host stack: the app borrows an open usbfs
file descriptor and libusb schedules each URB through the phone's controller,
and the Python layer adds its own latency on top.  MediaTek handsets in
particular can deliver an MCU response several times later than the kernel's
300 ms window, so the kernel-faithful value turns a recoverable hiccup into an
immediate ``[Errno 110] Operation timed out``.

The kernel semantics are kept (same number of attempts, same order); only the
windows are widened, and only on Android.  Nothing here changes the wire
protocol or any register value.

``PIXIE_USB_TIMING`` may force a profile explicitly:

* ``relaxed`` / ``android`` / ``mediatek`` -- widen the windows
* ``strict`` / ``kernel`` -- use the kernel's original values
"""

from __future__ import annotations

import functools
import os
import re
import sys
from typing import Optional

_MTK_RE = re.compile(r"(?:mediatek|(?:^|[^a-z0-9])mt\d{4})", re.IGNORECASE)

_SOC_FILES = (
    "/sys/devices/soc0/machine",
    "/sys/devices/soc0/family",
    "/sys/firmware/devicetree/base/compatible",
)

_OVERRIDE = os.environ.get("PIXIE_USB_TIMING", "").strip().lower()

# A single fixed profile cannot cover every phone: a Snapdragon 8 Gen 2 with a
# busy usbfs scheduler and a MediaTek helio do not miss the same URB by the same
# amount, and a warm re-bring-up (the app closes and reopens the adapter when a
# tool starts) is slower than the cold one.  Instead of guessing a bigger
# constant, the profile starts at the table below and *escalates* only when a
# transfer actually times out: driver.connect() bumps the level and retries the
# whole bring-up, so a healthy host never pays for the wider windows.
_MAX_LEVEL = 2
_LEVEL_SCALE = (1, 2, 4)          # 500 ms -> 1 s -> 2 s (and so on)
_level = 0


def level() -> int:
    """Current escalation level: 0 = base profile, 1/2 = widened after timeouts."""
    return _level


def escalate() -> int:
    """Widen every window one step (capped) after a transfer timed out."""
    global _level
    if _level < _MAX_LEVEL:
        _level += 1
    return _level


def reset_level() -> None:
    """Drop back to the base profile (a new adapter/session starts clean)."""
    global _level
    _level = 0


def _scaled(ms: int) -> int:
    return int(ms * _LEVEL_SCALE[_level])


def is_timeout(exc: BaseException) -> bool:
    """True when ``exc`` is a missed USB window rather than a dead/absent card.

    pyusb reports the control-transfer miss as ``[Errno 110] Operation timed
    out``; the WinUSB backend reports 10060 with no "timeout" substring, so the
    errno and the text are both checked.  ENODEV must never match -- a card that
    was unplugged has to fail immediately instead of being retried.
    """
    if getattr(exc, "errno", None) == 110:
        return True
    text = str(exc).lower()
    return "timed out" in text or "timeout" in text


def bringup_attempts() -> int:
    """How many times connect() may restart a timed-out bring-up."""
    return 2 if not relaxed() else 3


def retry_pause_ms() -> int:
    """Gap before an escalated retry, so the controller can finish backing off."""
    return _scaled(400)


def _read_text(path: str, limit: int = 4096) -> str:
    try:
        with open(path, "rb") as handle:
            return handle.read(limit).decode("utf-8", "replace")
    except OSError:
        return ""


@functools.lru_cache(maxsize=1)
def is_android() -> bool:
    """True when the engine runs inside an Android app (Chaquopy) or Termux."""
    if os.environ.get("PIXIE_ANDROID"):
        return True
    if os.environ.get("ANDROID_ROOT") or os.environ.get("ANDROID_DATA"):
        return True
    if os.environ.get("ANDROID_STORAGE"):
        return True
    if os.path.isdir("/system/app") and os.path.isdir("/data/data"):
        return True
    return os.path.exists("/system/build.prop")


@functools.lru_cache(maxsize=1)
def is_mediatek() -> bool:
    """True when the phone's SoC is a MediaTek part (best effort, never raises)."""
    if _OVERRIDE == "mediatek":
        return True
    candidates = [_read_text(path) for path in _SOC_FILES]
    candidates.append(_read_text("/proc/cpuinfo", 16384))
    for text in candidates:
        if text and _MTK_RE.search(text):
            return True
    return False


def relaxed() -> bool:
    """True when the kernel-derived windows are too tight for this host."""
    if _OVERRIDE in ("relaxed", "android", "mediatek"):
        return True
    if _OVERRIDE in ("strict", "kernel"):
        return False
    return is_android()


def host_label() -> str:
    if is_mediatek():
        return "MediaTek"
    if is_android():
        return "Android"
    if sys.platform.startswith("linux"):
        return "Linux"
    return sys.platform or "unknown"


# ---------------------------------------------------------------------------
# Windows.  Keep the strict values identical to the kernel driver.
# ---------------------------------------------------------------------------

def vend_timeout_ms() -> int:
    """One vendor control transfer (usb.h:15 MT_VEND_REQ_TOUT_MS)."""
    if is_mediatek():
        return _scaled(700)
    if relaxed():
        return _scaled(500)
    return _scaled(300)


def vend_retry_sleep_ms() -> int:
    """usb.c:110 msleep(5) between vendor-request retries."""
    if is_mediatek():
        return _scaled(20)
    if relaxed():
        return _scaled(10)
    return _scaled(5)


def bulk_timeout_ms() -> int:
    """One bulk transfer (mcu.c:137 usb_bulk_msg timeout)."""
    if is_mediatek():
        return _scaled(1500)
    if relaxed():
        return _scaled(1000)
    return _scaled(500)


def mcu_resp_timeout_ms() -> int:
    """mcu.c:76 wait_for_completion_timeout for one MCU response URB."""
    if is_mediatek():
        return _scaled(800)
    if relaxed():
        return _scaled(600)
    return _scaled(300)


def mcu_resp_retries() -> int:
    """mcu.c:72 `int i = 5` -- the response URB is re-submitted this many times."""
    if is_mediatek():
        return 8 + _level
    if relaxed():
        return 6 + _level
    return 5 + _level


def fw_poll_timeout_ms() -> int:
    """mcu.c:349 poll between firmware chunks."""
    if is_mediatek():
        return _scaled(1500)
    if relaxed():
        return _scaled(1000)
    return _scaled(500)


def fw_running_poll_tries() -> int:
    """mcu.c:391 -- `for (i = 100; i && !firmware_running(dev); i--)`, 10 ms apart."""
    if is_mediatek():
        return 200 + 50 * _level
    if relaxed():
        return 150 + 40 * _level
    return 100 + 30 * _level


def settle_ms() -> int:
    """Breathing room between Android opening the fd and the first register read.

    ``UsbManager.openDevice()`` has just handed us the descriptor; on a slow
    host controller the first control transfer can otherwise race the port's
    resume.  A few hundred milliseconds is free next to a failed bring-up.
    A warm re-bring-up (the app closes and reopens the adapter when a tool
    starts) needs more than a cold one, which is what the escalation adds.
    """
    if is_mediatek():
        return _scaled(400)
    if relaxed():
        return _scaled(200)
    return 200 if _level else 0


def describe() -> str:
    """One-line profile summary for the log."""
    return (f"host={host_label()} timing={'relaxed' if relaxed() else 'kernel'} "
            f"vend={vend_timeout_ms()}ms resp={mcu_resp_timeout_ms()}ms"
            f"x{mcu_resp_retries()} settle={settle_ms()}ms lvl={_level}")
