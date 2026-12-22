package ma.pixiedust.app.usb;

import java.util.ArrayList;
import java.util.List;

/**
 * The adapters the bundled driver stack knows how to bring up.
 * <p>
 * Generated from the Python driver catalog
 * ({@code wifit3.device.manager.supported_ids()}, 388 VID:PIDs): the curated
 * retail list first, then every remaining retail ID the bundled drivers
 * claim, grouped by chipset. When a driver gains an ID in Python, mirror
 * it here and in {@code res/xml/device_filter.xml} (decimal VID/PID).
 * IDs with no Python claim were removed: the UI must not call an adapter
 * supported when no bundled driver can bring it up.
 */
public final class Adapters {

    public static final class Info {
        public final int vid;
        public final int pid;
        public final String chipset;
        public final String name;
        public final String bands;

        Info(int vid, int pid, String chipset, String name, String bands) {
            this.vid = vid;
            this.pid = pid;
            this.chipset = chipset;
            this.name = name;
            this.bands = bands;
        }

        public String vidPid() {
            return String.format("%04x:%04x", vid, pid);
        }
    }

    private static final List<Info> ALL = new ArrayList<>();

    static {
        // Curated retail list (kept entries are all claimed in Python).
        ALL.add(new Info(0x148f, 0x5370, "RT5370", "Ralink RT5370", "2.4 GHz"));
        ALL.add(new Info(0x148f, 0x5372, "RT5372", "Ralink RT5372", "2.4/5 GHz"));
        ALL.add(new Info(0x148f, 0x5572, "RT5572", "Ralink RT5572 MIMO", "2.4/5 GHz"));
        ALL.add(new Info(0x148f, 0x3070, "RT3070", "Ralink RT3070 high power", "2.4 GHz"));
        ALL.add(new Info(0x148f, 0x2570, "RT2570", "Ralink RT2570 legacy", "2.4 GHz"));
        ALL.add(new Info(0x148f, 0x7601, "MT7601U", "MediaTek MT7601U (Ralink id)", "2.4 GHz"));
        ALL.add(new Info(0x0e8d, 0x7610, "MT7610U", "MediaTek MT7610U AC600", "2.4/5 GHz"));
        ALL.add(new Info(0x0e8d, 0x7612, "MT7612U", "MediaTek MT7612U AC1200", "2.4/5 GHz"));
        ALL.add(new Info(0x0e8d, 0x7925, "MT7925U", "MediaTek MT7925U Wi-Fi 7", "2.4/5/6 GHz"));
        ALL.add(new Info(0x0cf3, 0x9271, "AR9271", "Atheros AR9271 (AWUS036NHA)", "2.4 GHz"));
        ALL.add(new Info(0x0bda, 0x8187, "RTL8187", "Realtek RTL8187L", "2.4 GHz"));
        ALL.add(new Info(0x0bda, 0xf179, "RTL8188FTV", "Realtek RTL8188FTV", "2.4 GHz"));
        ALL.add(new Info(0x0bda, 0x818b, "RTL8192EU", "Realtek RTL8192EU", "2.4 GHz"));
        ALL.add(new Info(0x0bda, 0x818c, "RTL8192EU", "Realtek RTL8192EU", "2.4 GHz"));
        ALL.add(new Info(0x0bda, 0x8178, "RTL8192CU", "Realtek RTL8192CU (experimental)", "2.4 GHz"));
        ALL.add(new Info(0x0bda, 0x8176, "RTL8188CU", "Realtek RTL8188CU (experimental)", "2.4 GHz"));
        ALL.add(new Info(0x0bda, 0x817f, "RTL8188RU", "ALFA AWUS036NHR (experimental)", "2.4 GHz"));
        ALL.add(new Info(0x0bda, 0x8812, "RTL8812AU", "Realtek RTL8812AU (AWUS036ACH)", "2.4/5 GHz"));
        ALL.add(new Info(0x0bda, 0x8813, "RTL8814AU", "Realtek RTL8814AU AC1900", "2.4/5 GHz"));
        ALL.add(new Info(0x0bda, 0x8822, "RTL8822BU", "Realtek RTL8822BU AC1200", "2.4/5 GHz"));
        ALL.add(new Info(0x0bda, 0xc811, "RTL8811CU", "Realtek RTL8811CU AC600", "2.4/5 GHz"));
        ALL.add(new Info(0x2357, 0x0109, "RTL8192EU", "TP-Link TL-WN823N v2/v3", "2.4 GHz"));
        ALL.add(new Info(0x2357, 0x0107, "RTL8192EU", "TP-Link TL-WN821N v5/v6", "2.4 GHz"));
        ALL.add(new Info(0x2357, 0x0108, "RTL8192EU", "TP-Link TL-WN822N v4", "2.4 GHz"));
        ALL.add(new Info(0x2357, 0x0100, "RTL8192CU", "TP-Link TL-WN8200ND (experimental)", "2.4 GHz"));
        ALL.add(new Info(0x2357, 0x010c, "RTL8188EUS", "TP-Link TL-WN722N v2/v3", "2.4 GHz"));
        ALL.add(new Info(0x2357, 0x0120, "RTL8821AU", "TP-Link Archer T2U Plus", "2.4/5 GHz"));
        ALL.add(new Info(0x2357, 0x0137, "MT7612U", "TP-Link Archer T2U Plus", "2.4/5 GHz"));
        ALL.add(new Info(0x2001, 0x3319, "RTL8192EU", "D-Link DWA-131 (rev. E)", "2.4 GHz"));
        ALL.add(new Info(0x2001, 0x330d, "RTL8192CU", "D-Link DWA-131 (experimental)", "2.4 GHz"));
        ALL.add(new Info(0x0846, 0x9041, "RTL8188CU", "Netgear WNA1000M (experimental)", "2.4 GHz"));
        ALL.add(new Info(0x0846, 0x9043, "RTL8188CU", "Netgear WNA1000M v2 (experimental)", "2.4 GHz"));
        ALL.add(new Info(0x0846, 0x9042, "RTL8188CU", "On Networks N150MA (experimental)", "2.4 GHz"));
        ALL.add(new Info(0x0846, 0xf001, "RTL8192CU", "On Networks N300MA (experimental)", "2.4 GHz"));
        ALL.add(new Info(0x050d, 0x1004, "RTL8192CU", "Belkin Surf N300 (experimental)", "2.4 GHz"));
        ALL.add(new Info(0x7392, 0x7811, "RTL8188CU", "Edimax EW-7811Un (experimental)", "2.4 GHz"));

        // Every other retail ID claimed by the bundled drivers, by chipset.

        // AR9271
        ALL.add(new Info(0x040d, 0x3801, "AR9271", "VIA 802.11bgn", "2.4 GHz"));
        ALL.add(new Info(0x0471, 0x209e, "AR9271", "PTA01", "2.4 GHz"));
        ALL.add(new Info(0x04ca, 0x4605, "AR9271", "Lite-On AR9271", "2.4 GHz"));
        ALL.add(new Info(0x057c, 0x8403, "AR9271", "FRITZ!WLAN N v2", "2.4 GHz"));
        ALL.add(new Info(0x07b8, 0x9271, "AR9271", "Altai WA1011N-GU", "2.4 GHz"));
        ALL.add(new Info(0x07d1, 0x3a10, "AR9271", "D-Link DWA-126", "2.4 GHz"));
        ALL.add(new Info(0x0846, 0x9030, "AR9271", "Netgear N150", "2.4 GHz"));
        ALL.add(new Info(0x0cf3, 0x1006, "AR9271", "TL-WN322G v2/v3", "2.4 GHz"));
        ALL.add(new Info(0x0cf3, 0xb002, "AR9271", "WiFiStation", "2.4 GHz"));
        ALL.add(new Info(0x0cf3, 0xb003, "AR9271", "WiFiStation EXT", "2.4 GHz"));
        ALL.add(new Info(0x13d3, 0x3327, "AR9271", "IMC AW-NU137", "2.4 GHz"));
        ALL.add(new Info(0x13d3, 0x3328, "AR9271", "IMC AR9271 r28", "2.4 GHz"));
        ALL.add(new Info(0x13d3, 0x3346, "AR9271", "IMC UB93", "2.4 GHz"));
        ALL.add(new Info(0x13d3, 0x3348, "AR9271", "IMC AR9271 r48", "2.4 GHz"));
        ALL.add(new Info(0x13d3, 0x3349, "AR9271", "IMC AR9271 r49", "2.4 GHz"));
        ALL.add(new Info(0x13d3, 0x3350, "AR9271", "IMC AR9271 r50", "2.4 GHz"));
        ALL.add(new Info(0x1eda, 0x2315, "AR9271", "AirTies USB2", "2.4 GHz"));

        // MT7601U
        ALL.add(new Info(0x0b05, 0x17d3, "MT7601U", "MT7601U USB adapter", "2.4 GHz"));
        ALL.add(new Info(0x0e8d, 0x760a, "MT7601U", "MT7601U USB adapter", "2.4 GHz"));
        ALL.add(new Info(0x0e8d, 0x760b, "MT7601U", "MT7601U USB adapter", "2.4 GHz"));
        ALL.add(new Info(0x13d3, 0x3431, "MT7601U", "MT7601U USB adapter", "2.4 GHz"));
        ALL.add(new Info(0x13d3, 0x3434, "MT7601U", "MT7601U USB adapter", "2.4 GHz"));
        ALL.add(new Info(0x148f, 0x760a, "MT7601U", "MediaTek MT7601U / MT7610U", "2.4 GHz"));
        ALL.add(new Info(0x148f, 0x760b, "MT7601U", "MT7601U USB adapter", "2.4 GHz"));
        ALL.add(new Info(0x148f, 0x760c, "MT7601U", "MT7601U USB adapter", "2.4 GHz"));
        ALL.add(new Info(0x148f, 0x760d, "MT7601U", "MT7601U USB adapter", "2.4 GHz"));
        ALL.add(new Info(0x2001, 0x3d04, "MT7601U", "MT7601U USB adapter", "2.4 GHz"));
        ALL.add(new Info(0x2717, 0x4106, "MT7601U", "MT7601U USB adapter", "2.4 GHz"));
        ALL.add(new Info(0x2955, 0x0001, "MT7601U", "MT7601U USB adapter", "2.4 GHz"));
        ALL.add(new Info(0x2955, 0x1001, "MT7601U", "MT7601U USB adapter", "2.4 GHz"));
        ALL.add(new Info(0x2955, 0x1003, "MT7601U", "MT7601U USB adapter", "2.4 GHz"));
        ALL.add(new Info(0x2a5f, 0x1000, "MT7601U", "MT7601U USB adapter", "2.4 GHz"));
        ALL.add(new Info(0x7392, 0x7710, "MT7601U", "MT7601U USB adapter", "2.4 GHz"));

        // MT7610U
        ALL.add(new Info(0x04bb, 0x0951, "MT7610U", "I-O WN-AC433UK", "2.4/5 GHz"));
        ALL.add(new Info(0x057c, 0x8502, "MT7610U", "FRITZ!WLAN AC430", "2.4/5 GHz"));
        ALL.add(new Info(0x0586, 0x3425, "MT7610U", "Zyxel NWD6505", "2.4/5 GHz"));
        ALL.add(new Info(0x07b8, 0x7610, "MT7610U", "AboCom AU7212", "2.4/5 GHz"));
        ALL.add(new Info(0x0b05, 0x17d1, "MT7610U", "ASUS USB-AC51", "2.4/5 GHz"));
        ALL.add(new Info(0x0b05, 0x17db, "MT7610U", "ASUS USB-AC50", "2.4/5 GHz"));
        ALL.add(new Info(0x0df6, 0x0075, "MT7610U", "Sitecom WLA-3100", "2.4/5 GHz"));
        ALL.add(new Info(0x0df6, 0x0079, "MT7610U", "Sitecom WL3001", "2.4/5 GHz"));
        ALL.add(new Info(0x13b1, 0x003e, "MT7610U", "Linksys AE6000", "2.4/5 GHz"));
        ALL.add(new Info(0x148f, 0x7610, "MT7610U", "MT7610U USB adapter", "2.4/5 GHz"));
        ALL.add(new Info(0x148f, 0x761a, "MT7610U", "Archer T2U", "2.4/5 GHz"));
        ALL.add(new Info(0x2001, 0x3d02, "MT7610U", "DWA-171 rev.B", "2.4/5 GHz"));
        ALL.add(new Info(0x2019, 0xab31, "MT7610U", "Planex GW-450D", "2.4/5 GHz"));
        ALL.add(new Info(0x20f4, 0x806b, "MT7610U", "TEW-806UBH", "2.4/5 GHz"));
        ALL.add(new Info(0x2357, 0x0105, "MT7610U", "Archer T1U", "2.4/5 GHz"));
        ALL.add(new Info(0x2357, 0x010b, "MT7610U", "Archer T2UHP", "2.4/5 GHz"));
        ALL.add(new Info(0x2357, 0x0123, "MT7610U", "Archer T2UHP", "2.4/5 GHz"));
        ALL.add(new Info(0x293c, 0x5702, "MT7610U", "Xfinity KXW02AAA", "2.4/5 GHz"));
        ALL.add(new Info(0x7392, 0xa711, "MT7610U", "EW-7711MAC", "2.4/5 GHz"));
        ALL.add(new Info(0x7392, 0xc711, "MT7610U", "Devolo Stick", "2.4/5 GHz"));

        // MT7612U
        ALL.add(new Info(0x045e, 0x02e6, "MT7612U", "Xbox1 Adapter-e6", "2.4/5 GHz"));
        ALL.add(new Info(0x045e, 0x02fe, "MT7612U", "Xbox1 Adapter-fe", "2.4/5 GHz"));
        ALL.add(new Info(0x0471, 0x2126, "MT7612U", "LiteOn WN4516R", "2.4/5 GHz"));
        ALL.add(new Info(0x0471, 0x7600, "MT7612U", "LiteOn WN4519R", "2.4/5 GHz"));
        ALL.add(new Info(0x057c, 0x8503, "MT7612U", "FRITZ!WLAN AC860", "2.4/5 GHz"));
        ALL.add(new Info(0x0846, 0x9053, "MT7612U", "Netgear A6210", "2.4/5 GHz"));
        ALL.add(new Info(0x0b05, 0x17eb, "MT7612U", "ASUS USB-AC55", "2.4/5 GHz"));
        ALL.add(new Info(0x0b05, 0x180b, "MT7612U", "ASUS USB-N53 B1", "2.4/5 GHz"));
        ALL.add(new Info(0x0b05, 0x1833, "MT7612U", "ASUS USB-AC54", "2.4/5 GHz"));
        ALL.add(new Info(0x2c4e, 0x0103, "MT7612U", "Mercury UD13", "2.4/5 GHz"));
        ALL.add(new Info(0x7392, 0xb711, "MT7612U", "EW-7722UAC", "2.4/5 GHz"));

        // MT7630U
        ALL.add(new Info(0x0e8d, 0x7630, "MT7630U", "MT7630U USB adapter", "2.4/5 GHz"));

        // MT7632U
        ALL.add(new Info(0x0846, 0x9014, "MT7632U", "WNDA3100v3", "2.4/5 GHz"));

        // MT7650U
        ALL.add(new Info(0x0e8d, 0x7650, "MT7650U", "Archer T2U v2", "2.4/5 GHz"));

        // MT7662U
        ALL.add(new Info(0x0e8d, 0x7632, "MT7662U", "HC-M7662BU1", "2.4/5 GHz"));

        // MT7921AU
        ALL.add(new Info(0x0846, 0x9060, "MT7921AU", "Netgear A8000", "2.4/5 GHz"));
        ALL.add(new Info(0x0846, 0x9065, "MT7921AU", "Netgear A7500", "2.4/5 GHz"));
        ALL.add(new Info(0x0e8d, 0x7961, "MT7921AU", "AWUS036AXM/L / Panda PAU0F", "2.4/5 GHz"));
        ALL.add(new Info(0x3574, 0x6211, "MT7921AU", "CF-953AX", "2.4/5 GHz"));
        ALL.add(new Info(0x35bc, 0x0107, "MT7921AU", "MT7921AU USB adapter", "2.4/5 GHz"));

        // MT7925AU
        ALL.add(new Info(0x0846, 0x9072, "MT7925AU", "Netgear A9000", "2.4/5/6 GHz"));

        // RT2570
        ALL.add(new Info(0x0411, 0x005e, "RT2570", "WLI-U2-KG54-YB", "2.4 GHz"));
        ALL.add(new Info(0x0411, 0x0066, "RT2570", "WLI-U2-KG54", "2.4 GHz"));
        ALL.add(new Info(0x0411, 0x0067, "RT2570", "WLI-U2-KG54-AI", "2.4 GHz"));
        ALL.add(new Info(0x0411, 0x008b, "RT2570", "Nintendo Wi-Fi", "2.4 GHz"));
        ALL.add(new Info(0x0411, 0x0097, "RT2570", "WLI-U2-KG54-BB", "2.4 GHz"));
        ALL.add(new Info(0x050d, 0x7050, "RT2570", "F5D7050", "2.4 GHz"));
        ALL.add(new Info(0x0681, 0x3c06, "RT2570", "Siemens 54G", "2.4 GHz"));
        ALL.add(new Info(0x06f8, 0xe000, "RT2570", "HWGUSB2-54", "2.4 GHz"));
        ALL.add(new Info(0x0769, 0x11f3, "RT2570", "SureCom RT2570", "2.4 GHz"));
        ALL.add(new Info(0x079b, 0x004b, "RT2570", "Sagem WiFi 11g", "2.4 GHz"));
        ALL.add(new Info(0x0b05, 0x1706, "RT2570", "ASUS WL-167g", "2.4 GHz"));
        ALL.add(new Info(0x0b05, 0x1707, "RT2570", "ASUS WL-167g", "2.4 GHz"));
        ALL.add(new Info(0x0db0, 0x6861, "RT2570", "MSI MS-6861", "2.4 GHz"));
        ALL.add(new Info(0x0db0, 0x6865, "RT2570", "MSI MS-6865", "2.4 GHz"));
        ALL.add(new Info(0x0db0, 0x6869, "RT2570", "MSI MS-6869", "2.4 GHz"));
        ALL.add(new Info(0x0eb0, 0x9020, "RT2570", "NV-902W", "2.4 GHz"));
        ALL.add(new Info(0x0f88, 0x3012, "RT2570", "VTech RT2570", "2.4 GHz"));
        ALL.add(new Info(0x1044, 0x8001, "RT2570", "Gigabyte GN-54G", "2.4 GHz"));
        ALL.add(new Info(0x1044, 0x8007, "RT2570", "Gigabyte GN-WBKG", "2.4 GHz"));
        ALL.add(new Info(0x114b, 0x0110, "RT2570", "Spairon UB801R", "2.4 GHz"));
        ALL.add(new Info(0x13b1, 0x000d, "RT2570", "WUSB54G v4", "2.4 GHz"));
        ALL.add(new Info(0x13b1, 0x0011, "RT2570", "WUSB54GP v4", "2.4 GHz"));
        ALL.add(new Info(0x13b1, 0x001a, "RT2570", "Linksys HU200TS", "2.4 GHz"));
        ALL.add(new Info(0x148f, 0x1706, "RT2570", "RT2570 USB adapter", "2.4 GHz"));
        ALL.add(new Info(0x148f, 0x9020, "RT2570", "RT2570 USB adapter", "2.4 GHz"));
        ALL.add(new Info(0x14b2, 0x3c02, "RT2570", "Ralink C54RUv2", "2.4 GHz"));
        ALL.add(new Info(0x2001, 0x3c00, "RT2570", "DWL-G122 rev.B1", "2.4 GHz"));
        ALL.add(new Info(0x5a57, 0x0260, "RT2570", "Zinwell ZWX-G261", "2.4 GHz"));

        // RT3070
        ALL.add(new Info(0x07d1, 0x3c16, "RT3070", "DWA-125 rev.A2", "2.4 GHz"));

        // RT3072
        ALL.add(new Info(0x07d1, 0x3c0a, "RT3072", "DWA-140 rev.B2", "2.4 GHz"));

        // RT3572
        ALL.add(new Info(0x148f, 0x3572, "RT3572", "AWUS051NH v2", "2.4/5 GHz"));

        // RT5372
        ALL.add(new Info(0x0b05, 0x17e8, "RT5372", "ASUS USB-N14", "2.4/5 GHz"));
        ALL.add(new Info(0x2001, 0x3317, "RT5372", "D-Link DWA-137", "2.4/5 GHz"));
        ALL.add(new Info(0x2001, 0x3c15, "RT5372", "DWA-140 rev.B3", "2.4/5 GHz"));

        // RTL8187B
        ALL.add(new Info(0x050d, 0x705e, "RTL8187B", "F5D7050 v5", "2.4 GHz"));
        ALL.add(new Info(0x0846, 0x4260, "RTL8187B", "WG111v3", "2.4 GHz"));
        ALL.add(new Info(0x0bda, 0x8189, "RTL8187B", "RTL8187B USB adapter", "2.4 GHz"));
        ALL.add(new Info(0x0bda, 0x8197, "RTL8187B", "RTL8187B USB adapter", "2.4 GHz"));
        ALL.add(new Info(0x0bda, 0x8198, "RTL8187B", "RTL8187B USB adapter", "2.4 GHz"));
        ALL.add(new Info(0x0df6, 0x0028, "RTL8187B", "RTL8187B USB adapter", "2.4 GHz"));
        ALL.add(new Info(0x0df6, 0x0029, "RTL8187B", "RTL8187B USB adapter", "2.4 GHz"));
        ALL.add(new Info(0x1737, 0x0073, "RTL8187B", "WUSB54GC v2", "2.4 GHz"));

        // RTL8187L
        ALL.add(new Info(0x03f0, 0xca02, "RTL8187L", "A-Max 802.11g", "2.4 GHz"));
        ALL.add(new Info(0x0769, 0x11f2, "RTL8187L", "Surecom EP-9001G", "2.4 GHz"));
        ALL.add(new Info(0x0789, 0x010c, "RTL8187L", "Logitec RTL8187", "2.4 GHz"));
        ALL.add(new Info(0x0846, 0x6100, "RTL8187L", "Netgear RTL8187", "2.4 GHz"));
        ALL.add(new Info(0x0846, 0x6a00, "RTL8187L", "WG111 v1/v2", "2.4 GHz"));
        ALL.add(new Info(0x0b05, 0x171d, "RTL8187L", "ASUS W.Link", "2.4 GHz"));
        ALL.add(new Info(0x0df6, 0x000d, "RTL8187L", "RTL8187L USB adapter", "2.4 GHz"));
        ALL.add(new Info(0x114b, 0x0150, "RTL8187L", "UB801RE", "2.4 GHz"));
        ALL.add(new Info(0x1371, 0x9401, "RTL8187L", "CNet CWD-8554", "2.4 GHz"));
        ALL.add(new Info(0x13d1, 0xabe6, "RTL8187L", "A-Max 54Mbps", "2.4 GHz"));
        ALL.add(new Info(0x18e8, 0x6232, "RTL8187L", "Qcom 54G", "2.4 GHz"));
        ALL.add(new Info(0x1b75, 0x8187, "RTL8187L", "WN-370USB", "2.4 GHz"));

        // RTL8188CE-VAU
        ALL.add(new Info(0x0bda, 0x8170, "RTL8188CE-VAU", "Realtek", "2.4 GHz"));
        ALL.add(new Info(0x0bda, 0x817e, "RTL8188CE-VAU", "Realtek", "2.4 GHz"));
        ALL.add(new Info(0x13d3, 0x3358, "RTL8188CE-VAU", "AzureWave", "2.4 GHz"));
        ALL.add(new Info(0x13d3, 0x3359, "RTL8188CE-VAU", "AzureWave", "2.4 GHz"));

        // RTL8188CTV
        ALL.add(new Info(0x0bda, 0x018a, "RTL8188CTV", "Realtek", "2.4 GHz"));

        // RTL8188CU
        ALL.add(new Info(0x050d, 0x1102, "RTL8188CU", "Belkin", "2.4 GHz"));
        ALL.add(new Info(0x050d, 0x11f2, "RTL8188CU", "Belkin", "2.4 GHz"));
        ALL.add(new Info(0x06f8, 0xe033, "RTL8188CU", "Hercules", "2.4 GHz"));
        ALL.add(new Info(0x07b8, 0x8189, "RTL8188CU", "Funai", "2.4 GHz"));
        ALL.add(new Info(0x0b05, 0x17ba, "RTL8188CU", "ASUS", "2.4 GHz"));
        ALL.add(new Info(0x0bda, 0x5088, "RTL8188CU", "Thinkware", "2.4 GHz"));
        ALL.add(new Info(0x0bda, 0x8177, "RTL8188CU", "Realtek", "2.4 GHz"));
        ALL.add(new Info(0x0bda, 0x817a, "RTL8188CU", "Realtek", "2.4 GHz"));
        ALL.add(new Info(0x0bda, 0x817b, "RTL8188CU", "Realtek", "2.4 GHz"));
        ALL.add(new Info(0x0bda, 0x819a, "RTL8188CU", "Realtek", "2.4 GHz"));
        ALL.add(new Info(0x0bda, 0x8754, "RTL8188CU", "Realtek", "2.4 GHz"));
        ALL.add(new Info(0x0df6, 0x0052, "RTL8188CU", "Sitecom", "2.4 GHz"));
        ALL.add(new Info(0x0df6, 0x005c, "RTL8188CU", "Sitecom", "2.4 GHz"));
        ALL.add(new Info(0x0df6, 0x0070, "RTL8188CU", "Sitecom Sitecom 150N", "2.4 GHz"));
        ALL.add(new Info(0x0df6, 0x0077, "RTL8188CU", "Sitecom Sitecom WLA-2100 v2", "2.4 GHz"));
        ALL.add(new Info(0x0eb0, 0x9071, "RTL8188CU", "RTL8188CU USB adapter", "2.4 GHz"));
        ALL.add(new Info(0x13d3, 0x3357, "RTL8188CU", "AzureWave", "2.4 GHz"));
        ALL.add(new Info(0x2001, 0x3308, "RTL8188CU", "D-Link", "2.4 GHz"));
        ALL.add(new Info(0x2019, 0x4902, "RTL8188CU", "Planex", "2.4 GHz"));
        ALL.add(new Info(0x2019, 0xab2a, "RTL8188CU", "Planex", "2.4 GHz"));
        ALL.add(new Info(0x2019, 0xab2e, "RTL8188CU", "Abocom", "2.4 GHz"));
        ALL.add(new Info(0x2019, 0xed17, "RTL8188CU", "PCI", "2.4 GHz"));
        ALL.add(new Info(0x20f4, 0x648b, "RTL8188CU", "TRENDnet", "2.4 GHz"));
        ALL.add(new Info(0x4855, 0x0090, "RTL8188CU", "Feixun", "2.4 GHz"));
        ALL.add(new Info(0x4855, 0x0091, "RTL8188CU", "NetweeN", "2.4 GHz"));
        ALL.add(new Info(0x4856, 0x0091, "RTL8188CU", "NetweeN", "2.4 GHz"));
        ALL.add(new Info(0x9846, 0x9041, "RTL8188CU", "Netgear", "2.4 GHz"));

        // RTL8188CUS
        ALL.add(new Info(0x04f2, 0xaff7, "RTL8188CUS", "Xavi", "2.4 GHz"));
        ALL.add(new Info(0x04f2, 0xaff8, "RTL8188CUS", "Xavi", "2.4 GHz"));
        ALL.add(new Info(0x04f2, 0xaff9, "RTL8188CUS", "Xavi", "2.4 GHz"));
        ALL.add(new Info(0x04f2, 0xaffa, "RTL8188CUS", "Xavi", "2.4 GHz"));
        ALL.add(new Info(0x04f2, 0xaffb, "RTL8188CUS", "Xavi", "2.4 GHz"));
        ALL.add(new Info(0x04f2, 0xaffc, "RTL8188CUS", "Xavi", "2.4 GHz"));
        ALL.add(new Info(0x103c, 0x1629, "RTL8188CUS", "HP", "2.4 GHz"));
        ALL.add(new Info(0x2019, 0x1201, "RTL8188CUS", "Planex", "2.4 GHz"));

        // RTL8188CUS-VL
        ALL.add(new Info(0x0bda, 0x818a, "RTL8188CUS-VL", "Realtek", "2.4 GHz"));

        // RTL8188EUS
        ALL.add(new Info(0x056e, 0x4008, "RTL8188EUS", "WDC-150SU2M", "2.4 GHz"));
        ALL.add(new Info(0x07b8, 0x8179, "RTL8188EUS", "AboCom BGN Mini", "2.4 GHz"));
        ALL.add(new Info(0x0bda, 0x0179, "RTL8188EUS", "Realtek 8818EUS", "2.4 GHz"));
        ALL.add(new Info(0x0bda, 0x8179, "RTL8188EUS", "TL-WN723N v2/3/4", "2.4 GHz"));
        ALL.add(new Info(0x0df6, 0x0076, "RTL8188EUS", "Sitecom N150 v2", "2.4 GHz"));
        ALL.add(new Info(0x2001, 0x330f, "RTL8188EUS", "DWA-125 rev.D1", "2.4 GHz"));
        ALL.add(new Info(0x2001, 0x3310, "RTL8188EUS", "DWA-123 rev.D1", "2.4 GHz"));
        ALL.add(new Info(0x2001, 0x3311, "RTL8188EUS", "GO-N150 rev.B1", "2.4 GHz"));
        ALL.add(new Info(0x2001, 0x331b, "RTL8188EUS", "D-Link DWA-121B1", "2.4 GHz"));
        ALL.add(new Info(0x2357, 0x0111, "RTL8188EUS", "TL-WN727N v5.21", "2.4 GHz"));
        ALL.add(new Info(0x2c4e, 0x0102, "RTL8188EUS", "Mercusys MW150US", "2.4 GHz"));
        ALL.add(new Info(0x7392, 0xb811, "RTL8188EUS", "EW-7811UN v2", "2.4 GHz"));

        // RTL8188RU
        ALL.add(new Info(0x0bda, 0x317f, "RTL8188RU", "Netcore", "2.4 GHz"));
        ALL.add(new Info(0x0bda, 0x817d, "RTL8188RU", "Realtek", "2.4 GHz"));

        // RTL8192CE-VAU
        ALL.add(new Info(0x0bda, 0x817c, "RTL8192CE-VAU", "Realtek", "2.4 GHz"));
        ALL.add(new Info(0x0bda, 0x8186, "RTL8192CE-VAU", "Realtek", "2.4 GHz"));

        // RTL8192CU
        ALL.add(new Info(0x050d, 0x2102, "RTL8192CU", "Belkin", "2.4 GHz"));
        ALL.add(new Info(0x050d, 0x2103, "RTL8192CU", "Belkin", "2.4 GHz"));
        ALL.add(new Info(0x0586, 0x341f, "RTL8192CU", "Zyxel", "2.4 GHz"));
        ALL.add(new Info(0x07aa, 0x0056, "RTL8192CU", "ATKK", "2.4 GHz"));
        ALL.add(new Info(0x07b8, 0x8178, "RTL8192CU", "Funai", "2.4 GHz"));
        ALL.add(new Info(0x0846, 0x9021, "RTL8192CU", "Netgear", "2.4 GHz"));
        ALL.add(new Info(0x0b05, 0x17ab, "RTL8192CU", "ASUS", "2.4 GHz"));
        ALL.add(new Info(0x0bda, 0x8191, "RTL8192CU", "Realtek", "2.4 GHz"));
        ALL.add(new Info(0x0df6, 0x0061, "RTL8192CU", "Sitecom", "2.4 GHz"));
        ALL.add(new Info(0x0e66, 0x0019, "RTL8192CU", "Hawking", "2.4 GHz"));
        ALL.add(new Info(0x2001, 0x3307, "RTL8192CU", "D-Link", "2.4 GHz"));
        ALL.add(new Info(0x2001, 0x3309, "RTL8192CU", "D-Link", "2.4 GHz"));
        ALL.add(new Info(0x2001, 0x330a, "RTL8192CU", "D-Link", "2.4 GHz"));
        ALL.add(new Info(0x2019, 0xab2b, "RTL8192CU", "Planex", "2.4 GHz"));
        ALL.add(new Info(0x20f4, 0x624d, "RTL8192CU", "TRENDnet", "2.4 GHz"));
        ALL.add(new Info(0x7392, 0x7822, "RTL8192CU", "Edimax", "2.4 GHz"));

        // RTL8192EU
        ALL.add(new Info(0x2019, 0xab33, "RTL8192EU", "RTL8192EU USB adapter", "2.4 GHz"));

        // RTL8192FU
        ALL.add(new Info(0x0b05, 0x18f1, "RTL8192FU", "ASUS USB-N13 C1", "2.4 GHz"));
        ALL.add(new Info(0x0bda, 0x318b, "RTL8192FU", "RTL8192FU USB adapter", "2.4 GHz"));
        ALL.add(new Info(0x0bda, 0xf192, "RTL8192FU", "CF-826F", "2.4 GHz"));
        ALL.add(new Info(0x2001, 0x3328, "RTL8192FU", "D-Link AN3U rev. A1", "2.4 GHz"));
        ALL.add(new Info(0x2357, 0x0135, "RTL8192FU", "TL-WN823N v2", "2.4 GHz"));
        ALL.add(new Info(0x7392, 0xb722, "RTL8192FU", "EW-7722UTn V3", "2.4 GHz"));

        // RTL8812AU
        ALL.add(new Info(0x0409, 0x0408, "RTL8812AU", "AtermWL900U", "2.4/5 GHz"));
        ALL.add(new Info(0x0411, 0x025d, "RTL8812AU", "WI-U3-866D", "2.4/5 GHz"));
        ALL.add(new Info(0x04bb, 0x0952, "RTL8812AU", "I-O WN-AC867U", "2.4/5 GHz"));
        ALL.add(new Info(0x050d, 0x1106, "RTL8812AU", "Belkin F9L1106v1", "2.4/5 GHz"));
        ALL.add(new Info(0x050d, 0x1109, "RTL8812AU", "Belkin F9L1109v1", "2.4/5 GHz"));
        ALL.add(new Info(0x0586, 0x3426, "RTL8812AU", "ZyXEL NWD6605", "2.4/5 GHz"));
        ALL.add(new Info(0x0789, 0x016e, "RTL8812AU", "Logitec AC866", "2.4/5 GHz"));
        ALL.add(new Info(0x07b8, 0x8812, "RTL8812AU", "AboCom 802.11ac", "2.4/5 GHz"));
        ALL.add(new Info(0x0846, 0x9051, "RTL8812AU", "Netgear A6200 v2", "2.4/5 GHz"));
        ALL.add(new Info(0x0b05, 0x17d2, "RTL8812AU", "ASUS USB-AC56", "2.4/5 GHz"));
        ALL.add(new Info(0x0bda, 0x881a, "RTL8812AU", "DAUK-W8812", "2.4/5 GHz"));
        ALL.add(new Info(0x0bda, 0x881b, "RTL8812AU", "RTL8812AU USB adapter", "2.4/5 GHz"));
        ALL.add(new Info(0x0bda, 0x881c, "RTL8812AU", "RTL8812AU USB adapter", "2.4/5 GHz"));
        ALL.add(new Info(0x0df6, 0x0074, "RTL8812AU", "Sitecom AC1200", "2.4/5 GHz"));
        ALL.add(new Info(0x0e66, 0x0022, "RTL8812AU", "Hawking HD65U-22", "2.4/5 GHz"));
        ALL.add(new Info(0x1058, 0x0632, "RTL8812AU", "WD MyNet", "2.4/5 GHz"));
        ALL.add(new Info(0x13b1, 0x003f, "RTL8812AU", "Linksys WUSB6300", "2.4/5 GHz"));
        ALL.add(new Info(0x148f, 0x9097, "RTL8812AU", "Amped ACA1", "2.4/5 GHz"));
        ALL.add(new Info(0x1740, 0x0100, "RTL8812AU", "EUB1200AC", "2.4/5 GHz"));
        ALL.add(new Info(0x2001, 0x330e, "RTL8812AU", "D-Link DWA-183", "2.4/5 GHz"));
        ALL.add(new Info(0x2001, 0x3313, "RTL8812AU", "DWA-182 rev.B", "2.4/5 GHz"));
        ALL.add(new Info(0x2001, 0x3315, "RTL8812AU", "D-Link DWA-182", "2.4/5 GHz"));
        ALL.add(new Info(0x2001, 0x3316, "RTL8812AU", "D-Link AC1200", "2.4/5 GHz"));
        ALL.add(new Info(0x2019, 0xab30, "RTL8812AU", "GW-900D", "2.4/5 GHz"));
        ALL.add(new Info(0x20f4, 0x805b, "RTL8812AU", "TEW-805UB", "2.4/5 GHz"));
        ALL.add(new Info(0x2357, 0x0101, "RTL8812AU", "Archer T4U", "2.4/5 GHz"));
        ALL.add(new Info(0x2357, 0x0103, "RTL8812AU", "Archer T4UH", "2.4/5 GHz"));
        ALL.add(new Info(0x2357, 0x010d, "RTL8812AU", "Archer T4U v2", "2.4/5 GHz"));
        ALL.add(new Info(0x2357, 0x010e, "RTL8812AU", "Archer T4UH v2", "2.4/5 GHz"));
        ALL.add(new Info(0x2357, 0x010f, "RTL8812AU", "Archer T4UHP", "2.4/5 GHz"));
        ALL.add(new Info(0x2357, 0x0122, "RTL8812AU", "Archer T4UHP v2", "2.4/5 GHz"));
        ALL.add(new Info(0x2604, 0x0012, "RTL8812AU", "Tenda U12", "2.4/5 GHz"));
        ALL.add(new Info(0x7392, 0xa822, "RTL8812AU", "EW-7822UAC", "2.4/5 GHz"));

        // RTL8814AU
        ALL.add(new Info(0x056e, 0x400b, "RTL8814AU", "WDC-1300SU2", "2.4/5 GHz"));
        ALL.add(new Info(0x056e, 0x400d, "RTL8814AU", "WDC-1300SU3", "2.4/5 GHz"));
        ALL.add(new Info(0x0846, 0x9054, "RTL8814AU", "Netgear A7000", "2.4/5 GHz"));
        ALL.add(new Info(0x0b05, 0x1817, "RTL8814AU", "ASUS USB-AC68", "2.4/5 GHz"));
        ALL.add(new Info(0x0b05, 0x1852, "RTL8814AU", "ASUS USB-AC68", "2.4/5 GHz"));
        ALL.add(new Info(0x0b05, 0x1853, "RTL8814AU", "ASUS USB-AC68", "2.4/5 GHz"));
        ALL.add(new Info(0x0e66, 0x0026, "RTL8814AU", "Hawking HW17ACU", "2.4/5 GHz"));
        ALL.add(new Info(0x2001, 0x331a, "RTL8814AU", "D-Link DWA-192", "2.4/5 GHz"));
        ALL.add(new Info(0x20f4, 0x809a, "RTL8814AU", "TEW-809UB", "2.4/5 GHz"));
        ALL.add(new Info(0x20f4, 0x809b, "RTL8814AU", "TEW-809UB", "2.4/5 GHz"));
        ALL.add(new Info(0x2357, 0x0106, "RTL8814AU", "Archer T9UH", "2.4/5 GHz"));
        ALL.add(new Info(0x7392, 0xa833, "RTL8814AU", "EW-7833UAC", "2.4/5 GHz"));
        ALL.add(new Info(0x7392, 0xa834, "RTL8814AU", "EW-7833UAC", "2.4/5 GHz"));

        // RTL8821AU
        ALL.add(new Info(0x0411, 0x0242, "RTL8821AU", "WI-U2-433DM", "2.4/5 GHz"));
        ALL.add(new Info(0x0411, 0x029b, "RTL8821AU", "WI-U2-433DHP", "2.4/5 GHz"));
        ALL.add(new Info(0x04bb, 0x0953, "RTL8821AU", "I-O WN-AC867U", "2.4/5 GHz"));
        ALL.add(new Info(0x056e, 0x4007, "RTL8821AU", "WDC-433DU2HBK", "2.4/5 GHz"));
        ALL.add(new Info(0x056e, 0x400e, "RTL8821AU", "WDC-433SU2M2", "2.4/5 GHz"));
        ALL.add(new Info(0x056e, 0x400f, "RTL8821AU", "WDB-433SU2M2", "2.4/5 GHz"));
        ALL.add(new Info(0x056e, 0x4010, "RTL8821AU", "LD-USB20", "2.4/5 GHz"));
        ALL.add(new Info(0x0846, 0x9052, "RTL8821AU", "Netgear A6100", "2.4/5 GHz"));
        ALL.add(new Info(0x0bda, 0x0811, "RTL8821AU", "AWUS036ACS", "2.4/5 GHz"));
        ALL.add(new Info(0x0bda, 0x0820, "RTL8821AU", "RTL8821AU USB adapter", "2.4/5 GHz"));
        ALL.add(new Info(0x0bda, 0x0821, "RTL8821AU", "RTL8821AU USB adapter", "2.4/5 GHz"));
        ALL.add(new Info(0x0bda, 0x0823, "RTL8821AU", "RTL8821AU USB adapter", "2.4/5 GHz"));
        ALL.add(new Info(0x0bda, 0xa811, "RTL8821AU", "RTL8821AU USB adapter", "2.4/5 GHz"));
        ALL.add(new Info(0x0e66, 0x0023, "RTL8821AU", "Hawking HD65U-23", "2.4/5 GHz"));
        ALL.add(new Info(0x2001, 0x3314, "RTL8821AU", "DWA-171 rev.A1", "2.4/5 GHz"));
        ALL.add(new Info(0x2001, 0x3318, "RTL8821AU", "D-Link DWA-172", "2.4/5 GHz"));
        ALL.add(new Info(0x2019, 0xab32, "RTL8821AU", "Planex GW-450S", "2.4/5 GHz"));
        ALL.add(new Info(0x2357, 0x011e, "RTL8821AU", "Archer T2U Nano", "2.4/5 GHz"));
        ALL.add(new Info(0x2357, 0x011f, "RTL8821AU", "Archer T2U v3", "2.4/5 GHz"));
        ALL.add(new Info(0x3823, 0x6249, "RTL8821AU", "Obihai OBiWiFi", "2.4/5 GHz"));
        ALL.add(new Info(0x7392, 0xa811, "RTL8821AU", "EW-7811UTC", "2.4/5 GHz"));
        ALL.add(new Info(0x7392, 0xa812, "RTL8821AU", "EW-7811UTC/AC", "2.4/5 GHz"));
        ALL.add(new Info(0x7392, 0xa813, "RTL8821AU", "EW-7811UAC", "2.4/5 GHz"));
        ALL.add(new Info(0x7392, 0xb611, "RTL8821AU", "EW-7811UCB", "2.4/5 GHz"));

        // RTL8821CU
        ALL.add(new Info(0x0bda, 0x2006, "RTL8821CU", "A650UA v3", "2.4/5 GHz"));
        ALL.add(new Info(0x0bda, 0x8731, "RTL8821CU", "RTL8821CU USB adapter", "2.4/5 GHz"));
        ALL.add(new Info(0x0bda, 0x8811, "RTL8821CU", "RTL8821CU USB adapter", "2.4/5 GHz"));
        ALL.add(new Info(0x0bda, 0xb820, "RTL8821CU", "RTL8821CU USB adapter", "2.4/5 GHz"));
        ALL.add(new Info(0x0bda, 0xb82b, "RTL8821CU", "RTL8821CU USB adapter", "2.4/5 GHz"));
        ALL.add(new Info(0x0bda, 0xc80c, "RTL8821CU", "RTL8821CU USB adapter", "2.4/5 GHz"));
        ALL.add(new Info(0x0bda, 0xc820, "RTL8821CU", "Auscoumer 600", "2.4/5 GHz"));
        ALL.add(new Info(0x0bda, 0xc821, "RTL8821CU", "RTL8821CU USB adapter", "2.4/5 GHz"));
        ALL.add(new Info(0x0bda, 0xc82a, "RTL8821CU", "RTL8821CU USB adapter", "2.4/5 GHz"));
        ALL.add(new Info(0x0bda, 0xc82b, "RTL8821CU", "RTL8821CU USB adapter", "2.4/5 GHz"));
        ALL.add(new Info(0x2001, 0x331d, "RTL8821CU", "D-Link DWA-171C", "2.4/5 GHz"));
        ALL.add(new Info(0x7392, 0xc811, "RTL8821CU", "Edimax 8811CU", "2.4/5 GHz"));
        ALL.add(new Info(0x7392, 0xd811, "RTL8821CU", "Edimax 8811CU", "2.4/5 GHz"));

        // RTL8822BU
        ALL.add(new Info(0x0411, 0x03d0, "RTL8822BU", "WI-U3-866DHP", "2.4/5 GHz"));
        ALL.add(new Info(0x0411, 0x03d1, "RTL8822BU", "WI-U2-866DM", "2.4/5 GHz"));
        ALL.add(new Info(0x04ca, 0x8602, "RTL8822BU", "LiteOn WN8602L", "2.4/5 GHz"));
        ALL.add(new Info(0x056e, 0x4011, "RTL8822BU", "WDB-867DU3S", "2.4/5 GHz"));
        ALL.add(new Info(0x0846, 0x9055, "RTL8822BU", "Netgear A6150", "2.4/5 GHz"));
        ALL.add(new Info(0x0b05, 0x1841, "RTL8822BU", "ASUS USB-AC55 B1", "2.4/5 GHz"));
        ALL.add(new Info(0x0b05, 0x184c, "RTL8822BU", "USB-AC53 Nano", "2.4/5 GHz"));
        ALL.add(new Info(0x0b05, 0x1870, "RTL8822BU", "ASUS 8822BU-1870", "2.4/5 GHz"));
        ALL.add(new Info(0x0b05, 0x1874, "RTL8822BU", "ASUS 8822BU-1874", "2.4/5 GHz"));
        ALL.add(new Info(0x0b05, 0x19aa, "RTL8822BU", "ASUS USB-AC58-A1", "2.4/5 GHz"));
        ALL.add(new Info(0x0bda, 0x2102, "RTL8822BU", "CC&C 433Mbps", "2.4/5 GHz"));
        ALL.add(new Info(0x0bda, 0xb812, "RTL8822BU", "RTL8822BU USB adapter", "2.4/5 GHz"));
        ALL.add(new Info(0x0bda, 0xb81a, "RTL8822BU", "RTL8822BU USB adapter", "2.4/5 GHz"));
        ALL.add(new Info(0x0bda, 0xb82c, "RTL8822BU", "RTL8822BU USB adapter", "2.4/5 GHz"));
        ALL.add(new Info(0x0e66, 0x0025, "RTL8822BU", "Hawking HW12ACU", "2.4/5 GHz"));
        ALL.add(new Info(0x13b1, 0x0043, "RTL8822BU", "WUSB6400M", "2.4/5 GHz"));
        ALL.add(new Info(0x13b1, 0x0045, "RTL8822BU", "WUSB6300 v2", "2.4/5 GHz"));
        ALL.add(new Info(0x2001, 0x331c, "RTL8822BU", "DWA-182 D1", "2.4/5 GHz"));
        ALL.add(new Info(0x2001, 0x331e, "RTL8822BU", "D-Link DWA-181", "2.4/5 GHz"));
        ALL.add(new Info(0x2001, 0x331f, "RTL8822BU", "D-Link DWA-183 D", "2.4/5 GHz"));
        ALL.add(new Info(0x2001, 0x3322, "RTL8822BU", "DWA-T185 rev.A1", "2.4/5 GHz"));
        ALL.add(new Info(0x20f4, 0x805a, "RTL8822BU", "TEW-805UBH", "2.4/5 GHz"));
        ALL.add(new Info(0x20f4, 0x808a, "RTL8822BU", "TEW-808UBM", "2.4/5 GHz"));
        ALL.add(new Info(0x2357, 0x0115, "RTL8822BU", "Archer T4U v3 / T4U+", "2.4/5 GHz"));
        ALL.add(new Info(0x2357, 0x0116, "RTL8822BU", "RTL8822BU USB adapter", "2.4/5 GHz"));
        ALL.add(new Info(0x2357, 0x0117, "RTL8822BU", "RTL8822BU USB adapter", "2.4/5 GHz"));
        ALL.add(new Info(0x2357, 0x012d, "RTL8822BU", "Archer T3U", "2.4/5 GHz"));
        ALL.add(new Info(0x2357, 0x012e, "RTL8822BU", "Archer T3U Nano", "2.4/5 GHz"));
        ALL.add(new Info(0x2357, 0x0138, "RTL8822BU", "Archer T3U Plus", "2.4/5 GHz"));
        ALL.add(new Info(0x2c4e, 0x0107, "RTL8822BU", "Mercusys MA30H", "2.4/5 GHz"));
        ALL.add(new Info(0x2c4e, 0x010a, "RTL8822BU", "Mercusys MA30N", "2.4/5 GHz"));
        ALL.add(new Info(0x7392, 0xb822, "RTL8822BU", "EW-7822ULC", "2.4/5 GHz"));
        ALL.add(new Info(0x7392, 0xc822, "RTL8822BU", "EW-7822UTC", "2.4/5 GHz"));
        ALL.add(new Info(0x7392, 0xd822, "RTL8822BU", "RTL8822BU USB adapter", "2.4/5 GHz"));
        ALL.add(new Info(0x7392, 0xe822, "RTL8822BU", "RTL8822BU USB adapter", "2.4/5 GHz"));
        ALL.add(new Info(0x7392, 0xf822, "RTL8822BU", "EW-7822UAD", "2.4/5 GHz"));

        // RTL8822CU
        ALL.add(new Info(0x0bda, 0xc812, "RTL8822CU", "RTL8822CU USB adapter", "2.4/5 GHz"));
        ALL.add(new Info(0x0bda, 0xc82c, "RTL8822CU", "RTL8822CU USB adapter", "2.4/5 GHz"));
        ALL.add(new Info(0x0bda, 0xc82e, "RTL8822CU", "RTL8822CU USB adapter", "2.4/5 GHz"));
        ALL.add(new Info(0x0bda, 0xd820, "RTL8822CU", "RTL8822CU USB adapter", "2.4/5 GHz"));
        ALL.add(new Info(0x0bda, 0xd82b, "RTL8822CU", "RTL8822CU USB adapter", "2.4/5 GHz"));
        ALL.add(new Info(0x2001, 0x3329, "RTL8822CU", "D-Link AC13U", "2.4/5 GHz"));

        // RTL8922AU
        ALL.add(new Info(0x0411, 0x03ef, "RTL8922AU", "Buffalo 03EF", "2.4/5/6 GHz"));
        ALL.add(new Info(0x0502, 0x76d7, "RTL8922AU", "Acer Wave D7", "2.4/5/6 GHz"));
        ALL.add(new Info(0x056e, 0x4025, "RTL8922AU", "WDC-BE28TU3-B", "2.4/5/6 GHz"));
        ALL.add(new Info(0x056e, 0x4026, "RTL8922AU", "Elecom Generic", "2.4/5/6 GHz"));
        ALL.add(new Info(0x057c, 0x8701, "RTL8922AU", "FRITZ!WLAN AC860", "2.4/5/6 GHz"));
        ALL.add(new Info(0x0b05, 0x1bcf, "RTL8922AU", "ASUS USB-BE92", "2.4/5/6 GHz"));
        ALL.add(new Info(0x0b05, 0x1bd2, "RTL8922AU", "USB-BE92 Nano", "2.4/5/6 GHz"));
        ALL.add(new Info(0x0b05, 0x1d84, "RTL8922AU", "ASUS USB-BE93", "2.4/5/6 GHz"));
        ALL.add(new Info(0x0bda, 0x8912, "RTL8922AU", "EP-BE1703S", "2.4/5/6 GHz"));
        ALL.add(new Info(0x0db0, 0xda0e, "RTL8922AU", "RTL8922AU USB adapter", "2.4/5/6 GHz"));
        ALL.add(new Info(0x2001, 0x332b, "RTL8922AU", "RTL8922AU USB adapter", "2.4/5/6 GHz"));
        ALL.add(new Info(0x2357, 0x0152, "RTL8922AU", "TL-7DN9200", "2.4/5/6 GHz"));
        ALL.add(new Info(0x2c4e, 0x0125, "RTL8922AU", "RTL8922AU USB adapter", "2.4/5/6 GHz"));
        ALL.add(new Info(0x3625, 0x010a, "RTL8922AU", "RTL8922AU USB adapter", "2.4/5/6 GHz"));
        ALL.add(new Info(0x37ad, 0x0100, "RTL8922AU", "RTL8922AU USB adapter", "2.4/5/6 GHz"));
        ALL.add(new Info(0x37ad, 0x0101, "RTL8922AU", "RTL8922AU USB adapter", "2.4/5/6 GHz"));
        ALL.add(new Info(0x7392, 0x3822, "RTL8922AU", "RTL8922AU USB adapter", "2.4/5/6 GHz"));
        ALL.add(new Info(0x7392, 0x4822, "RTL8922AU", "RTL8922AU USB adapter", "2.4/5/6 GHz"));
        ALL.add(new Info(0x7392, 0x5822, "RTL8922AU", "RTL8922AU USB adapter", "2.4/5/6 GHz"));
    }

    private Adapters() {
    }

    public static List<Info> all() {
        return ALL;
    }

    public static Info find(int vid, int pid) {
        for (Info info : ALL) {
            if (info.vid == vid && info.pid == pid) {
                return info;
            }
        }
        return null;
    }

    /**
     * Mass-storage "CD-ROM" front-ends that re-enumerate as a real Wi-Fi
     * adapter once ejected. Mirrors {@code wifit3.device.manager.zerocd_ids()};
     * these are not drivers, so they are kept out of {@link #ALL}.
     */
    public static boolean isZeroCdStub(int vid, int pid) {
        return (vid == 0x0bda && pid == 0x1a2b)
                || (vid == 0x0e8d && pid == 0x2870);
    }

    public static List<String> chipsets() {
        List<String> out = new ArrayList<>();
        for (Info info : ALL) {
            if (!out.contains(info.chipset)) {
                out.add(info.chipset);
            }
        }
        return out;
    }
}
