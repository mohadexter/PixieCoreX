<p align="center">
  <a href="README.md">English</a> •
  <a href="README.ar.md">العربية</a> •
  <b>Deutsch</b> •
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

# PixieCoreX — Wi‑Fi-Sicherheitsaudit und Handshake-Erfassung von Android aus

<p align="center">
  <a href="https://github.com/mohadexter/PixieCoreX/releases/tag/v1.1.2">
    <img src="https://img.shields.io/badge/Release-1.1.2-blue" alt="Release 1.1.2">
  </a>
  <img src="https://img.shields.io/badge/Platform-Android-green?logo=android" alt="Android">
  <img src="https://img.shields.io/badge/License-GPL--2.0-blue" alt="GPL-2.0">
</p>

<p align="center">
  <a href="ARTICLE.md">📄 Technischer Artikel (EN)</a> •
  <a href="README-BUILD.md">🔧 Build-Anleitung (AR)</a> •
  <a href="https://t.me/PixieDustapp">💬 Telegram</a>
</p>

**Scannen, erfassen, knacken und prüfen Sie Wi‑Fi von einem Android-Telefon per USB-OTG — ohne Root, mit optionalem Telefon-WLAN-Modus auf gerooteten Geräten.**

## APK herunterladen 📥

**[PixieCoreX 1.1.2 — releases/tag/v1.1.2](https://github.com/mohadexter/PixieCoreX/releases/tag/v1.1.2)**

- Datei: `PixieCoreX-1.1.2.apk` — 33.445.608 Bytes
- SHA-256: `1ad7aaee3123236189963f419b27bb75d0d9322693981eb3ac8db1343dca69fb`
- Paket: `ma.pixiedust.app` — installiert über 1.1.1 und behält Einstellungen und Verlauf

## Neu in 1.1.2

**Neu**
- **OnlineHashCrack-Upload** — senden Sie einen erfassten Handshake oder PMKID direkt aus der App: einmal die E-Mail Ihres kostenlosen Kontos in Settings eintragen, bestätigen, und das Ergebnis erscheint in Ihrem OnlineHashCrack-Dashboard. Ohne Passwort oder API-Schlüssel.
- **Telefon-WLAN mit Root** *(optional)* — ein gerootetes Telefon kann sein eigenes WLAN nutzen: beim Start einmal Telefon-WLAN (Root) oder nur USB-OTG wählen, WLAN wird bei Bedarf automatisch eingeschaltet. Jederzeit in Settings änderbar. Nicht gerootete Telefone sind nicht betroffen.
- **Updates in der App** — der Download läuft in PixieCoreX mit Fortschrittsbalken und Benachrichtigung, danach Prüfung (SHA-256 + Signaturzertifikat) und Installation über den integrierten Installer — nichts landet in der System-Download-App.
- **Projekt unterstützen** — Herz-Button neben Telegram im Scan-Header, Support-Karte in Settings, einmaliger Support-Link nach dem ersten Erfolg und USDT (TRC20) zu den Spendenadressen hinzugefügt. Keine Funktion ist hinter einer Zahlung gesperrt.

**Verbessert**
- **Copy log** — kopiert nach einem Fehler einen kurzen Diagnoseblock (Gerät, Adapter, Phase, Log-Ende; PIN/PSK maskiert).
- **WPA-Cracker-Button** — jetzt bernsteinfarben und direkt unter **Upload to OnlineHashCrack** bei erfasstem Handshake oder PMKID.
- **Schnelleres PixieDust** — integrierte native pixiewps-Engine (`libpixie_crack.so`) mit forward-Ralink-Fallback.
- **PMKID-Erfassungen** — die Ernte speichert zusätzlich eine `.pcap` neben der `.hc22000`.

**Behoben**
- **USB-Adapter-Initialisierung unter Android** — MT7601U-Wiederholungen und RTL8812AU-Behandlung.
- **Kanal-Scans** — hängende Kanalwechsel brechen den Scan nicht mehr ab.
- **WPS-Sitzungen** — sauberere Sitzungsverwaltung und -beendigung.
- **USB-Verarbeitung & Diagnose** — klarere Fehlerberichte und Wiederherstellung.

## Kurzbeschreibung

**PixieCoreX** ist eine Android-Werkbank für Wi‑Fi-Sicherheitstests. Es arbeitet über einen **USB-OTG**-Adapter ohne Root, und auf einem gerooteten Telefon kann es optional **das eigene WLAN des Telefons** nutzen:

1. **Scannen** Sie nahe Zugangspunkte und wählen Sie ein Ziel.
2. **Erfassen** Sie einen WPA-4-Way-Handshake oder **ernten Sie einen PMKID** ohne auf einen Client zu warten.
3. **Konvertieren** Sie eine Erfassung in das `hashcat`-Format (`.hc22000`).
4. **Knacken** Sie die Datei offline auf dem Telefon: Wortliste, integrierte Liste, SSID-Varianten oder Maske.
5. **Laden** Sie Handshake oder PMKID zu **OnlineHashCrack** hoch (optional, ohne Passwort oder API-Schlüssel).
6. **Prüfen** Sie das Netzwerk mit drei Checks: **PBC WPS**, **versteckte SSID aufdecken** und **Evil Twin**.

Die Oberfläche ist **Java + XML**; die Funk-Engine ist **Python 3.11** (Chaquopy) auf **libusb**. Der USB-OTG-Modus braucht kein Root und kein `wpa_supplicant`; der optionale Telefon-WLAN-Modus benötigt Root und steuert den Supplicant des Telefons. Kein Zweitgerät.

## Funktionen

| Fähigkeit | Details |
|---|---|
| 🤝 **WPA-4-Way-Handshake-Erfassung** | Wird vor dem Speichern einer pcap vom integrierten Validator geprüft |
| 🆔 **PMKID-Ernte** | Eine gefälschte Assoziation und Auslesen des PMKID aus dem ersten EAPOL — ohne auf einen Client zu warten. WPA2-PSK auf 2,4 GHz. Speichert zusätzlich eine `.pcap` (Beacon + M1) neben der `.hc22000` |
| ☁️ **OnlineHashCrack-Upload** *(optional)* | E-Mail des kostenlosen Kontos in Settings eintragen, bestätigen, die Erfassung geht an onlinehashcrack.com; Ergebnis im Dashboard. Ohne Passwort oder API-Schlüssel |
| 📱 **Telefon-WLAN mit Root** *(optional)* | Einmalige Wahl beim Start (Telefon-WLAN oder nur USB-OTG, in Settings änderbar): verwalteter Scan, PBC WPS und PixieDust über das Telefon-WLAN. Nicht gerootete Telefone nicht betroffen |
| ⚡ **PixieDust-Engine** | WPS-PIN-Wiederherstellung mit integriertem nativem **pixiewps** (`libpixie_crack.so`), forward-Ralink-Fallback, kein Online-PIN-Angriff |
| 🔑 **Offline-WPA-Cracker** | Eine `.hc22000` gegen eine Wortliste auf dem Gerät: GitHub-Listen, integrierte Liste, SSID-Varianten oder Maske (bis 10.000.000 Kandidaten) |
| ⚡ **WPA-Cracker-Button** | Nach erfolgreicher Erfassung bernsteinfarben direkt unter **Upload to OnlineHashCrack**; öffnet den Cracker mit geladener Datei |
| 🔁 **Erfassungs-Konverter** | `.pcap`, `.pcapng` oder `.cap` zu `hashcat -m 22000` offline; Format aus den Bytes erkannt |
| 🧰 **Hash-Manager** | `.hc22000` zusammenführen, Duplikate entfernen, Netzwerke prüfen, Set oder CSV exportieren |
| 🚀 **Geschwindigkeitstest** | Misst PBKDF2-Versuche/s auf diesem Telefon, ohne das Funkmodul zu berühren |
| 📶 **PBC-WPS-Audit** | Eine Push-Button-Sitzung nach Drücken der WPS-Taste am Router; der PSK erscheint mit Copy |
| 🕵️ **Versteckte SSID aufdecken** | Begrenzte Probe-Kampagne, die den Namen des versteckten Netzes wiederherstellt |
| 👥 **Evil-Twin-Check** | Vergleicht alle APs mit gleichem Namen aus dem letzten Scan und markiert schwächere Klone oder andere Hersteller — sendet nichts |
| 🛰️ **Rogue-AP-Check** | Dieselbe Auswertung über den gesamten letzten Scan, aus Tools, Nur-Lese-Bericht |
| 🟢 **Bekannte Router** | Offline-Datenbank mit 800+ WPS-schwachen Routern (Ralink / Realtek / Broadcom) |
| 📡 **Live-Client-Tabelle** | Verfolgt MAC-Adressen und Signalstärke während Scan/Erfassung |
| 📶 **Signal-sortierte Liste** | Stärkste zuerst, mit Hersteller und Modell wenn bekannt, lokal zwischengespeichert |
| 📁 **Handshake-Speicher** | In `Download/Handshake` (nicht `Android/data`), in Settings änderbar |
| 📊 **Ergebnisse & privater Verlauf** | Zwei Tabs **Handshake** / **PixieDust**, nur lokal gespeichert |
| ❌ **Ehrliche Fehler + Copy log** | Jeder Fehlschlag zeigt rotes X und den echten Grund; **Copy log** kopiert eine kurze Diagnose (Gerät, Adapter, Phase, Log; PIN/PSK maskiert) |
| 🔄 **In-App-Updates** | GitHub-Changelog-Prüfung; Download in der App mit Fortschrittsbalken und Benachrichtigung; SHA-256- + Zertifikatsprüfung; Installation per Tipp im integrierten Installer |
| ❤️ **Projekt unterstützen** | Herz-Button im Scan-Header, Support-Karte in Settings, einmaliger Support-Link nach erstem Erfolg, BTC / ETH / LTC / SOL / TRX / USDT (TRC20)-Adressen per Tipp kopieren — keine kostenpflichtige Funktion |
| 🌍 **12 Sprachen** | English, Français, العربية (RTL), Español, Português, Русский, 中文, Türkçe, Deutsch, Italiano, 日本語, Bahasa Indonesia |
| **Systemschrift** | Roboto (Android-Schrift); nur helles Thema |

## Werkzeuge und Wi‑Fi-Audit

**Tools-Bildschirm** (ohne Adapter): WPA-Cracker per Wortliste, Erfassungs-Konverter, Hash-Manager, Geschwindigkeitstest, Rogue-AP-Check, Settings und GitHub-Projektlink.

**Wi‑Fi-Audit** beim Öffnen eines Netzes:

| Check | Was er tut | Grenze |
|---|---|---|
| **PBC WPS** | Eine WPS-Push-Button-Sitzung; der Router liefert den PSK. Zuerst die WPS-Taste drücken | Ein Versuch, dann Stopp |
| **Versteckte SSID aufdecken** | Begrenzte Probe-Kampagne und Abgleich der Antworten zur Namensfindung | Begrenzte Zahl; kein Flood |
| **Evil Twin** | Vergleicht alle APs mit gleichem Namen im letzten Scan; schwächerer Klon oder anderer Hersteller wird markiert | Nur Lesen |

Auf USB-Adaptern ist **PBC WPS** der einzige WPS-Weg. Auf einem gerooteten Telefon ergänzt der **Telefon-WLAN**-Modus **PixieDust** (OneShot-Stil): zwei WPS-Austausche über den Telefon-Supplicant und danach Offline-PIN-Wiederherstellung mit der pixiewps-Engine — ohne Online-PIN-Angriff und ohne Deauth-Flood. Zeilen aus dem Telefon-WLAN bieten **PBC WPS** und **PixieDust**; Erfassung, PMKID und versteckte SSID brauchen weiterhin einen USB-Adapter.

## Technische Architektur

| Schicht | Stack |
|---|---|
| Oberfläche | Java + XML, 12 Sprachen |
| Engine | Python 3.11 (Chaquopy) + libusb 1.0.30 |
| Nativ | `libwpa.so` / `libwpa_ce.so` (PBKDF2 / WPA), `libpixie_crack.so` (pixiewps), Treiber pro Chipsatz |
| Root (optional) | Telefon-WLAN: `su` + `wpa_supplicant` / `wpa_cli` + integriertes `tcpdump` für PixieDust |
| ABIs | `arm64-v8a`, `armeabi-v7a` *(kein x86, kein Emulator)* |
| Signatur | Release, v2 — Zertifikat-SHA-256 `18fab90662b96344e4548c36bcc5eebbb7c714582af2b120b746cdbfcfabb17c` |
| Updates | `docs/update.json` beim Start (offline still) → In-App-Download mit Balken und Benachrichtigung → SHA-256- + Zertifikatsprüfung → integrierter Installer |

## Android-Unterstützung

| Eigenschaft | Wert |
|---|---|
| `minSdk` | 21 — Android 5.0 (Lollipop) |
| `targetSdk` / `compileSdk` | 34 — Android 14 |
| ABIs | `arm64-v8a`, `armeabi-v7a` |
| Sprachen | 12 |
| Thema | Nur hell |
| Root | Optional — nur für den Telefon-WLAN-Modus; USB-OTG braucht kein Root |
| Internet-Berechtigung | Nur für Update-Prüfung/-Download, Wortlisten und den optionalen OnlineHashCrack-Upload |

Läuft auf Android 5.0 und neuer mit USB-OTG (leistungsstarke Adapter brauchen evtl. einen aktiven Hub); ein gerootetes Telefon kann optional sein eigenes WLAN nutzen.

## Sicherheit und Datenschutz

- **USB-OTG ohne Root** — kein `wpa_supplicant`, kein Zweitgerät. Root wird nur verlangt, wenn Sie den Telefon-WLAN-Modus wählen.
- **PBC WPS: ein Versuch** — keine Wiederholungen, kein Online-PIN-Raten, keine PIN-Liste.
- **PixieDust im Telefon-WLAN (Root, optional)** — zwei WPS-Austausche über den Telefon-Supplicant zur Offline-PIN-Wiederherstellung und zum Auslesen des PSK. Läuft nur nach Wahl des Telefon-WLAN-Modus und Zustimmung im Dialog. Kein WEP.
- **Versteckte SSID aufdecken** — begrenzte Probe-Kampagne, dann Stopp und Bericht.
- **Evil Twin** und **Rogue AP** — nur Lesen des letzten Scans; senden nichts.
- **Optionales Deauth bei der Erfassung** — begrenzt und gezielt, nie ein Flood. Nur in autorisierten Netzen verwenden.
- **PMKID-Ernte** — eine gefälschte Assoziation und Auslesen der Antwort; kein Deauth an Clients.
- **Daten auf dem Gerät**: Handshakes, PINs und Passwörter liegen im privaten App-Speicher; Verlauf löschen entfernt sie. **Nichts wird automatisch hochgeladen.** Der einzige Weg nach draußen ist der optionale OnlineHashCrack-Upload, den Sie bestätigen (sendet die gewählte Erfassungsdatei an onlinehashcrack.com für die eingegebene E-Mail); **Copy log** kopiert nur maskierte Diagnose (PIN/PSK verborgen).
- **Netzwerkaufrufe**: Update-Prüfung/-Download, Wortlisten-Katalog und -Download, optionaler OnlineHashCrack-Upload.

## So funktioniert es

### 1. WPA-4-Way-Handshake-Erfassung
Die App stimmt auf das Zielnetz ab und lauscht auf einen Client-Handshake (M1–M4). Verbindet sich kein Client von selbst, werden **begrenzte und gezielte** Deauth-Bursts an bereits gesehene Clients dieser BSSID gesendet (max. 3 Clients × 3 Runden, max. 4 Bursts). Die pcap wird **nur** gespeichert, wenn der Validator ein knackbares Paar findet.

### 2. PMKID-Ernte
Einmalige gefälschte Assoziation und Auslesen des PMKID aus dem ersten EAPOL. Zeigt der AP ihn nicht, wird das ehrlich gemeldet. WPA2-PSK auf 2,4 GHz. `.hc22000` und `.pcap` (Beacon + M1) werden zusammen gespeichert.

### 3. PBC-WPS-Audit
WPS-Taste am Router drücken, die App öffnet den Adapter und startet **eine Sitzung**. Erfolg = PSK-Karte mit Copy; Fehler = rotes X mit Grund, keine Wiederholungsschleife.

### 4. Versteckte SSID aufdecken
Begrenzte Probe-Kampagne zur versteckten BSSID und Vergleich der Antworten; Ergebnis ist der Name oder die Anzahl der Probes und der Grund.

### 5. Evil-Twin-Check
Gruppiert alle APs mit gleichem Namen im letzten Scan; schwächerer Klon oder andere OUI wird markiert. Nur Lesen.

### 6. OnlineHashCrack-Upload (optional)
1. In **Settings → OnlineHashCrack** die E-Mail des kostenlosen Kontos eintragen (kein Passwort, kein API-Schlüssel gespeichert).
2. Nach erfasstem Handshake oder PMKID auf **Upload to OnlineHashCrack** tippen und bestätigen.
3. Die Datei (`.pcap`, `.cap` oder `.pcapng`, bis 100 MB) wird an onlinehashcrack.com gesendet; die Ergebniskarte zeigt akzeptierte, bereits eingereichte und abgelehnte Hashes.
4. Aufgabe und Status erscheinen im OnlineHashCrack-Dashboard, die Benachrichtigung geht an die Konto-E-Mail.

### 7. Telefon-WLAN mit Root (optional)
Auf einem gerooteten Telefon bietet der erste Start **Use the phone's own Wi-Fi (root)** oder **USB OTG only** (mit „Don't ask again"); änderbar in **Settings → Phone Wi-Fi (root)**.

- **Scan** — Androids `wpa_supplicant` führt einen verwalteten Scan durch (Ergebnisse mit WPS-Flag), ohne OTG-Adapter.
- **PBC WPS** — ein Push-Button-Austausch über den Telefon-Supplicant.
- **PixieDust** — OneShot-Stil: ein privater Supplicant (`-dd -K`) und das integrierte `tcpdump` erfassen M1–M3, die pixiewps-Engine stellt den PIN offline wieder her, dann liest ein zweiter Austausch mit dem echten PIN den Network Key. Der System-Supplicant wird gestoppt und danach neu gestartet.
- Erfassung, PMKID und versteckte SSID brauchen weiterhin USB; nicht gerootete Telefone sehen die Root-Abfrage nie.

## Unterstützte Hardware

Die Spalte **Bänder** zeigt, ob der Adapter 5/6 GHz erreicht oder auf 2,4 GHz beschränkt ist.

| Gruppe | Chipsatz | Adapter / Variante | Bänder |
|---|---|---|---|
| Ralink | RT5370 | — | Nur 2,4 GHz |
| Ralink | RT5372 | — | 2,4 / 5 GHz |
| Ralink | RT5572 | MIMO | 2,4 / 5 GHz |
| Ralink | RT3070 | high power | Nur 2,4 GHz |
| Ralink | RT2570 | legacy | Nur 2,4 GHz |
| MediaTek | MT7601U | (Ralink id) | Nur 2,4 GHz |
| MediaTek | MT7610U | AC600 | 2,4 / 5 GHz |
| MediaTek | MT7612U | AC1200 | 2,4 / 5 GHz |
| MediaTek | MT7921AU | Wi-Fi 6 | 2,4 / 5 GHz |
| MediaTek | MT7925U | Wi-Fi 7 | 2,4 / 5 / 6 GHz |
| Atheros | AR9271 | AWUS036NHA | Nur 2,4 GHz |
| Realtek | RTL8187 / RTL8188EUS / RTL8192FU | — | Nur 2,4 GHz |
| Realtek | RTL8188FTV | — | Nur 2,4 GHz |
| Realtek | RTL8192EU | DWA-131 rev. E | Nur 2,4 GHz |
| Realtek | RTL8192CU / RTL8188CU / RTL8188RU *(experimentell)* | AWUS036NHR, EW-7811Un, WNA1000M | Nur 2,4 GHz |
| Realtek | RTL8812AU | AWUS036ACH | 2,4 / 5 GHz |
| Realtek | RTL8814AU | AC1900 | 2,4 / 5 GHz |
| Realtek | RTL8821AU | AC600 | 2,4 / 5 GHz |
| Realtek | RTL8822BU | AC1200 | 2,4 / 5 GHz |
| Realtek | RTL8922AU | Wi-Fi 7 | 2,4 / 5 / 6 GHz |
| Realtek | RTL8811CU / RTL8822CU | — | 2,4 / 5 GHz |
| TP-Link | RTL8192EU | TL-WN821N v5/v6, TL-WN822N v4, TL-WN823N v2/v3 | Nur 2,4 GHz |
| TP-Link | RTL8188EUS | TL-WN722N v2/v3 | Nur 2,4 GHz |
| TP-Link | Archer T2U Plus | — | 2,4 / 5 GHz |

Nur ARM — `arm64-v8a` und `armeabi-v7a`.

## Oberfläche und Updates

- **Scan** — nahe Zugangspunkte, stärkstes Signal zuerst, mit Hersteller und Modell; Herz-Button und Telegram im Header.
- **Netzwerk** — Karte mit BSSID, Kanal, Verschlüsselung, WPS-Version, Client-Zahl, dann **Wi‑Fi audit**, **Capture WPA handshake**, **PMKID**.
- **Capture** — fünf Phasen mit einfacher Erklärung und einem Start/Stop-Button.
- **Erfolg/Fehler** — Pfad mit Open/Copy oder rotes X und Grund mit **Copy log**.
- **Tools** — WPA Cracker, Capture converter, Hash manager, Test crack, Rogue AP check, Settings, Projektlink.
- **Settings** — Handshake-Speicher, Scan-Dauer, OnlineHashCrack-E-Mail, Updates, Sprache, Adapter-Treiber, Telefon-WLAN (Root)-Modus, Support-Karte, „alle Netze anzeigen".
- **Verlauf** — Tabs **Handshake** / **PixieDust**; Clear löscht nur den sichtbaren Tab.
- **Support** — Herz-Button, Karte in Settings, einmaliger Link nach erstem Erfolg.

**Updates:**
1. Beim Start mit Verbindung liest die App `docs/update.json` von GitHub (offline still).
2. Neuere Version → unauffällige Benachrichtigung + Dialog: **What's new / Later / Download**.
3. **Download** lädt die APK in der App (Vordergrunddienst + Fortschrittsbalken + Benachrichtigung — kein `DownloadManager`) und prüft dann SHA-256 + Signaturzertifikat; jede Abweichung löscht die Datei und blockiert die Installation.
4. Die Benachrichtigung „bereit zur Installation" öffnet den integrierten Installer, der erneut prüft und beim Tippen auf Install an den System-Installer übergibt.
5. **Later** blendet diese Version bis zur nächsten aus; **What's new** funktioniert nach dem Update offline aus dem integrierten Changelog und unter **About → Release notes**.

## Ehrliche Grenzen

- Ein Modell in der Liste ist ein **Hinweis**, kein Versprechen — Chipsätze und Firmware variieren, die App behauptet keine Lücke vor dem Versuch.
- **Kein Online-PIN-Angriff** — PIN-Liste und Online-PIN-Raten wurden in 1.1.x entfernt. Auf USB ist PBC WPS der einzige Weg. Auf einem gerooteten Telefon ergänzt der Telefon-WLAN-Modus PixieDust: zwei WPS-Austausche und Offline-PIN-Wiederherstellung mit pixiewps.
- **Keine Lockout-Umgehung** — ein PBC-Versuch, dann Stopp und Bericht.
- **PMKID** braucht ein WPA2-PSK-Netz auf 2,4 GHz, das den PMKID tatsächlich preisgibt.
- **Masken-Knacken begrenzt** auf 10.000.000 Kandidaten; ein Telefon ist langsamer als eine GPU.
- **Nur 2,4 GHz** bei den meisten günstigen Adaptern — 5/6 GHz braucht die oben genannten Adapter; nicht unterstützte Kanäle werden abgelehnt, nicht vorgetäuscht.
- **USB-OTG ohne Root** — der USB-Weg läuft über Adapter und integrierte Treiber. Root und der Telefon-`wpa_supplicant` werden nur genutzt, wenn Sie den Telefon-WLAN-Modus auf einem gerooteten Gerät aktivieren; nicht jedes interne Funkmodul unterstützt Monitor-Modus, und PixieDust braucht einen mit WPS gebauten Supplicant.
- **Kein Test auf echtem Gerät wird hier behauptet** — selbst bauen und auf eigenem Telefon, Adapter und Netz testen.

## FAQ

<details>
<summary><strong>Ist das legal?</strong></summary>
Das Prüfen des eigenen Netzes oder eines Netzes mit schriftlicher Erlaubnis ist der vorgesehene Einsatz. Angriffe auf fremde Netze sind in den meisten Ländern illegal.
</details>

<details>
<summary><strong>Warum ist die APK so groß?</strong></summary>
Sie enthält Python 3.11 (Chaquopy), libusb, die Engine, Firmware, natives pixiewps und Root-Werkzeuge (`tcpdump`), die bei der Installation entpackt werden.
</details>

<details>
<summary><strong>Braucht es Internet?</strong></summary>
Nein — Scan, Erfassung, PMKID, Audit und Cracker funktionieren offline. Nur Update-Prüfung/-Download, Wortlisten und der optionale OnlineHashCrack-Upload nutzen das Netz.
</details>

<details>
<summary><strong>Werden meine Passwörter gesendet?</strong></summary>
Nein. Handshakes, PINs und Passwörter bleiben im privaten App-Speicher des Geräts. Nichts wird automatisch hochgeladen; der einzige Upload ist der optionale OnlineHashCrack-Upload, den Sie bestätigen (sendet die gewählte Erfassungsdatei, nicht Ihre PINs oder Passwörter, an onlinehashcrack.com).
</details>

<details>
<summary><strong>Kann ich eine Erfassung eines anderen Tools knacken?</strong></summary>
Ja. Öffnen Sie die `.hc22000` direkt im Cracker oder importieren Sie `.pcap` / `.pcapng` / `.cap` und lassen Sie den Konverter vorbereiten.
</details>

## Projekt unterstützen

PixieCoreX ist kostenlos und unabhängig. Wenn es Ihnen hilft, hilft jeder Betrag — kopieren Sie eine Adresse aus Ihrer Wallet:

| Coin | Adresse |
|---|---|
| <img src="https://cdn.simpleicons.org/bitcoin/F7931A" width="18" height="18" alt="Bitcoin" /> **Bitcoin (BTC)** | `bc1qkcxl9wssq0ulfkapshupu6s4p9m9spyypgyudw` |
| <img src="https://cdn.simpleicons.org/ethereum/627EEA" width="18" height="18" alt="Ethereum" /> **Ethereum (ETH)** | `0x785D5A5a29FC25D7460095f8c09CEC4C6c10c8e0` |
| <img src="https://cdn.simpleicons.org/litecoin/345D9D" width="18" height="18" alt="Litecoin" /> **Litecoin (LTC)** | `ltc1qpsn499zgzu9sqap67w8l4vumjlda3mk7gnrnfc` |
| <img src="https://cdn.simpleicons.org/solana/9945FF" width="18" height="18" alt="Solana" /> **Solana (SOL)** | `8xnMikxK2SADx4ZAo46WRZ6cMZ2gdLjhegNi1PBuf1oe` |
| <img src="docs/icons/tron.png" width="18" height="18" alt="Tron" /> **Tron (TRX)** | `TXUYnmCwXAXV7HRntyKzkkrZSDRaBVTFzK` |
| <img src="https://cdn.simpleicons.org/tether/26A17B" width="18" height="18" alt="Tether" /> **USDT (TRC20)** | `TDaku4eHSeTWAGYEJWUKj3ujXuYFg5u6Ve` |

Adressen nur zur Information — PixieCoreX verlangt nie eine Zahlung zum Freischalten einer Funktion. Kontakt: [t.me/PixieDustapp](https://t.me/PixieDustapp)

## Code und Lizenz

Vollständiger Quellcode, Build-Anleitung, Versionshinweise und signierte APK: **https://github.com/mohadexter/PixieCoreX**

GPL-2.0 — Java/XML für die Oberfläche, Python für die Engine, libusb für das Funkmodul. USB-OTG braucht kein Root; Root ist optional und nur für den Telefon-WLAN-Modus nötig. Siehe [LICENSE](LICENSE) und [NOTICE](NOTICE).
