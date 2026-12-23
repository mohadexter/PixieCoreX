<p align="center">
  <b>English</b> •
  <a href="README.ar.md">العربية</a> •
  <a href="README.de.md">Deutsch</a> •
  <a href="README.es.md">Español</a> •
  <a href="README.fr.md">Français</a> •
  <a href="README.id.md">Bahasa Indonesia</a> •
  <a href="README.it.md">Italiano</a> •
  <a href="README.ja.md">日本語</a> •
  <a href="README.pt.md">Português</a> •
  <a href="README.ru.md">Русский</a> •
  <a href="README.tr.md">Türkçe</a> •
  <a href="README.zh-CN.md">简体中文</a>
</p>

# PixieCoreX — Android Wi-Fi Security Auditing & Handshake Capture, No Root

<p align="center">
  <img src="docs/social-preview.png" alt="PixieCoreX Social Preview" width="100%">
</p>

<p align="center">
  <strong>Scan, capture, crack and audit Wi-Fi from an Android phone over USB OTG — no root required, with an optional phone Wi-Fi mode on rooted phones.</strong>
</p>

<p align="center">
  <a href="https://github.com/mohadexter/PixieCoreX/releases/tag/v1.1.2">
    <img src="https://img.shields.io/badge/Release-1.1.2-blue" alt="Release 1.1.2">
  </a>
  <img src="https://img.shields.io/badge/Platform-Android-green?logo=android" alt="Android">
  <img src="https://img.shields.io/badge/Language-Java-orange?logo=java" alt="Java">
  <img src="https://img.shields.io/badge/Python-3.11-blue?logo=python" alt="Python">
  <img src="https://img.shields.io/badge/Root-Not%20Required-success" alt="No Root">
  <img src="https://img.shields.io/badge/License-GPL--2.0-blue" alt="GPL-2.0">
</p>

<p align="center">
  <a href="ARTICLE.md">📄 Technical Article</a> •
  <a href="README-BUILD.md">🔧 Build Instructions</a>
</p>

<p align="center">
  <a href="https://t.me/PixieDustapp">
    <img src="https://img.shields.io/badge/Telegram-Join%20the%20Community-26A5E4?style=for-the-badge&logo=telegram&logoColor=white" alt="Join PixieCoreX on Telegram" height="70">
  </a>
</p>

---

> 📖 **Read the full write-up:** [PixieCoreX: Auditing WPS and WPA Security from an Android Phone, Without Root](ARTICLE.md) — architecture, the libusb-on-Android work, the interface, the safety rules, and the honest limits of the project. *(Covers the 1.1.2 build: capture, PMKID, OnlineHashCrack upload, optional phone Wi-Fi with root and in-app updates.)*

## Download APK 📥

**[PixieCoreX 1.1.2 — releases/tag/v1.1.2](https://github.com/mohadexter/PixieCoreX/releases/tag/v1.1.2)**

- Asset: `PixieCoreX-1.1.2.apk` — 33,445,608 bytes
- SHA-256: `1ad7aaee3123236189963f419b27bb75d0d9322693981eb3ac8db1343dca69fb`
- Package: `ma.pixiedust.app` — installs over 1.1.1 and keeps settings and history

### What's new in 1.1.2

**New**
- **OnlineHashCrack upload** — send a captured handshake or PMKID to OnlineHashCrack right from the app (free account email added once in Settings; keyless, no password or API key).
- **Phone Wi-Fi with root** *(optional)* — a rooted phone can use its own Wi-Fi (managed scan, PBC WPS and PixieDust PIN recovery); choose phone Wi-Fi or USB OTG once at launch, changeable in Settings. Non-rooted phones are unaffected.
- **Updates inside the app** — updates download in-app with a progress bar and progress notification, are verified (SHA-256 + signing certificate), then installed from the in-app installer — nothing is queued in the system Downloads app.
- **Support the project** — heart button next to Telegram on the scan screen, Support card in Settings, a one-time Support link after the first successful result, and USDT (TRC20) added to the donation addresses. No feature is ever locked behind a payment.

**Improved**
- **Copy log** — after a failure, copies a short diagnostic block (device, adapter, stage, log tail; PIN/PSK masked) for the support chat.
- **WPA Cracker button** — amber and right under Upload to OnlineHashCrack on a captured handshake or PMKID.
- **Faster PixieDust** — bundled native pixiewps engine, with forward-Ralink fallback.
- **PMKID captures** — the harvest also saves a `.pcap` next to the `.hc22000`.

**Fixed**
- **USB adapter bring-up on Android** — MT7601U control/MCU retries and RTL8812AU already-configured device handling.
- **Channel scans** — stalled channel hops no longer abort the scan.
- **WPS sessions** — cleaner session handling and teardown.
- **USB handling & diagnostics** — clearer failure reporting and recovery.

## Table of contents

- [Purpose and ethics](#purpose-and-ethics)
- [Short description](#short-description)
- [Features](#features)
- [The Tools screen](#the-tools-screen)
- [The Wi-Fi audit](#the-wi-fi-audit)
- [Technical architecture](#technical-architecture)
- [Build and verification status](#build-and-verification-status)
- [Safety and privacy](#safety-and-privacy)
- [Deep dive: how it works](#deep-dive-how-it-works)
- [Supported hardware](#supported-hardware)
- [The interface](#the-interface)
- [Honest limits](#honest-limits)
- [FAQ](#faq)
- [Support the project](#support-the-project)
- [License](#license)

---

## Purpose and ethics

> ⚠️ **PixieCoreX is a cybersecurity tool**, built to help a network owner — or a tester with written authorization — evaluate Wi-Fi security and find weaknesses before an attacker does.

| | |
|---|---|
| ✅ | Use it **only** on networks you own, or have **explicit written permission** to test |
| ✅ | A consent dialog appears before the first frame is ever transmitted |
| ✅ | No account, no telemetry — the only network calls are the optional update check, wordlist downloads and the optional OnlineHashCrack upload you confirm yourself |
| 🔒 | Captured handshakes, PINs and passwords stay on the device — nothing is uploaded unless you choose OnlineHashCrack upload |
| ⚖️ | Misuse against networks you do not own is illegal in most jurisdictions |

Questions or support: **[t.me/PixieDustapp](https://t.me/PixieDustapp)**

---

## Short description

**PixieCoreX** is an Android workbench for Wi-Fi security testing. It works over a **USB OTG** adapter with **no root**, and on a rooted phone it can optionally use the **phone's own Wi-Fi**:

1. **Scan** nearby access points and pick a target.
2. **Capture** a WPA 4-way handshake, or **harvest a PMKID** without waiting for a client.
3. **Convert** a capture to hashcat's `.hc22000` format.
4. **Crack** it offline on the phone with a wordlist, the built-in list, SSID-based guesses or a mask.
5. **Upload** a captured handshake or PMKID to **OnlineHashCrack** (optional, keyless — no password or API key).
6. **Audit** the network with three checks: **PBC WPS**, **Reveal a hidden SSID** and **Evil twin**.

The interface is **Java + XML**; the radio engine is embedded **Python 3.11** (Chaquopy) on top of **libusb**. USB OTG mode needs no root and no `wpa_supplicant`; the optional phone Wi-Fi mode requires root and drives the phone's own supplicant. No second machine.

## Features

| Capability | Details |
|---|---|
| 🤝 **WPA 4-way handshake capture** | Validated by the bundled handshake validator before a pcap is ever saved |
| 🆔 **PMKID harvest** | Forges one association and reads the PMKID the AP returns — no client has to reconnect. WPA2-PSK on 2.4 GHz. Also saves a `.pcap` (AP beacon + raw M1) next to the `.hc22000` |
| ☁️ **OnlineHashCrack upload** *(optional)* | Add your free OnlineHashCrack account email once in Settings, confirm, and a captured handshake or PMKID is uploaded to onlinehashcrack.com; the result appears on your dashboard. Keyless — no password or API key is stored |
| 📱 **Phone Wi-Fi with root** *(optional)* | One-time choice at launch (phone Wi-Fi vs USB OTG only, changeable in Settings): managed scan, PBC WPS and PixieDust WPS PIN recovery through the phone's own Wi-Fi. Non-rooted phones are unaffected |
| ⚡ **PixieDust engine** | WPS PIN recovery runs the bundled native **pixiewps** C library (the same code OneShot uses) with a forward-Ralink fallback; the Python fallback is faster and searches recent seeds first |
| 🔑 **Offline WPA cracker** | A `.hc22000` file against a wordlist, on-device; GitHub wordlists, the built-in common-password list, SSID variants and a mask (up to 10,000,000 candidates) |
| ⚡ **WPA Cracker hand-off** | After a successful handshake or PMKID capture, the amber WPA Cracker button sits right under Upload to OnlineHashCrack and opens the cracker with the file already loaded |
| 🔁 **Capture converter** | `.pcap`, `.pcapng` or `.cap` in, hashcat `-m 22000` out, offline; the format is detected from the bytes |
| 🧰 **Hash manager** | Merge several `.hc22000` files, drop duplicates, inspect the networks, export the set or a CSV |
| 🚀 **Speed test** | Measures PBKDF2 guesses per second on this phone, without touching the radio |
| 📶 **PBC WPS audit** | One push-button WPS session after you press the router's WPS button; the recovered PSK appears in a result card with Copy |
| 🕵️ **Reveal a hidden SSID** | A bounded probe campaign that recovers the name of a hidden network |
| 👥 **Evil twin check** | Compares every AP advertising the same name in the last scan, flags a weaker clone or a different vendor, and never transmits anything |
| 🛰️ **Rogue AP check** | The same comparison across the whole last scan, from Tools, as a read-only report |
| 🟢 **Known-router highlight** | Offline database of 800+ WPS-weak routers (Ralink / Realtek / Broadcom) flagged in the scan list |
| 📡 **Live client table** | Tracks client MAC addresses and signal strength in real time during scan/capture |
| 📶 **Signal-sorted network list** | Strongest first, with manufacturer and (when known) router model, cached on-device |
| 📁 **Handshake storage** | Saved to `Download/Handshake` (not `Android/data`), configurable in Settings |
| 📊 **Results & private history** | Split **Handshake** / **PixieDust** tabs, stored locally only |
| ❌ **Honest failures + Copy log** | Every failed operation shows a red X and the actual reason, never a fake success; **Copy log** copies a short diagnostic block (device, adapter, stage, log tail; PIN/PSK masked) for the support chat |
| 🔄 **In-app updates** | GitHub changelog check; download inside the app with a progress bar and progress notification; SHA-256 + signing certificate verified; install only on tap from the in-app installer |
| ❤️ **Support the project** | Heart button in the scan header, Support card in Settings, a one-time Support link after the first success, and BTC / ETH / LTC / SOL / TRX / USDT (TRC20) addresses with one-tap copy — no feature is ever locked behind a payment |
| 🌍 **12 languages** | English, French, Arabic (RTL), Spanish, Portuguese, Russian, Chinese, Turkish, German, Italian, Japanese, Indonesian |
| **System typeface** | Roboto (the Android system font); light theme only |

No third-party product name appears in the interface apart from **OnlineHashCrack**, which is named only where the optional upload feature is offered; required license/NOTICE files still ship with the source and app.

## The Tools screen

The header opens **Tools**, which gathers everything that does not need the USB adapter:

| Tool | What it does |
|---|---|
| **WPA Cracker via wordlist** | Picks a `.hc22000` file (or converts a capture on import) and tries a wordlist. Shows current word, keys tested, rate and time left. Stop keeps the progress already made; a found passphrase can be copied and saved to history. |
| **Capture converter** | Opens `.pcap`, `.pcapng` or `.cap`, inspects the networks it contains, and saves them as `.hc22000`. |
| **Hash manager** | Merges several `.hc22000` files, removes duplicates, lists the networks, and exports the result or a CSV. |
| **Test crack** | Runs the same PBKDF2 core as the cracker to measure this phone's guesses per second. |
| **Rogue AP check** | Read-only look at the last scan: the same SSID advertised by different BSSIDs, or by one open and one secured AP. Nothing is transmitted. |
| **Settings** | Language, handshake storage, scan duration, OnlineHashCrack account email, adapter driver override, phone Wi-Fi (root) mode, Support card, update checks. |
| **Project on GitHub** | Opens the source, releases and issues. |

**Word sources in the cracker**

- **Upload wordlist** — any plain-text list, one candidate per line.
- **Wordlists from GitHub** — the project's `wordlists/` folder, downloaded with a percentage/size display and unpacked once.
- **Built-in list** — a small common-password list for quick checks.
- **Passwords built from the SSID** — common patterns around the network name.
- **Mask** — brute force with a fixed pattern; capped at 10,000,000 candidates so a phone run stays bounded.

## The Wi-Fi audit

Tapping a network opens its sheet. The **Wi-Fi audit** group holds three checks, each with a one-line explanation and a loading card while it runs:

| Check | What it does | Boundary |
|---|---|---|
| **PBC WPS** | One WPS Push-Button session; the AP returns the PSK. Press the router's WPS button first. | One attempt per run, then it stops |
| **Reveal a hidden SSID** | Sends a bounded probe campaign and matches the responses to recover the name. | Bounded probe count; no flood |
| **Evil twin check** | Compares every access point that advertises the same name in the last scan; flags a weaker clone or a different manufacturer. | Read-only: nothing is transmitted or captured |

What was **removed** in 1.1.x: the known-PIN list, the WPS availability probe, the 20-second deauth watch, and online PIN guessing. On USB adapters, PBC WPS is the only WPS path. On a rooted phone, the optional phone Wi-Fi mode adds **PixieDust** (OneShot-style): two WPS exchanges through the phone's supplicant, then offline PIN recovery with the bundled pixiewps engine — no online PIN guessing and no deauthentication flood.

Rows that come from the phone's own Wi-Fi (root mode) offer **PBC WPS** and **PixieDust**; capture, PMKID and hidden-SSID recovery still need a USB adapter.

---

## Technical architecture

| Layer | Stack |
|---|---|
| UI | Java + XML, 12 languages (English, French, Arabic, Spanish, Portuguese, Russian, Chinese, Turkish, German, Italian, Japanese, Indonesian) |
| Engine | Python 3.11 (Chaquopy) + libusb 1.0.30 |
| Native | `libwpa.so` / `libwpa_ce.so` (PBKDF2 / WPA core), `libpixie_crack.so` (native pixiewps), per-chipset Python drivers |
| Root (optional) | Phone Wi-Fi mode: `su` + Android's `wpa_supplicant` / `wpa_cli` and bundled `tcpdump` helpers for PixieDust (OneShot-style) |
| ABIs | `arm64-v8a`, `armeabi-v7a` *(no x86, no emulator)* |
| Signing | Release, v2 — cert SHA-256 `18fab90662b96344e4548c36bcc5eebbb7c714582af2b120b746cdbfcfabb17c` |
| Updates | HTTPS request to `docs/update.json` on launch (silent offline) → in-app foreground download with progress bar and notification → SHA-256 + signing certificate verified → in-app installer |

## Build and verification status

This source tree builds release **1.1.2** (`versionCode 20`).

- ✅ Verify the produced APK with `apksigner` before installing
- ✅ Check package/version with `aapt2 dump badging`
- 📘 Full steps: [README-BUILD.md](README-BUILD.md)

> **Note:** Physical testing with an Android phone and a supported USB OTG Wi-Fi adapter is still required — no real-device test is claimed here.

## Safety and privacy

- **USB OTG mode needs no root** — no `wpa_supplicant`, no second machine. Root is requested only if you choose the optional phone Wi-Fi mode.
- **PBC WPS makes one attempt only** — no automatic retries, no online PIN guessing and no known-PIN list.
- **PixieDust on the phone's own Wi-Fi (root, optional)** runs two WPS exchanges through the phone's supplicant (OneShot-style) to recover the WPS PIN offline and read the PSK. It runs only after you choose phone Wi-Fi mode and accept the consent dialog. No WEP.
- **Reveal a hidden SSID** sends a bounded probe campaign, then stops and reports what it found.
- **Evil twin** and **Rogue AP check** only read the previous scan; they never transmit.
- Optional deauthentication during handshake capture is **bounded and targeted**, never a flood. Use only on authorized networks.
- **PMKID harvest** forges one association and reads the response; it does not deauthenticate clients.
- Captured handshakes, PINs and passwords live in app-private, on-device storage and history; clearing history removes them. **Nothing is uploaded automatically.** The only way a capture leaves the phone is the optional OnlineHashCrack upload you confirm yourself (it sends the chosen capture to onlinehashcrack.com for the email you entered); **Copy log** only copies masked diagnostics (PIN/PSK hidden) to the clipboard.
- The only network calls are the update check and APK download (when you choose to update), the wordlist catalog and downloads, and the optional OnlineHashCrack upload.

---

## Deep dive: how it works

### Why this project exists

Most Wi-Fi security tooling lives on a laptop — a Linux box, a patched monitor-mode driver, a compatible USB adapter, and tools like `aircrack-ng`, `reaver`, or `hashcat`. It works, but it's heavy: a second machine, a specific OS, and drivers that break on every kernel update.

Phones are the opposite — always on hand, always charged, and capable (via USB On-The-Go) of hosting a USB Wi-Fi adapter. What was missing was the software layer to make that usable on **unrooted** Android. PixieCoreX fills that gap: one Java/Python Android app that works with no root over USB OTG (and can optionally drive the phone's own Wi-Fi on a rooted device); captured data stays on the phone unless you choose the optional OnlineHashCrack upload.

### WPS background, and what this app does

WPS lets a user join a network with an 8-digit PIN instead of a passphrase. The protocol proves each half of the PIN separately — which slows an online brute force but also means **each half can be attacked independently**.

The famous weakness is the **random number generator** inside the router. The WPS exchange relies on two secret nonces (`E-S1`, `E-S2`) generated by the access point; if that generator is predictable, an attacker who captures the exchange can reconstruct the nonces offline and derive the PIN without touching the router again. Research from Hack.lu 2014 (Dominique Bongard — *"Cracking WPS pins in a few seconds"* / Pixie Dust) identified these implementation families:

| PRNG / implementation | Typical chipset | What goes wrong |
|---|---|---|
| 32-bit LFSR, polynomial `0x80000057` | Ralink / MediaTek | State recoverable directly from the nonces |
| `rand_r()` linear congruential generator | Realtek (RTL819x) | 32-bit state, no external entropy |
| `generic_random()` → `rand()` | Broadcom / eCos, Nucleus, Symbian | Bytes taken from `rand()`; Broadcom acknowledged the weakness |
| `E-S1 = E-S2 = 0` | Incomplete firmware | Secret nonces are never generated at all |

Atheros devices using `/dev/random` are generally **not** affected. Vendors re-skin reference code, so the same model number can ship with different chipsets, and a firmware revision can change the PRNG.

> **PixieCoreX 1.1.2** keeps the safer **PBC** method on USB adapters: you press the router's WPS button, the app runs one push-button session and reports the PSK — or an honest failure. On a rooted phone, the optional phone Wi-Fi mode can also run **PixieDust** (OneShot-style): two WPS exchanges through the phone's supplicant, then offline PIN recovery with the bundled pixiewps engine.

### Android version support

| Property | Value |
|---|---|
| `minSdk` | 21 — Android 5.0 (Lollipop) |
| `targetSdk` / `compileSdk` | 34 — Android 14 |
| ABIs | `arm64-v8a`, `armeabi-v7a` |
| Languages | 12 — English, French, Arabic (RTL), Spanish, Portuguese, Russian, Chinese (Simplified), Turkish, German, Italian, Japanese, Indonesian |
| Theme | Light only |
| Root | Optional — only for the phone Wi-Fi mode; USB OTG needs no root |
| Internet permission | Only for the update check/download, wordlist downloads and the optional OnlineHashCrack upload |

Runs on Android 5.0 and newer phones with USB OTG support (high-power adapters may need a powered hub); a rooted phone can optionally use its own Wi-Fi.

### Screenshots (1.1.2)

These frames were captured on a real phone running **1.1.2** — showing the Tools screen, Wi-Fi audit, offline cracker, OnlineHashCrack upload, phone Wi-Fi with root and in-app updates.

| Network detail sheet | Capture screen | Result | Scan screen |
|---|---|---|---|
| ![Network detail sheet](docs/screenshots/screen1.jpg) | ![Capture screen](docs/screenshots/screen2.jpg) | ![Result](docs/screenshots/screen3.jpg) | ![Scan screen](docs/screenshots/screen4.jpg) |

| Tools screen | WPA Cracker |
|---|---|
| ![Tools screen](docs/screenshots/screen5.jpg) | ![WPA Cracker](docs/screenshots/IMG_20261204_225415.jpg) |

- **Network detail sheet** — action cards for handshake capture and the PixieDust attack, with the network's security, channel and WPS details.
- **Capture screen** — five-stage capture view with the Handshake saved dialog showing the written file path.
- **Result** — recovered PIN and PSK summary with copy buttons and New scan.
- **Scan screen** — network list with signal, WPS badges, client count and Adapter/Scan buttons.
- **Tools screen** — WPA Cracker, Capture converter, Hash manager, Test crack, Rogue AP check, Settings, GitHub link.
- **WPA Cracker** — offline wordlist cracking: hash and wordlist selection, live progress, speed and remaining time.

### What the app actually does

#### 1 · WPA 4-way handshake capture

The app tunes to the target network and listens for a client to authenticate, recording the four-way handshake:

```
PMK  = PBKDF2(PSK, SSID, 4096, 256)
PTK  = PRF-512(PMK, "Pairwise key expansion", min(AA,SA) || max(AA,SA) ||
               min(ANonce,SNonce) || max(ANonce,SNonce))
KCK  = first 128 bits of PTK
MIC  = HMAC-SHA1(KCK, EAPOL frame with the MIC field zeroed)
```

Capturing **M1** (AP) and **M2** (client) of the same session gives an offline cracker everything needed: MACs, both nonces, the EAPOL payload, and the MIC. A pcap is saved **only** when the bundled validator finds a crackable pair.

If no client reconnects on its own, a **bounded, targeted** deauthentication burst nudges already-observed clients to reconnect — a small number of frames, never a flood.

#### 2 · PMKID harvest

Instead of waiting for a client, the app forges one association with the AP and asks for the **PMKID** in the first EAPOL message. If the AP exposes it, the result is a `.hc22000` line that can be cracked with the same offline engine. The harvest also writes a `.pcap` (AP beacon + raw M1 frame) next to the `.hc22000`, ready for OnlineHashCrack or the converter. Works on WPA2-PSK networks on 2.4 GHz; an AP that answers without a PMKID KDE is reported honestly, not as a success.

#### 3 · PBC WPS audit

1. You press the router's **WPS button**.
2. The app opens the adapter, tunes to the channel and starts one push-button session.
3. The AP returns the PSK; a result card shows it with **Copy**.
4. Any failure — button window closed, no answer, bad frame — appears as a **red X** with the reason. There is no retry loop.

#### 4 · Reveal a hidden SSID

The app sends a bounded probe campaign to the hidden BSSID and compares the responses until it can recover the name. The result card shows the SSID, or the number of probes sent and the reason nothing matched.

#### 5 · Evil twin check

For the selected network, the app groups every AP in the last scan that advertises the same name. If one of them uses weaker security or a different manufacturer's OUI, the result is flagged. It is **read-only**: no frame is transmitted, no capture is started.

#### 6 · OnlineHashCrack upload (optional)

1. In **Settings → OnlineHashCrack**, type the email of your free OnlineHashCrack account (no password or API key is stored).
2. After a captured handshake or PMKID, tap **Upload to OnlineHashCrack** — from the handshake/PMKID screen, the success sheet or history — and confirm the dialog.
3. The capture (`.pcap`, `.cap` or `.pcapng`, up to 100 MB) is uploaded to onlinehashcrack.com for that account; the result card reports how many hashes were accepted, already submitted or rejected.
4. The task and its status appear on your OnlineHashCrack dashboard and the notification goes to the account address.

The upload is keyless and optional; only submit networks you own or are authorized to test.

#### 7 · Phone Wi-Fi with root (optional)

On a rooted phone, the first launch offers **Use the phone's own Wi-Fi (root)** or **USB OTG only** (with "Don't ask again"); the choice can be changed at any time in **Settings → Phone Wi-Fi (root)**.

- **Scan** — Android's `wpa_supplicant` performs a managed scan (its results carry the WPS flag), so the list appears without an OTG adapter.
- **PBC WPS** — one push-button exchange through the phone's supplicant.
- **PixieDust attack** — OneShot-style: a private supplicant (`-dd -K`) and `tcpdump` capture M1–M3, the bundled pixiewps engine recovers the PIN offline, then a second exchange with the real PIN reads the Network Key. The framework supplicant is stopped for the exchange and restarted afterwards.
- Capture, PMKID and hidden-SSID recovery still need a USB adapter; non-rooted phones are not affected and never see the root prompt.

### The architecture

Deliberately conservative dependencies: plain Android Views (no Compose), Java/XML UI, Python engine running in-process.

```
┌────────────────────────────────────────────────────────┐
│  Java UI  (Activities, ViewBinding, Material 3)         │
│  Scan · NetworkSheet · Handshake · Attack · Result ·    │
│  Audit · Tools · Crack · Convert · Hash · Speed · …     │
└───────────────────────┬────────────────────────────────┘
                         │  Repo: one observable state
                         │  object, one listener, main thread
┌───────────────────────▼────────────────────────────────┐
│  Bridge.java  →  pixie_android.bridge (Python)           │
│  JSON contract, one engine thread ("pixie-engine")       │
└───────────────────────┬────────────────────────────────┘
                         │
┌───────────────────────▼────────────────────────────────┐
│  Python 3.11 (Chaquopy)                                  │
│    pixie/          capture logic, WPS session, validation│
│    wifit3/         chipset drivers, firmware, monitor     │
│    pixie_android/  bridge, libusb_fd, cracker, hashtool   │
└───────────────────────┬────────────────────────────────┘
                         │  libusb 1.0.30
┌───────────────────────▼────────────────────────────────┐
│  USB OTG  →  RTL8812AU / MT7921AU / AR9271 / …          │
└────────────────────────────────────────────────────────┘
```

**One thread owns the radio.** Every operation — scan, capture, PMKID, PBC, hidden SSID — is serialized through a single `pixie-engine` thread, avoiding races between components that would otherwise touch the hardware at once. The UI never blocks on the engine: it reads one observable state object (`Repo`) and redraws (adapter status, network list, client table, capture step, log, result) — one listener, main thread, no engine-to-UI callbacks.

**The Java ↔ Python contract.** `Bridge.java` owns the engine thread and exchanges JSON with `pixie_android.bridge`: commands are request/response (open, scan, capture, attack, close); events (log lines, networks found, clients changed, step changed) flow back. The JSON contract lets both layers be debugged independently.

**Optional root path.** When the phone Wi-Fi mode is enabled, the same engine runs through `su`: `wpa_supplicant` / `wpa_cli` for the managed scan and WPS, and a private supplicant + bundled `tcpdump` for PixieDust (OneShot-style). The USB OTG path is unchanged and never asks for root.

**Native engines.** `libwpa.so` / `libwpa_ce.so` carry the PBKDF2 / WPA core; `libpixie_crack.so` is the unmodified pixiewps cracker exposed through a small ctypes entry point, used by PixieDust with the Python implementation as fallback.

**libusb on Android, without root.** Android's USB device nodes aren't readable by ordinary apps — but an app can get a **file descriptor** once the user grants permission via the OTG dialog. The bridge hands libusb that descriptor instead of a device path; `libusb_fd.py` handles the handover and platform quirks (e.g. `libusb_get_configuration` failing with `Operation not permitted` on some chipset/phone combinations). Native libraries are extracted at install time (`useLegacyPackaging = true`) rather than read from inside the APK zip — one reason the APK is large.

**Chipset drivers.** Each supported chipset has its own module under `wifit3/chips/`, mirroring the vendor's Linux bring-up sequence (probe → RF init → channel tune → monitor entry → RX decode → TX injection). A driver only counts as working when it behaves like the reference kernel driver — not merely when it compiles. Notable quirks: **RTL8187** (hard-MAC, 2.4 GHz only, stamps its own 802.11 sequence number); **AR9271 / RT5370 / RTL8812AU** (each with its own RF-init/channel-tune path and supported channels). 1.1.1 adds the **RTL8192EU** driver and the **RTL8192CU / RTL8188CU / RTL8188RU** family (experimental). 1.1.2 hardens Android bring-up: the **MT7601U** driver retries timed-out control/MCU transfers with widening USB timeouts and accepts an interface already claimed by Android, and the **RTL8812AU** family tolerates the already-configured USB device (`set_configuration` returning `EBUSY` on newer Android kernels).

**Radio-switch (rfkill) handling.** On RTL8187 adapters the rfkill GPIO is a *polling* signal; a single cold-probe read can misreport OFF on dongles with no physical switch. The driver samples the pin and cross-checks the known masks (`0x2`, `0x4`, and `0x1` on some clones) — and, like the kernel, never aborts bring-up on it: a reading of OFF only adds a warning with the raw GPIO values, because a genuine kill switch simply yields no frames while working clones may have a floating or inverted pin.

## Supported hardware

The **Bands** column tells you whether an adapter reaches 5/6 GHz or is 2.4 GHz only.

| Group | Chipset | Adapter / variant | Bands |
|---|---|---|---|
| Ralink | RT5370 | — | 2.4 GHz only |
| Ralink | RT5372 | — | 2.4 / 5 GHz |
| Ralink | RT5572 | MIMO | 2.4 / 5 GHz |
| Ralink | RT3070 | high power | 2.4 GHz only |
| Ralink | RT2570 | legacy | 2.4 GHz only |
| MediaTek | MT7601U | (Ralink id) | 2.4 GHz only |
| MediaTek | MT7610U | AC600 | 2.4 / 5 GHz |
| MediaTek | MT7612U | AC1200 | 2.4 / 5 GHz |
| MediaTek | MT7921AU | Wi-Fi 6 | 2.4 / 5 GHz |
| MediaTek | MT7925U | Wi-Fi 7 | 2.4 / 5 / 6 GHz |
| Atheros | AR9271 | AWUS036NHA | 2.4 GHz only |
| Realtek | RTL8187 / RTL8188EUS / RTL8192FU | — | 2.4 GHz only |
| Realtek | RTL8188FTV | — | 2.4 GHz only |
| Realtek | RTL8192EU | DWA-131 rev. E | 2.4 GHz only |
| Realtek | RTL8192CU / RTL8188CU / RTL8188RU *(experimental)* | AWUS036NHR, EW-7811Un, WNA1000M | 2.4 GHz only |
| Realtek | RTL8812AU | AWUS036ACH | 2.4 / 5 GHz |
| Realtek | RTL8814AU | AC1900 | 2.4 / 5 GHz |
| Realtek | RTL8821AU | AC600 | 2.4 / 5 GHz |
| Realtek | RTL8822BU | AC1200 | 2.4 / 5 GHz |
| Realtek | RTL8922AU | Wi-Fi 7 | 2.4 / 5 / 6 GHz |
| Realtek | RTL8811CU / RTL8822CU | — | 2.4 / 5 GHz |
| TP-Link | RTL8192EU | TL-WN821N v5/v6, TL-WN822N v4, TL-WN823N v2/v3 | 2.4 GHz only |
| TP-Link | RTL8188EUS | TL-WN722N v2/v3 | 2.4 GHz only |
| TP-Link | Archer T2U Plus | — | 2.4 / 5 GHz |

Only ARM is shipped — `arm64-v8a` and `armeabi-v7a`.

## The interface

- **Scan network** — nearby APs, strongest signal first, with manufacturer and router model.
- Tapping a network opens a sheet with BSSID, channel, encryption, WPS version, client count, **Wi-Fi audit** (PBC WPS / Reveal a hidden SSID / Evil twin), **Capture WPA handshake** and **PMKID**.
- **Capture screen** — five-stage stepper, plain-language explanation per stage, one Start/Stop button.
- **Success/failure** — path with Open/Copy on success; a red X and the reason on failure.
- **Tools** — WPA Cracker, Capture converter, Hash manager, Test crack, Rogue AP check, Settings, project link.
- **Settings** — handshake storage, scan duration, OnlineHashCrack account email, updates, language, adapter driver override, phone Wi-Fi (root) mode, Support card, "show all networks".
- **History** — **Handshake** / **PixieDust** tabs with live counts; Clear removes only the visible tab.
- 12 languages, the system typeface, light theme only. Telegram support button in the scan header and in About, a support (heart) button in the scan header and a Support card in Settings.

### The five-stage capture pipeline

| Stage | Title | What happens |
|---|---|---|
| 1 | Open the adapter | Open USB adapter, tune to target channel |
| 2 | Monitor RX | Raw monitor receive on that channel |
| 3 | Bounded deauth | Small number of deauth frames to observed clients |
| 4 | Extract EAPOL | Pull and pair EAPOL M1–M4 from captured frames |
| 5 | Save pcap | Write to the chosen handshake folder |

Bounded to a fixed window (`CAPTURE_SECONDS = 120`); stopping closes the adapter immediately.

### File output

- Saved only after the bundled validator confirms a crackable pair.
- Path: `Download/<handshake folder>/<name>.pcap`.
- Linktype `105` (IEEE 802.11) — convert with `hcxpcapngtool`, then `hashcat -m 22000`.
- A file without a complete M1/M2 pair is never presented as a valid capture.
- The app's own converter accepts `.pcap`, `.pcapng` and `.cap` directly.

### Error handling

- A failed operation always shows a **red X and the reason** — adapter missing, WPS window closed, AP did not answer, no PMKID exposed, no hidden-SSID match, no twin found, and so on.
- `no_m1` → *"the router did not start a new WPS session"*, never "wrong PIN".
- WPS lockout is reported as lockout, not a rejected PIN.
- Adapter failures carry raw diagnostics (USB step, rfkill pins, suggested chipset) in a collapsed technical row, plus a localized headline.
- Missing adapter / wrong USB interface / missing firmware are distinct messages.

### Results & history

Recovered values appear in a success card with a single copy action. History keeps handshakes and PixieDust/audit results in separate tabs, stored only in app-private storage. Cracked passphrases can also be saved to history from the cracker.

### Optional update channel

1. On launch, with connectivity, the app fetches `docs/update.json` from GitHub (silent if offline).
2. A newer version triggers a low-priority notification + dialog: **What's new / Later / Download**.
3. **Download** fetches the APK inside the app (a foreground service with a progress bar and a progress notification — nothing is queued in the system Downloads app), then verifies SHA-256 + signing certificate — a mismatch deletes the file and blocks install.
4. A "ready to install" notification opens the in-app installer, which re-verifies the file and hands off to the system package installer only when you tap Install.
5. **Later** hides that release until a newer one appears; **What's new** shows pre-update, post-install (offline, from the bundled changelog), and from **About → Release notes**.

The manifest is read only from the project's own GitHub page; the app only installs APKs signed with the same certificate. Every screen works fully offline.

### Wordlists

The wordlist picker lists the project's `wordlists/` folder on GitHub every time it opens, so a file added there appears without an app release and a deleted one disappears. A `catalog.json` is optional: it can give a list a nicer name, a word count, a size, a SHA-256 and `parts` for split files.

```json
{
  "id": "my-list",
  "name": "My list",
  "words": 120000,
  "size": 1048576,
  "sha256": "…",
  "file": "my-list.txt.gz"
}
```

Use `"parts": ["my-list.txt.gz.part01", "…"]` instead of `"file"` for a large list; the app concatenates them, checks the SHA-256 of the assembled file and unpacks gzip, zip or plain text from its bytes. `id` picks the cached file name and only `[A-Za-z0-9._-]` is accepted. Downloads show the percentage and the downloaded / total size; an already downloaded list opens instantly.

## Honest limits

- A model in the list is a **hint**, not a promise — chipset/firmware revisions vary, and the app never claims vulnerability before the attempt.
- **No online PIN attack** — the known-PIN list and online PIN guessing were removed in 1.1.x. On USB adapters, PBC WPS is the only WPS path. On a rooted phone, the optional phone Wi-Fi mode adds **PixieDust** (OneShot-style): two WPS exchanges through the phone's supplicant, then offline PIN recovery with the bundled pixiewps engine.
- **No lockout bypass** — one PBC attempt, then it stops and reports.
- **PMKID** needs a WPA2-PSK network on 2.4 GHz that actually exposes the PMKID.
- **Mask cracking is capped** at 10,000,000 candidates; a phone is slower than a GPU rig.
- **2.4 GHz only** on most cheap adapters — 5/6 GHz needs the adapters listed above; unsupported channels are refused, not faked.
- **USB OTG needs no root** — the USB path goes through the adapter and the bundled driver stack. Root and the phone's own `wpa_supplicant` are used only when you opt into phone Wi-Fi mode on a rooted phone.
- **No real-device test is claimed in this README** — build it, test it on your own phone/adapter/network.

## FAQ

<details>
<summary><strong>Is this legal?</strong></summary>
Auditing your own network, or one you have written permission to test, is the intended use. Attacking a network you don't own is illegal in most jurisdictions.
</details>

<details>
<summary><strong>Why is the APK so large?</strong></summary>
It bundles Python 3.11 (Chaquopy), libusb, the engine, firmware, the native pixiewps cracker and the root helpers (`tcpdump`), extracted at install time.
</details>

<details>
<summary><strong>Does it need internet?</strong></summary>
No — scan, capture, PMKID, the audit and the cracker are fully offline. Only the optional update check/download, the wordlist downloads and the optional OnlineHashCrack upload touch the network.
</details>

<details>
<summary><strong>Does it send my passwords anywhere?</strong></summary>
No. Handshakes, PINs and passphrases stay in the app's private storage and history, on-device. Nothing is uploaded automatically; the only upload is the optional OnlineHashCrack upload you confirm yourself, which sends the chosen capture file (not your PINs or passphrases) to onlinehashcrack.com for the account email you entered.
</details>

<details>
<summary><strong>Can I crack a capture from another tool?</strong></summary>
Yes. Open the `.hc22000` directly in the cracker, or import a `.pcap` / `.pcapng` / `.cap` and let the converter prepare it.
</details>

<details>
<summary><strong>Why did the PIN attack disappear?</strong></summary>
1.1.x keeps the single-attempt, privacy-respecting boundaries: no known-PIN list, no online PIN guessing, no deauth watch. On USB adapters the audit is PBC WPS, hidden SSID and Evil twin. On a rooted phone, the optional phone Wi-Fi mode adds PixieDust — two WPS exchanges through the phone's supplicant, then offline PIN recovery with the bundled pixiewps engine.
</details>

<details>
<summary><strong>Can I build it myself?</strong></summary>
Yes — see <a href="README-BUILD.md">README-BUILD.md</a>. Verify the output with <code>apksigner</code>.
</details>

<details>
<summary><strong>Where do I get support?</strong></summary>
<a href="https://t.me/PixieDustapp">t.me/PixieDustapp</a>. To support development, see <a href="#support-the-project">Support the project</a>.
</details>

## Support the project

PixieCoreX is free and independent. If it's useful to you, any amount helps — copy an address from your wallet app:

| Coin | Address |
|---|---|
| <img src="https://cdn.simpleicons.org/bitcoin/F7931A" width="18" height="18" alt="Bitcoin" /> **Bitcoin (BTC)** | `bc1qkcxl9wssq0ulfkapshupu6s4p9m9spyypgyudw` |
| <img src="https://cdn.simpleicons.org/ethereum/627EEA" width="18" height="18" alt="Ethereum" /> **Ethereum (ETH)** | `0x785D5A5a29FC25D7460095f8c09CEC4C6c10c8e0` |
| <img src="https://cdn.simpleicons.org/litecoin/345D9D" width="18" height="18" alt="Litecoin" /> **Litecoin (LTC)** | `ltc1qpsn499zgzu9sqap67w8l4vumjlda3mk7gnrnfc` |
| <img src="https://cdn.simpleicons.org/solana/9945FF" width="18" height="18" alt="Solana" /> **Solana (SOL)** | `8xnMikxK2SADx4ZAo46WRZ6cMZ2gdLjhegNi1PBuf1oe` |
| <img src="docs/icons/tron.png" width="18" height="18" alt="Tron" /> **Tron (TRX)** | `TXUYnmCwXAXV7HRntyKzkkrZSDRaBVTFzK` |
| <img src="https://cdn.simpleicons.org/tether/26A17B" width="18" height="18" alt="Tether" /> **USDT (TRC20)** | `TDaku4eHSeTWAGYEJWUKj3ujXuYFg5u6Ve` |

Addresses are shown for information only — PixieCoreX never asks for payment to unlock a feature. Questions: [t.me/PixieDustapp](https://t.me/PixieDustapp)

## The code

Full source, build instructions, release notes, and the signed APK:

**https://github.com/mohadexter/PixieCoreX**

GPL-2.0 — Java/XML for the interface, Python for the engine, libusb for the radio. USB OTG needs no root; root is optional and used only for the phone Wi-Fi mode.

## License

**GPL-2.0** — see [LICENSE](LICENSE) and [NOTICE](NOTICE).
