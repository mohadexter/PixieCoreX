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

# PixieCoreX — Wi‑Fi-Sicherheit prüfen und Handshakes mitschneiden – direkt vom Android-Handy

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

## APK herunterladen 📥

**[PixieCoreX 1.1.2 — releases/tag/v1.1.2](https://github.com/mohadexter/PixieCoreX/releases/tag/v1.1.2)**

- Datei: `PixieCoreX-1.1.2.apk` — 33.445.608 Bytes
- SHA-256: `1ad7aaee3123236189963f419b27bb75d0d9322693981eb3ac8db1343dca69fb`
- Paket: `ma.pixiedust.app` — installiert sich über 1.1.1 und behält Einstellungen und Verlauf

## Neu in 1.1.2

**Neu**
- **OnlineHashCrack-Upload** — schick einen aufgenommenen Handshake oder PMKID direkt aus der App los: einmal in Settings die E-Mail deines kostenlosen Kontos eintragen, bestätigen, und das Ergebnis steht in deinem OnlineHashCrack-Dashboard. Kein Passwort, kein API-Schlüssel.
- **Handy-WLAN mit Root** *(optional)* — ein gerootetes Handy kann sein eigenes WLAN nutzen: beim ersten Start wählst du einmal Handy-WLAN (Root) oder nur USB-OTG, und das WLAN geht bei Bedarf von selbst an. Lässt sich in Settings jederzeit ändern. Handys ohne Root merken davon nichts.
- **Updates direkt in der App** — der Download läuft in PixieCoreX mit Fortschrittsbalken und Benachrichtigung, danach wird geprüft (SHA-256 + Signaturzertifikat) und über den eingebauten Installer installiert — in der System-Download-App landet nichts.
- **Projekt unterstützen** — Herz-Button neben Telegram im Scan-Kopf, Support-Karte in Settings, einmaliger Support-Link nach dem ersten Erfolg und USDT (TRC20) neu bei den Spendenadressen. Keine Funktion ist hinter einer Zahlung gesperrt.

**Verbessert**
- **Copy log** — kopiert nach einem Fehlschlag einen kurzen Diagnoseblock (Gerät, Adapter, Phase, Ende des Logs; PIN/PSK sind ausgeblendet), den du einfach in den Support-Chat einfügst.
- **WPA-Cracker-Button** — jetzt bernsteinfarben und direkt unter **Upload to OnlineHashCrack**, sobald ein Handshake oder PMKID aufgenommen wurde.
- **PixieDust schneller** — die eingebaute native pixiewps-Engine (`libpixie_crack.so`), mit forward-Ralink-Fallback.
- **PMKID-Aufnahmen** — beim Ernten wird zusätzlich eine `.pcap` neben der `.hc22000` gespeichert.

**Behoben**
- **USB-Adapter unter Android starten** — MT7601U versucht es jetzt mehrfach und RTL8812AU wird besser behandelt.
- **Kanal-Scan** — ein hängender Kanalwechsel bricht den Scan nicht mehr ab.
- **WPS-Sitzungen** — Sitzungen werden sauberer behandelt und beendet.
- **USB & Diagnose** — klarere Fehlerberichte und bessere Wiederherstellung.

## Kurzbeschreibung

**PixieCoreX** ist ein Android-Werkzeug zum Prüfen der Wi‑Fi-Sicherheit. Es läuft mit einem **USB-OTG**-Adapter ohne Root, und auf einem gerooteten Handy kann es optional **das eigene WLAN des Handys** nutzen:

1. Scannen — Zugangspunkte in der Nähe suchen und ein Ziel auswählen.
2. Aufnehmen — einen WPA-4-Way-Handshake mitschneiden oder **einen PMKID ernten**, ohne auf einen Client zu warten.
3. Umwandeln — die Aufnahme ins `hashcat`-Format (`.hc22000`) bringen.
4. Knacken — die Datei offline auf dem Handy durchprobieren: Wortliste, eingebaute Liste, SSID-Varianten oder Maske.
5. Hochladen — Handshake oder PMKID zu **OnlineHashCrack** schicken (optional, ohne Passwort oder API-Schlüssel).
6. Prüfen — das Netz mit drei Checks unter die Lupe nehmen: **PBC WPS**, **versteckte SSID aufdecken** und **Evil Twin**.

Die Oberfläche ist **Java + XML**, die Funk-Engine **Python 3.11** (Chaquopy) auf **libusb**. Der USB-OTG-Modus braucht kein Root und fasst `wpa_supplicant` nicht an; der optionale Handy-WLAN-Modus braucht Root und steuert den Supplicant des Handys. Kein zweites Gerät nötig.

## Funktionen

| Fähigkeit | Details |
|---|---|
| 🤝 **WPA-4-Way-Handshake aufnehmen** | Der eingebaute Prüfer schaut sich alles an, bevor eine pcap gespeichert wird |
| 🆔 **PMKID ernten** | Einmal eine gefälschte Assoziation und den PMKID aus dem ersten EAPOL auslesen — ohne auf einen Client zu warten. WPA2-PSK auf 2,4 GHz. Speichert zusätzlich eine `.pcap` (Beacon + M1) neben der `.hc22000` |
| ☁️ **OnlineHashCrack-Upload** *(optional)* | E-Mail des kostenlosen Kontos in Settings eintragen, bestätigen, und die Aufnahme geht an onlinehashcrack.com; das Ergebnis steht in deinem Dashboard. Ohne Passwort oder API-Schlüssel |
| 📱 **Handy-WLAN mit Root** *(optional)* | Einmal beim Start wählen (Handy-WLAN oder nur USB-OTG, änderbar in Settings): verwalteter Scan, PBC WPS und PixieDust über das WLAN des Handys. Handys ohne Root sind nicht betroffen |
| ⚡ **PixieDust-Engine** | WPS-PIN wiederherstellen mit dem eingebauten nativen **pixiewps** (`libpixie_crack.so`), forward-Ralink-Fallback, kein PIN-Raten online |
| 🔑 **Offline-WPA-Cracker** | Eine `.hc22000` auf dem Gerät gegen eine Wortliste laufen lassen: GitHub-Listen, eingebaute Liste, SSID-Varianten oder Maske (bis 10.000.000 Kandidaten) |
| ⚡ **WPA-Cracker-Button** | Nach erfolgreicher Aufnahme sitzt der bernsteinfarbene Button direkt unter **Upload to OnlineHashCrack** und öffnet den Cracker mit der fertig geladenen Datei |
| 🔁 **Aufnahmen umwandeln** | `.pcap`, `.pcapng` oder `.cap` offline in `hashcat -m 22000` umwandeln; das Format wird an den Bytes erkannt |
| 🧰 **Hash-Manager** | `.hc22000` zusammenführen, Doppelte löschen, Netze ansehen, das Set oder eine CSV exportieren |
| 🚀 **Geschwindigkeitstest** | Misst, wie viele PBKDF2-Versuche pro Sekunde dein Handy schafft — ohne das Funkmodul anzufassen |
| 📶 **PBC-WPS-Check** | Eine Push-Button-Sitzung, nachdem du am Router die WPS-Taste gedrückt hast; der PSK erscheint auf einer Karte mit Copy |
| 🕵️ **Versteckte SSID aufdecken** | Eine begrenzte Probe-Runde holt den Namen des versteckten Netzes zurück |
| 👥 **Evil-Twin-Check** | Vergleicht alle APs mit demselben Namen aus dem letzten Scan und markiert schwächere Klone oder andere Hersteller — es wird nichts gesendet |
| 🛰️ **Rogue-AP-Check** | Dieselbe Auswertung für den ganzen letzten Scan, über Tools, Bericht nur zum Lesen |
| 🟢 **Bekannte Router** | Offline-Datenbank mit über 800 Routern, die bei WPS schwach sind (Ralink / Realtek / Broadcom) |
| 📡 **Live-Client-Tabelle** | Zeigt MAC-Adressen und Signalstärke während Scan und Aufnahme |
| 📶 **Nach Signal sortierte Liste** | Stärkstes zuerst, mit Hersteller und Modell, wenn bekannt, auf dem Gerät zwischengespeichert |
| 📁 **Handshake-Speicher** | In `Download/Handshake` (nicht `Android/data`), in Settings änderbar |
| 📊 **Ergebnisse & privater Verlauf** | Zwei Tabs **Handshake** / **PixieDust**, alles bleibt auf dem Gerät |
| ❌ **Ehrliche Fehler + Copy log** | Jeder Fehlschlag zeigt ein rotes X und den echten Grund; **Copy log** kopiert eine kurze Diagnose (Gerät, Adapter, Phase, Log; PIN/PSK ausgeblendet) |
| 🔄 **Updates in der App** | Changelog auf GitHub prüfen; Download in der App mit Balken und Benachrichtigung; SHA-256 + Zertifikat prüfen; Installation mit einem Tipp aus dem eingebauten Installer |
| ❤️ **Projekt unterstützen** | Herz-Button im Scan-Kopf, Support-Karte in Settings, einmaliger Support-Link nach dem ersten Erfolg, BTC / ETH / LTC / SOL / TRX / USDT (TRC20)-Adressen mit einem Tipp kopieren — keine kostenpflichtige Funktion |
| 🌍 **12 Sprachen** | English, Français, العربية (RTL), Español, Português, Русский, 中文, Türkçe, Deutsch, Italiano, 日本語, Bahasa Indonesia |
| **Systemschrift** | Roboto (die Android-Schrift); nur helles Design |

## Werkzeuge und Wi‑Fi-Check

**Tools-Bildschirm** (braucht keinen Adapter): WPA-Cracker mit Wortliste, Aufnahmen umwandeln, Hash-Manager, Geschwindigkeitstest, Rogue-AP-Check, Settings und der Link zum GitHub-Projekt.

**Wi‑Fi-Check** beim Öffnen eines Netzes:

| Check | Was er macht | Grenze |
|---|---|---|
| **PBC WPS** | Eine WPS-Push-Button-Sitzung; der Router liefert den PSK. Drück zuerst die WPS-Taste | Ein Versuch, dann ist Schluss |
| **Versteckte SSID aufdecken** | Begrenzte Probe-Runde und Abgleich der Antworten, um den Namen zu finden | Begrenzte Zahl; kein Flood |
| **Evil Twin** | Vergleicht alle APs mit demselben Namen aus dem letzten Scan; schwächerer Klon oder anderer Hersteller wird markiert | Nur Lesen |

Bei USB-Adaptern ist **PBC WPS** der einzige WPS-Weg. Auf einem gerooteten Handy kommt im **Handy-WLAN**-Modus **PixieDust** dazu (wie bei OneShot): zwei WPS-Austausche über den Supplicant des Handys, danach wird der PIN offline mit pixiewps wiederhergestellt — ohne PIN-Raten online und ohne Deauth-Flood. Zeilen aus dem Handy-WLAN bieten **PBC WPS** und **PixieDust**; Aufnahme, PMKID und versteckte SSID brauchen weiterhin einen USB-Adapter.

## Technische Architektur

| Schicht | Stack |
|---|---|
| Oberfläche | Java + XML, 12 Sprachen |
| Engine | Python 3.11 (Chaquopy) + libusb 1.0.30 |
| Nativ | `libwpa.so` / `libwpa_ce.so` (PBKDF2 / WPA), `libpixie_crack.so` (pixiewps), Treiber pro Chipsatz |
| Root (optional) | Handy-WLAN: `su` + `wpa_supplicant` / `wpa_cli` + eingebautes `tcpdump` für PixieDust |
| ABIs | `arm64-v8a`, `armeabi-v7a` *(kein x86, kein Emulator)* |
| Signatur | Release, v2 — Zertifikat-SHA-256 `18fab90662b96344e4548c36bcc5eebbb7c714582af2b120b746cdbfcfabb17c` |
| Updates | `docs/update.json` beim Start (offline bleibt es still) → Download in der App mit Balken und Benachrichtigung → SHA-256 + Zertifikat prüfen → eingebauter Installer |

## Android-Unterstützung

| Eigenschaft | Wert |
|---|---|
| `minSdk` | 21 — Android 5.0 (Lollipop) |
| `targetSdk` / `compileSdk` | 34 — Android 14 |
| ABIs | `arm64-v8a`, `armeabi-v7a` |
| Sprachen | 12 |
| Design | Nur hell |
| Root | Optional — nur für den Handy-WLAN-Modus; USB-OTG braucht kein Root |
| Internet-Berechtigung | Nur für Update-Check/-Download, Wortlisten und den optionalen OnlineHashCrack-Upload |

Läuft auf Android 5.0 und neuer mit USB-OTG (starke Adapter brauchen vielleicht einen Hub mit eigenem Netzteil); ein gerootetes Handy kann optional sein eigenes WLAN nutzen.

## Sicherheit und Datenschutz

- **USB-OTG ohne Root** — kein `wpa_supplicant`, kein zweites Gerät. Root wird nur verlangt, wenn du den Handy-WLAN-Modus wählst.
- **PBC WPS: ein Versuch** — kein erneuter Versuch, kein PIN-Raten online, keine PIN-Liste.
- **PixieDust im Handy-WLAN (Root, optional)** — zwei WPS-Austausche über den Supplicant des Handys, um den PIN offline wiederherzustellen und den PSK zu lesen. Läuft nur, wenn du den Handy-WLAN-Modus gewählt und dem Hinweisfenster zugestimmt hast. Kein WEP.
- **Versteckte SSID aufdecken** — begrenzte Probe-Runde, danach Stopp und Bericht.
- **Evil Twin** und **Rogue AP** — nur Lesen aus dem letzten Scan; es wird nichts gesendet.
- **Optionales Deauth beim Aufnehmen** — begrenzt und gezielt, kein Flood. Nur in Netzen, für die du grünes Licht hast.
- **PMKID ernten** — eine gefälschte Assoziation und die Antwort auslesen; kein Deauth an Clients.
- **Daten auf dem Gerät**: Handshakes, PINs und Passwörter bleiben im privaten Speicher der App; wenn du den Verlauf löschst, sind sie weg. **Nichts wird von allein hochgeladen.** Der einzige Weg nach draußen ist der optionale OnlineHashCrack-Upload, den du bestätigst (er schickt die ausgewählte Aufnahme für die eingetragene E-Mail an onlinehashcrack.com); **Copy log** kopiert nur eine maskierte Diagnose (PIN/PSK ausgeblendet).
- **Netzwerkzugriffe**: Update-Check/-Download, Wortlisten-Katalog und -Download, optionaler OnlineHashCrack-Upload.

## So funktioniert es

### 1. WPA-4-Way-Handshake aufnehmen
Die App stellt sich auf das Zielnetz ein und lauscht auf einen Client-Handshake (M1–M4). Meldet sich kein Client von selbst zurück, gehen **begrenzte und gezielte** Deauth-Schübe an Clients, die auf dieser BSSID schon zu sehen waren (höchstens 3 Clients × 3 Runden, max. 4 Schübe). Die pcap wird **nur** gespeichert, wenn der Prüfer ein knackbares Paar findet.

### 2. PMKID ernten
Einmal eine gefälschte Assoziation und den PMKID aus dem ersten EAPOL auslesen. Zeigt der AP ihn nicht, wird das ehrlich gesagt. WPA2-PSK auf 2,4 GHz. `.hc22000` und `.pcap` (Beacon + M1) werden zusammen gespeichert.

### 3. PBC-WPS-Check
WPS-Taste am Router drücken, die App öffnet den Adapter und startet **eine Sitzung**. Klappt's = PSK-Karte mit Copy; klappt's nicht = rotes X mit Grund, keine Wiederholungsschleife.

### 4. Versteckte SSID aufdecken
Begrenzte Probe-Runde zur versteckten BSSID und Vergleich der Antworten; das Ergebnis ist der Name oder die Zahl der Probes und der Grund.

### 5. Evil-Twin-Check
Gruppiert alle APs mit demselben Namen aus dem letzten Scan; ein schwächerer Klon oder eine andere OUI wird markiert. Nur Lesen.

### 6. OnlineHashCrack-Upload (optional)
1. In **Settings → OnlineHashCrack** die E-Mail deines kostenlosen Kontos eintragen (weder Passwort noch API-Schlüssel werden gespeichert).
2. Nach einem aufgenommenen Handshake oder PMKID auf **Upload to OnlineHashCrack** tippen und bestätigen.
3. Die Datei (`.pcap`, `.cap` oder `.pcapng`, bis 100 MB) geht an onlinehashcrack.com; die Ergebniskarte zeigt, wie viele Hashes angenommen, schon eingereicht oder abgelehnt wurden.
4. Aufgabe und Status stehen in deinem OnlineHashCrack-Dashboard, die Benachrichtigung kommt per E-Mail.

### 7. Handy-WLAN mit Root (optional)
Auf einem gerooteten Handy fragt der erste Start **Use the phone's own Wi-Fi (root)** oder **USB OTG only** (mit „Don't ask again“); änderbar in **Settings → Phone Wi-Fi (root)**.

- **Scan** — der `wpa_supplicant` von Android macht einen verwalteten Scan (die Ergebnisse tragen ein WPS-Flag), ganz ohne OTG-Adapter.
- **PBC WPS** — ein Push-Button-Austausch über den Supplicant des Handys.
- **PixieDust** — wie bei OneShot: ein eigener Supplicant (`-dd -K`) und das eingebaute `tcpdump` fangen M1–M3 ab, die pixiewps-Engine holt den PIN offline zurück, danach liest ein zweiter Austausch mit dem echten PIN den Network Key. Der System-Supplicant wird gestoppt und danach neu gestartet.
- Aufnahme, PMKID und versteckte SSID brauchen weiterhin USB; Handys ohne Root sehen die Root-Abfrage nie.

## Unterstützte Hardware

Die Spalte **Bänder** sagt, ob der Adapter bis 5/6 GHz kommt oder nur 2,4 GHz kann.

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

## Screenshots (1.1.2)

Diese Screenshots wurden auf einem echten Handy mit **1.1.2** gemacht — sie zeigen den Tools-Screen, das Wi‑Fi-Audit, den Offline-Cracker, den OnlineHashCrack-Upload, das Telefon-Wi‑Fi mit Root und In-App-Updates.

| Netzwerk‑Detail | Capture‑Screen | Ergebnis | Scan‑Screen |
|---|---|---|---|
| ![Netzwerk‑Detail](docs/screenshots/screen1.jpg) | ![Capture‑Screen](docs/screenshots/screen2.jpg) | ![Ergebnis](docs/screenshots/screen3.jpg) | ![Scan‑Screen](docs/screenshots/screen4.jpg) |

| Tools‑Screen | WPA Cracker |
|---|---|
| ![Tools‑Screen](docs/screenshots/screen5.jpg) | ![WPA Cracker](docs/screenshots/IMG_20261204_225415.jpg) |

- **Netzwerk‑Detail** — Aktionskarten für Handshake‑Capture und PixieDust‑Angriff, mit Sicherheits‑, Kanal‑ und WPS‑Details des Netzwerks.
- **Capture‑Screen** — fünfstufige Capture‑Ansicht mit dem Dialog „Handshake saved“ und dem Speicherpfad.
- **Ergebnis** — Übersicht über gefundene PIN und PSK mit Kopier‑Buttons und „New scan“.
- **Scan‑Screen** — Netzwerkliste mit Signal, WPS‑Badges, Client‑Anzahl und Adapter/Scan‑Buttons.
- **Tools‑Screen** — WPA Cracker, Capture‑Konverter, Hash‑Manager, Crack‑Test, Rogue‑AP‑Check, Einstellungen, GitHub‑Link.
- **WPA Cracker** — Offline-Wörterbuch-Angriff: Hash- und Wortlistenauswahl, Live-Fortschritt, Geschwindigkeit und Restzeit.

## Oberfläche und Updates

- **Scan** — Zugangspunkte in der Nähe, stärkstes Signal zuerst, mit Hersteller und Modell; Herz-Button und Telegram oben im Kopf.
- **Netzwerk** — Karte mit BSSID, Kanal, Verschlüsselung, WPS-Version, Zahl der Clients und dann **Wi‑Fi audit**, **Capture WPA handshake**, **PMKID**.
- **Capture** — fünf Phasen, einfach erklärt, und ein einziger Start/Stop-Button.
- **Erfolg/Fehler** — Pfad mit Open/Copy oder rotes X mit Grund und **Copy log**.
- **Tools** — WPA Cracker, Capture converter, Hash manager, Test crack, Rogue AP check, Settings, Projektlink.
- **Settings** — Handshake-Speicher, Scan-Dauer, OnlineHashCrack-E-Mail, Updates, Sprache, Adapter-Treiber, Handy-WLAN (Root)-Modus, Support-Karte, „alle Netze anzeigen“.
- **Verlauf** — Tabs **Handshake** / **PixieDust**; Clear löscht nur den Tab, den du gerade siehst.
- **Support** — Herz-Button, Karte in Settings, einmaliger Link nach dem ersten Erfolg.

**Updates:**
1. Beim Start mit Verbindung liest die App `docs/update.json` von GitHub (offline bleibt sie still).
2. Neue Version → dezente Benachrichtigung + Dialog: **What's new / Later / Download**.
3. **Download** lädt die APK in der App (Vordergrunddienst + Fortschrittsbalken + Benachrichtigung — kein `DownloadManager`) und prüft danach SHA-256 + Signaturzertifikat; stimmt irgendwas nicht, wird die Datei gelöscht und die Installation blockiert.
4. Die Benachrichtigung „bereit zur Installation“ öffnet den eingebauten Installer, der nochmal prüft und beim Tippen auf Install an den System-Installer übergibt.
5. **Later** blendet diese Version bis zur nächsten aus; **What's new** klappt nach dem Update offline aus dem eingebauten Changelog und unter **About → Release notes**.

## Ehrliche Grenzen

- Ein Modell in der Liste ist ein **Hinweis**, kein Versprechen — Chipsätze und Firmware sind verschieden, und die App behauptet keine Lücke, bevor sie es versucht hat.
- **Kein PIN-Raten online** — PIN-Liste und Online-Raten wurden in 1.1.x entfernt. Auf USB ist PBC WPS der einzige Weg. Auf einem gerooteten Handy kommt im Handy-WLAN-Modus PixieDust dazu: zwei WPS-Austausche und danach den PIN offline mit pixiewps wiederherstellen.
- **Keine Umgehung des Lockouts** — ein PBC-Versuch, dann Stopp und Bericht.
- **PMKID** braucht ein WPA2-PSK-Netz auf 2,4 GHz, das den PMKID wirklich preisgibt.
- **Masken-Knacken ist begrenzt** auf 10.000.000 Kandidaten; ein Handy ist langsamer als eine GPU.
- **Nur 2,4 GHz** bei den meisten günstigen Adaptern — 5/6 GHz braucht die Adapter weiter oben; nicht unterstützte Kanäle werden abgelehnt und nicht vorgetäuscht.
- **USB-OTG ohne Root** — der USB-Weg läuft über den Adapter und die eingebauten Treiber. Root und der `wpa_supplicant` des Handys werden nur genutzt, wenn du auf einem gerooteten Gerät den Handy-WLAN-Modus einschaltest; nicht jedes interne Funkmodul kann Monitor-Modus, und PixieDust braucht einen Supplicant, der mit WPS gebaut wurde.
- **Hier wird kein Test auf einem echten Gerät behauptet** — bau es selbst und probier es auf deinem Handy, deinem Adapter und deinem Netz aus.

## FAQ

<details>
<summary><strong>Ist das legal?</strong></summary>
Das eigene Netz prüfen oder ein Netz, für das du eine schriftliche Erlaubnis hast — dafür ist die App gedacht. Ein fremdes Netz anzugreifen ist in den meisten Ländern illegal.
</details>

<details>
<summary><strong>Warum ist die APK so groß?</strong></summary>
Darin stecken Python 3.11 (Chaquopy), libusb, die Engine, Firmware, das native pixiewps und die Root-Werkzeuge (`tcpdump`), die beim Installieren entpackt werden.
</details>

<details>
<summary><strong>Braucht man Internet?</strong></summary>
Nein — Scan, Aufnahme, PMKID, Check und Cracker laufen offline. Nur Update-Check/-Download, Wortlisten und der optionale OnlineHashCrack-Upload gehen ins Netz.
</details>

<details>
<summary><strong>Werden meine Passwörter verschickt?</strong></summary>
Nein. Handshakes, PINs und Passwörter bleiben im privaten Speicher der App auf dem Gerät. Nichts wird von allein hochgeladen; der einzige Upload ist der optionale OnlineHashCrack-Upload, den du bestätigst (er schickt die ausgewählte Aufnahmedatei, nicht deine PINs oder Passwörter, an onlinehashcrack.com).
</details>

<details>
<summary><strong>Kann ich eine Aufnahme von einem anderen Tool knacken?</strong></summary>
Ja. Öffne die `.hc22000` direkt im Cracker oder importiere `.pcap` / `.pcapng` / `.cap` und lass den Konverter sie vorbereiten.
</details>

## Projekt unterstützen

PixieCoreX ist kostenlos und unabhängig. Wenn es dir hilft, freut sich jedes bisschen — kopier dir eine Adresse aus deiner Wallet:

| Coin | Adresse |
|---|---|
| <img src="https://cdn.simpleicons.org/bitcoin/F7931A" width="18" height="18" alt="Bitcoin" /> **Bitcoin (BTC)** | `bc1qkcxl9wssq0ulfkapshupu6s4p9m9spyypgyudw` |
| <img src="https://cdn.simpleicons.org/ethereum/627EEA" width="18" height="18" alt="Ethereum" /> **Ethereum (ETH)** | `0x785D5A5a29FC25D7460095f8c09CEC4C6c10c8e0` |
| <img src="https://cdn.simpleicons.org/litecoin/345D9D" width="18" height="18" alt="Litecoin" /> **Litecoin (LTC)** | `ltc1qpsn499zgzu9sqap67w8l4vumjlda3mk7gnrnfc` |
| <img src="https://cdn.simpleicons.org/solana/9945FF" width="18" height="18" alt="Solana" /> **Solana (SOL)** | `8xnMikxK2SADx4ZAo46WRZ6cMZ2gdLjhegNi1PBuf1oe` |
| <img src="docs/icons/tron.png" width="18" height="18" alt="Tron" /> **Tron (TRX)** | `TXUYnmCwXAXV7HRntyKzkkrZSDRaBVTFzK` |
| <img src="https://cdn.simpleicons.org/tether/26A17B" width="18" height="18" alt="Tether" /> **USDT (TRC20)** | `TDaku4eHSeTWAGYEJWUKj3ujXuYFg5u6Ve` |

Die Adressen sind nur zur Info — PixieCoreX verlangt nie Geld, um eine Funktion freizuschalten. Kontakt: [t.me/PixieDustapp](https://t.me/PixieDustapp)

## Code und Lizenz

Kompletter Quellcode, Build-Anleitung, Versionshinweise und signierte APK: **https://github.com/mohadexter/PixieCoreX**

GPL-2.0 — Java/XML für die Oberfläche, Python für die Engine, libusb fürs Funkmodul. USB-OTG braucht kein Root; Root ist optional und nur für den Handy-WLAN-Modus nötig. Siehe [LICENSE](LICENSE) und [NOTICE](NOTICE).
