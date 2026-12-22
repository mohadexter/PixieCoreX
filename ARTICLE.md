# PixieCoreX: Auditing WPS and WPA Security from an Android Phone, Without Root

![PixieCoreX social preview](docs/social-preview.png)

*A technical walkthrough of a native Android app that runs a complete Wi-Fi security workflow on a phone — capture, PMKID, audit, OnlineHashCrack upload, conversion and offline cracking — with no root over USB OTG (plus an optional phone Wi-Fi mode on rooted phones) and no account.*

---

## Why this project exists

Most Wi-Fi security tooling lives on a laptop. You install a Linux distribution, patch a driver to support monitor mode and packet injection, plug in a compatible USB adapter, and start `aircrack-ng`, `reaver`, or `hashcat`. It works, but it is heavy. It needs a second machine, a specific operating system, and a stack of driver patches that break with every kernel update.

Phones are the opposite: always with you, always charged, and — thanks to USB On-The-Go — perfectly capable of hosting a USB Wi-Fi adapter. What has been missing is the software layer that makes that hardware usable on unrooted Android.

**PixieCoreX** (formerly *Pixie Dust*, still `ma.pixiedust.app`) is an attempt to fill that gap. It is a single Android application, written in Java with an embedded Python engine, that brings capture, PMKID harvesting, a WPS audit, OnlineHashCrack upload and an offline cracker to an ordinary phone. USB OTG mode does not require root and does not touch `wpa_supplicant`; on a rooted phone, an optional phone Wi-Fi mode can drive the phone's own supplicant for scanning, PBC WPS and PixieDust PIN recovery. Captured data stays on the phone unless you choose the optional OnlineHashCrack upload yourself; the other network requests are the optional update manifest/download and wordlist downloads.

The project is open source under GPL-2.0:

**https://github.com/mohadexter/PixieCoreX**

---

## Android version support

| Property | Value |
|---|---|
| `minSdk` | **21 — Android 5.0 (Lollipop)** |
| `targetSdk` / `compileSdk` | **34 — Android 14** |
| Version described here | **1.1.2** (`versionCode 20`) |
| ABIs | `arm64-v8a`, `armeabi-v7a` (ARM only, no x86, no emulator) |
| Languages | English, French, Arabic (RTL), Spanish, Portuguese, Russian, Chinese (Simplified), Turkish, German, Italian, Japanese, Indonesian |
| Theme | Light only |
| Root | Optional — only for the phone Wi-Fi mode; USB OTG needs no root |
| Internet permission | Only for the optional update check/download, wordlist downloads and the optional OnlineHashCrack upload you confirm yourself |
| Signing certificate (SHA-256) | `18fab90662b96344e4548c36bcc5eebbb7c714582af2b120b746cdbfcfabb17c` |

The app runs on Android 5.0 and newer phones that support USB OTG and can power the adapter (high-power adapters may need a powered hub); a rooted phone can optionally use its own Wi-Fi.

---

## Screenshots (real device)

These frames were taken on a real phone running **1.0.8**. The current 1.1.2 build adds the **Tools** screen, the three-check Wi-Fi audit, PMKID capture, the offline cracker, OnlineHashCrack upload, the optional phone Wi-Fi (root) mode and in-app updates.

![Scan screen](docs/screenshots/screen1.jpg)

*The scan screen: app icon in the header, adapter status, network count and the empty state.*

![Network detail sheet](docs/screenshots/screen2.jpg)

*The network detail sheet: capture and audit actions, with the technical facts above them.*

![Capture screen](docs/screenshots/screen3.jpg)

*The capture screen: the five-stage stepper, the live operation log, and the single Start/Stop button.*

![Success frame](docs/screenshots/screen4.jpg)

*The small success frame over the screen, with the file path in heavier monospace text.*

![WPA Cracker](docs/screenshots/IMG_20261204_225415.jpg)

*The offline WPA cracker: wordlist source, current candidate, keys tested, rate and time left.*

---

## What the app actually does

PixieCoreX has five radio jobs, an optional rooted-phone Wi-Fi path, an optional upload and a fully offline half. It keeps them strictly separate, and every radio job starts with the same consent rule: you name the network, and only that network is touched.

### 1. WPA 4-way handshake capture

The app tunes to the target network and listens for a client to authenticate, recording the four-way handshake:

```
PMK  = PBKDF2(PSK, SSID, 4096, 256)
PTK  = PRF-512(PMK, "Pairwise key expansion", min(AA,SA) || max(AA,SA) ||
               min(ANonce,SNonce) || max(ANonce,SNonce))
KCK  = first 128 bits of PTK
MIC  = HMAC-SHA1(KCK, EAPOL frame with the MIC field zeroed)
```

Capturing **M1** (AP) and **M2** (client) of the same session gives an offline cracker everything needed: both MACs, both nonces, the EAPOL payload and the MIC. A pcap is saved **only** when the bundled validator finds a crackable pair — a stopped or failed capture never leaves an unusable file behind.

If no client reconnects on its own, a **bounded, targeted** deauthentication burst nudges the clients already observed on that BSSID: at most three clients, three rounds each, and never more than four bursts (defaults `deauth_rounds=3`, `max_clients=3`, `max_bursts=4`). That is a nudge, not a flood, and the log prints how many frames were sent and acknowledged.

### 2. PMKID harvest

Instead of waiting for a client, the app forges one association with the AP and asks for the **PMKID** in the first EAPOL message. If the AP exposes it, the result is a `.hc22000` line that the same offline engine can crack; the harvest also writes a `.pcap` (AP beacon + raw M1 frame) next to the `.hc22000`, ready for OnlineHashCrack or the converter. Works on WPA2-PSK networks on 2.4 GHz; an AP that answers without a PMKID KDE is reported honestly, not as a success.

### 3. PBC WPS audit

WPS lets a user join a network with an 8-digit PIN instead of a passphrase. The push-button variant (PBC) skips the PIN entirely: the router is armed by a physical button press and hands the PSK to whoever completes the session inside the window.

1. You press the router's **WPS button**.
2. The app opens the adapter, tunes to the channel and starts **one** push-button session.
3. If the AP returns the PSK, a result card shows it with **Copy**.
4. Any failure — the window closed, no answer, a malformed frame — appears as a **red X** with the reason. There is no retry loop.

### 4. Reveal a hidden SSID

The app sends a bounded probe campaign to the hidden BSSID and compares the responses until it can recover the name. The result card shows the SSID, or the number of probes sent and why nothing matched.

### 5. Evil twin check

For the selected network, the app groups every AP in the last scan that advertises the same name. If one of them uses weaker security or a manufacturer OUI that does not belong to the original, it is flagged. It is **read-only**: no frame is transmitted, no capture is started. The same comparison is available across the whole last scan from Tools as a **Rogue AP check**.

### 6. OnlineHashCrack upload (optional)

After a captured handshake or PMKID, **Upload to OnlineHashCrack** sends the capture (`.pcap`, `.cap` or `.pcapng`, up to 100 MB) to onlinehashcrack.com for the free account email you enter once in Settings. It is keyless — no password or API key is stored — and the result card reports how many hashes were accepted, already submitted or rejected; the task and its status appear on your OnlineHashCrack dashboard and the notification goes to the account address. The upload only happens after you confirm the dialog, and the amber **WPA Cracker** button sits right under it to crack the same file locally.

### 7. Phone Wi-Fi with root (optional)

On a rooted phone, the first launch offers **Use the phone's own Wi-Fi (root)** or **USB OTG only** (with "Don't ask again"); the choice can be changed at any time in **Settings → Phone Wi-Fi (root)**.

- **Scan** — Android's `wpa_supplicant` performs a managed scan (its results carry the WPS flag), so the list appears without an OTG adapter.
- **PBC WPS** — one push-button exchange through the phone's supplicant.
- **PixieDust** — OneShot-style: a private supplicant (`-dd -K`) and bundled `tcpdump` capture M1–M3, the bundled native pixiewps engine recovers the PIN offline, then a second exchange with the real PIN reads the Network Key. The framework supplicant is stopped for the exchange and restarted afterwards.
- Capture, PMKID and hidden-SSID recovery still need a USB adapter; non-rooted phones are not affected and never see the root prompt.

### The offline half

Everything below works with the adapter unplugged, on a plane, on a train:

| Tool | What it does |
|---|---|
| **WPA Cracker** | Tries a `.hc22000` against a wordlist on-device: uploaded list, GitHub wordlists, a built-in common-password list, SSID-derived patterns, or a mask (capped at 10,000,000 candidates) |
| **Capture converter** | `.pcap`, `.pcapng`, `.cap` → `.hc22000`; the format is detected from the bytes |
| **Hash manager** | Merge `.hc22000` sets, drop duplicates, inspect the networks, export the set or a CSV |
| **Speed test** | Measures this phone's PBKDF2 guesses per second without touching the radio |

---

## What was removed, and why

Version 1.0.x shipped a WPS **PIN** audit — the classic "Pixie Dust" offline PRNG attack. Version 1.1.x removed the online PIN brute force on purpose: the known-PIN list, the WPS availability probe, the 20-second deauth watch and every online PIN attempt are gone. On USB adapters the audit is now PBC WPS, hidden SSID and evil twin; 1.1.2 adds offline **PixieDust** PIN recovery on a rooted phone's own Wi-Fi.

The weakness it used to exploit is still worth understanding, because it explains why the feature existed:

The WPS exchange relies on two secret nonces (`E-S1`, `E-S2`) generated by the access point. If that generator is predictable, an attacker who captures the exchange can reconstruct the nonces offline and derive the PIN without touching the router again. Research from Hack.lu 2014 (Dominique Bongard — *"Cracking WPS pins in a few seconds"* / Pixie Dust) identified these implementation families:

| PRNG / implementation | Typical chipset | What goes wrong |
|---|---|---|
| 32-bit LFSR, polynomial `0x80000057` | Ralink / MediaTek | State recoverable directly from the nonces |
| `rand_r()` linear congruential generator | Realtek (RTL819x) | 32-bit state, no external entropy |
| `generic_random()` → `rand()` | Broadcom / eCos, Nucleus, Symbian | Bytes taken from `rand()`; Broadcom acknowledged the weakness |
| `E-S1 = E-S2 = 0` | Incomplete firmware | Secret nonces are never generated at all |

Atheros devices using `/dev/random` are generally **not** affected. Vendors re-skin reference code, so the same model number can ship with different chipsets, and a firmware revision can change the PRNG.

> **PixieCoreX 1.1.2 keeps the safer PBC method on USB adapters** — a physical WPS button press, one session, and an honest failure otherwise. On a rooted phone, the optional phone Wi-Fi mode can run **PixieDust** (OneShot-style): two WPS exchanges through the phone's supplicant, then offline PIN recovery with the bundled native pixiewps engine (`libpixie_crack.so`). There is still no online PIN guessing and no deauthentication flood.

---

## The architecture

The application is deliberately conservative about its dependencies. It uses plain Android Views, not Compose. The UI layer is Java and XML. The engine layer is Python, running in-process.

```
┌────────────────────────────────────────────────────────┐
│  Java UI  (Activities, ViewBinding, Material 3)         │
│  Scan · NetworkSheet · Handshake · Pmkid · Attack ·     │
│  Result · Audit · Tools · Crack · Convert · Hash · …    │
└───────────────────────┬────────────────────────────────┘
                        │  Repo: one observable state
                        │  object, one listener, main thread
┌───────────────────────▼────────────────────────────────┐
│  Bridge.java  →  pixie_android.bridge (Python)          │
│  JSON contract, one engine thread ("pixie-engine")      │
└───────────────────────┬────────────────────────────────┘
                        │
┌───────────────────────▼────────────────────────────────┐
│  Python 3.11 (Chaquopy)                                 │
│    pixie/          capture logic, WPS session, checks   │
│    wifit3/         chipset drivers, firmware, monitor   │
│    pixie_android/  bridge, libusb_fd, cracker, hashtool │
└───────────────────────┬────────────────────────────────┘
                        │  libusb 1.0.30
┌───────────────────────▼────────────────────────────────┐
│  USB OTG  →  RTL8812AU / MT7921AU / AR9271 / …          │
└────────────────────────────────────────────────────────┘
```

### One thread owns the radio

The single most important design decision is that **exactly one thread ever talks to the USB device**. The engine runs on a dedicated `pixie-engine` thread, and every operation — scan, capture, PMKID, PBC, hidden SSID — is serialised through it.

The UI never blocks on the engine. It reads a single observable state object (`Repo`) and redraws: adapter status, network list, client table, capture step, log, result. One listener, main thread, no engine-to-UI callbacks to reason about.

### Optional root path

When the phone Wi-Fi mode is enabled on a rooted phone, the same engine runs through `su`: `wpa_supplicant` / `wpa_cli` for the managed scan and WPS, and a private supplicant + bundled `tcpdump` for PixieDust (OneShot-style). The USB OTG path is unchanged and never asks for root. Root is not a switch that creates monitor mode by itself: `RootRadio` checks whether the internal driver lists `monitor`, whether a trial monitor interface can be created, and whether the phone's supplicant supports WPS, and reports the truth to the UI.

### The Java ↔ Python contract

`Bridge.java` owns the engine thread and exchanges JSON with `pixie_android.bridge`: commands are request/response (open, scan, capture, attack, close), while events (log lines, networks found, clients changed, step changed) flow back. Because the contract is JSON, either side can be exercised and debugged on its own.

### Native engines

`libwpa.so` / `libwpa_ce.so` carry the PBKDF2 / WPA core. `libpixie_crack.so` is the unmodified pixiewps cracker exposed through a small ctypes entry point, used by PixieDust with the Python implementation as fallback. Native libraries are extracted at install time (`useLegacyPackaging = true`) rather than read from inside the APK zip — one reason the APK is large.

### Getting libusb to work on Android without root

On a desktop, libusb opens a device by path. On Android, the USB device node under `/dev/bus/usb/` is not readable by an ordinary app. An app *can* get a **file descriptor** from the system, after the user grants permission through the standard OTG dialog.

The bridge therefore hands libusb an already-open descriptor instead of a device path, and lets libusb wrap it. The bundled `libusb_fd.py` module handles that handover and the platform quirks, including `libusb_get_configuration` failing with `Operation not permitted` on some chipset/phone combinations.

Native libraries must exist as **real files on disk**, not inside the APK's zip. The build is configured with `useLegacyPackaging = true` so libusb is extracted at install time — one reason the APK is large.

### Chipset drivers

Each supported chipset has its own module under `wifit3/chips/`, mirroring the vendor's Linux bring-up sequence: probe → RF init → channel tune → monitor entry → RX decode → TX injection. A driver only counts as working when it behaves like the reference kernel driver, not merely when it compiles.

Notable quirks: **RTL8187** (hard-MAC, 2.4 GHz only, stamps its own 802.11 sequence number); **AR9271 / RT5370 / RTL8812AU** (each with its own RF-init/channel-tune path and supported channels). 1.1.1 adds the **RTL8192EU** driver and the **RTL8192CU / RTL8188CU / RTL8188RU** family, the last one still experimental. 1.1.2 hardens Android bring-up: the **MT7601U** driver retries timed-out control/MCU transfers with widening USB timeouts and accepts an interface already claimed by Android, the **RTL8812AU** family tolerates the already-configured USB device (`set_configuration` returning `EBUSY` on newer Android kernels), stalled channel hops no longer abort a scan, and USB diagnostics are clearer.

### Radio-switch (rfkill) handling

On RTL8187 adapters the rfkill GPIO is a *polling* signal; a single cold read can misreport OFF on dongles with no physical switch. The driver samples the pin and cross-checks the known masks (`0x2`, `0x4`, and `0x1` on some clones) — and, like the kernel, never aborts bring-up on it: a reading of OFF only adds a warning with the raw GPIO values, because a genuine kill switch simply yields no frames while working clones may have a floating or inverted pin.

---

## Supported hardware

The **Bands** column is the single most useful piece of information for a buyer: it tells you whether the adapter can reach 5 GHz and 6 GHz networks or is limited to 2.4 GHz.

| Group | Chipset | Adapter / variant | Bands |
|---|---|---|---|
| Ralink | RT5370 | — | **2.4 GHz only** |
| Ralink | RT5372 | — | 2.4 / 5 GHz |
| Ralink | RT5572 | MIMO | 2.4 / 5 GHz |
| Ralink | RT3070 | high power | **2.4 GHz only** |
| Ralink | RT2570 | legacy | **2.4 GHz only** |
| MediaTek | MT7601U | (Ralink id) | **2.4 GHz only** |
| MediaTek | MT7610U | AC600 | 2.4 / 5 GHz |
| MediaTek | MT7612U | AC1200 | 2.4 / 5 GHz |
| MediaTek | MT7921AU | Wi-Fi 6 | 2.4 / 5 GHz |
| MediaTek | MT7925U | Wi-Fi 7 | **2.4 / 5 / 6 GHz** |
| Atheros | AR9271 | AWUS036NHA | **2.4 GHz only** |
| Realtek | RTL8187 / RTL8188EUS / RTL8192FU | — | **2.4 GHz only** |
| Realtek | RTL8188FTV | — | **2.4 GHz only** |
| Realtek | RTL8192EU | DWA-131 rev. E | **2.4 GHz only** |
| Realtek | RTL8192CU / RTL8188CU / RTL8188RU *(experimental)* | AWUS036NHR, EW-7811Un, WNA1000M | **2.4 GHz only** |
| Realtek | RTL8812AU | AWUS036ACH | 2.4 / 5 GHz |
| Realtek | RTL8814AU | AC1900 | 2.4 / 5 GHz |
| Realtek | RTL8821AU | AC600 | 2.4 / 5 GHz |
| Realtek | RTL8822BU | AC1200 | 2.4 / 5 GHz |
| Realtek | RTL8922AU | Wi-Fi 7 | **2.4 / 5 / 6 GHz** |
| Realtek | RTL8811CU / RTL8822CU | — | 2.4 / 5 GHz |
| TP-Link | RTL8192EU | TL-WN821N v5/v6, TL-WN822N v4, TL-WN823N v2/v3 | **2.4 GHz only** |
| TP-Link | RTL8188EUS | TL-WN722N v2/v3 | **2.4 GHz only** |
| TP-Link | Archer T2U Plus | — | 2.4 / 5 GHz |

Only ARM is shipped — `arm64-v8a` and `armeabi-v7a`.

---

## The interface

The app is designed to be usable by someone who has never run a Wi-Fi audit before, without hiding what it is doing.

- **Scan network** lists nearby access points, strongest signal first, with manufacturer and router model, and highlights routers known from public WPS databases.
- Tapping a network opens a sheet with the technical facts — BSSID, channel, encryption, WPS version, client count — then the **Wi-Fi audit** group (**PBC WPS**, **Reveal a hidden SSID**, **Evil twin**), then **Capture WPA handshake** and **PMKID**. Rows that come from the phone's own Wi-Fi (root mode) offer **PBC WPS** and **PixieDust** instead.
- The **capture screen** walks through five stages with a live stepper, a plain-language stage explanation, and one button toggling *Start capture handshake* / *Stop capture*.
- On success a small frame shows the file path (Open file / Copy path), offers **Upload to OnlineHashCrack** with the amber **WPA Cracker** button right under it (file already loaded), and on failure a red X and the reason are shown with **Copy log** for a masked diagnostic block.
- **Tools** gathers everything that needs no adapter: the cracker, the converter, the hash manager, the speed test, the rogue AP check and Settings (language, handshake storage, scan duration, OnlineHashCrack account email, adapter driver override, phone Wi-Fi (root) mode, Support card, updates).
- **History** splits **Handshake** and **PixieDust** results into two tabs with live counts; clearing removes only the visible tab.
- **Support the project** — a heart button next to Telegram in the scan header, a Support card in Settings, a one-time Support link after the first successful result, and BTC / ETH / LTC / SOL / TRX / USDT (TRC20) addresses with one-tap copy. No feature is ever locked behind a payment.
- Available in **12 languages**, including full Arabic RTL; this README is also available in 12 languages from the links at the top. The Android system typeface is used. Light theme only.

---

## The five-stage capture pipeline

| Stage | Title (EN) | What the code does |
|---|---|---|
| 1 | Open the adapter | Open the USB adapter and tune to the target channel. |
| 2 | Monitor RX | Raw monitor receive: every frame on that channel is read. |
| 3 | Bounded deauth | Send a small number of deauth frames to clients seen on this BSSID. |
| 4 | Extract EAPOL | Pull EAPOL M1–M4 out of the captured frames and pair them. |
| 5 | Save pcap | Write the pcap to the chosen handshake folder. |

A capture is bounded to a fixed window (`CAPTURE_SECONDS = 120`); stopping closes the adapter immediately.

---

## The files that get written

- The pcap is written only after the bundled validator confirms a crackable pair.
- The published path is `Download/<handshake folder>/<name>.pcap`, with the matching `.hc22000` line next to it. A PMKID harvest saves its `.hc22000` and a `.pcap` (beacon + raw M1) next to each other.
- For offline analysis, the pcap uses linktype `105`, so it can be read with `hcxpcapngtool` and then fed to `hashcat -m 22000`.
- The app's own converter accepts `.pcap`, `.pcapng` and `.cap` directly, so an external capture can join the same workflow.

---

## The error taxonomy

- A failed operation always shows a **red X and the reason** — adapter missing, WPS window closed, AP did not answer, no PMKID exposed, no hidden-SSID match, no twin found. **Copy log** copies a short diagnostic block (device, adapter, stage, log tail; PIN/PSK masked) for the support chat.
- `no_m1` is never shown as "wrong PIN": it is surfaced as *"the router did not start a WPS session"*.
- WPS lockout is reported as a lockout, not as a rejected PIN.
- Adapter failures carry raw diagnostics (USB step, rfkill pins, suggested chipset) in a collapsed technical row, under a localized headline.
- Missing adapter, wrong USB interface and missing firmware are three distinct messages.

---

## Results and history

Recovered values (a PSK, a revealed SSID, a cracked passphrase) appear in one success card with a single copy action. Handshake and audit results are stored in app-private storage, in two history tabs; clearing a tab removes only those entries. Nothing is uploaded automatically and there is no account; the only upload is the optional OnlineHashCrack submission you confirm yourself.

---

## The optional update channel

1. On launch, with connectivity, the app fetches `docs/update.json` from the project's GitHub page — silent if offline.
2. A newer version triggers a low-priority notification and a dialog: **What's new / Later / Download**.
3. **Download** fetches the APK inside the app — a foreground service with a progress bar and a progress notification, nothing queued in the system Downloads app — then verifies the **SHA-256** and the **signing certificate**; a mismatch deletes the file and blocks the install.
4. A "ready to install" notification opens the in-app installer, which re-verifies the file and hands off to the system installer — the user still taps install.
5. **Later** hides that release until a newer one appears; **What's new** works offline after the update, from a changelog bundled in the APK (`docs/update.json` is mirrored at build time).

Every screen works fully offline. The update channel, wordlist downloads and the optional OnlineHashCrack upload are the only reasons the app holds `INTERNET`.

---

## Honest limits

- A model in the hardware list is a **hint**, not a promise: chipset and firmware revisions vary, and the app never claims vulnerability before the attempt.
- **No online PIN attack.** The known-PIN list and online PIN guessing were removed in 1.1.x. On USB adapters, PBC WPS is the only WPS path, and it needs a physical button press. On a rooted phone, the optional phone Wi-Fi mode adds **PixieDust** — two WPS exchanges through the phone's supplicant, then offline PIN recovery with the bundled pixiewps engine.
- **No lockout bypass** — one PBC attempt, then it stops and reports.
- **PMKID** needs a WPA2-PSK network on 2.4 GHz that actually exposes the PMKID.
- **Mask cracking is capped** at 10,000,000 candidates; a phone is slower than a GPU rig.
- **2.4 GHz only** on most cheap adapters — 5/6 GHz needs the adapters listed above; unsupported channels are refused, not faked.
- **USB OTG needs no root** — the USB path goes through the adapter and the bundled driver stack. Root and the phone's own `wpa_supplicant` are used only when you opt into phone Wi-Fi mode on a rooted phone; not every phone's internal radio supports monitor mode, and PixieDust needs the phone's supplicant to be built with WPS support.
- **No real-device test is claimed in this article** — build it, test it on your own phone, adapter and network.

---

## The code

The full source, build instructions, release notes and the signed APK are here:

**https://github.com/mohadexter/PixieCoreX**

GPL-2.0. Java and XML for the interface, Python for the engine, libusb for the radio. USB OTG needs no root; root is optional and used only for the phone Wi-Fi mode.

If you build it, test it on your own hardware and your own network. That is the only testing that counts.
