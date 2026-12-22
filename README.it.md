<p align="center">
  <a href="README.md">English</a> •
  <a href="README.ar.md">العربية</a> •
  <a href="README.de.md">Deutsch</a> •
  <a href="README.es.md">Español</a> •
  <a href="README.fr.md">Français</a> •
  <a href="README.id.md">Bahasa Indonesia</a> •
  <b>Italiano</b> •
  <a href="README.ja.md">日本語</a> •
  <a href="README.pt.md">Português</a> •
  <a href="README.ru.md">Русский</a> •
  <a href="README.tr.md">Türkçe</a> •
  <a href="README.zh-CN.md">简体中文</a>
</p>

# PixieCoreX — Audit di sicurezza Wi‑Fi e cattura di handshake da Android

<p align="center">
  <a href="https://github.com/mohadexter/PixieCoreX/releases/tag/v1.1.2">
    <img src="https://img.shields.io/badge/Release-1.1.2-blue" alt="Release 1.1.2">
  </a>
  <img src="https://img.shields.io/badge/Platform-Android-green?logo=android" alt="Android">
  <img src="https://img.shields.io/badge/License-GPL--2.0-blue" alt="GPL-2.0">
</p>

<p align="center">
  <a href="ARTICLE.md">📄 Articolo tecnico (EN)</a> •
  <a href="README-BUILD.md">🔧 Guida alla compilazione (AR)</a> •
  <a href="https://t.me/PixieDustapp">💬 Telegram</a>
</p>

**Scansiona, cattura, cracca e verifica il Wi‑Fi da un telefono Android via USB OTG — senza root, con una modalità Wi‑Fi del telefono opzionale sui dispositivi con root.**

## Scarica l'APK 📥

**[PixieCoreX 1.1.2 — releases/tag/v1.1.2](https://github.com/mohadexter/PixieCoreX/releases/tag/v1.1.2)**

- File: `PixieCoreX-1.1.2.apk` — 33.445.608 byte
- SHA-256: `1ad7aaee3123236189963f419b27bb75d0d9322693981eb3ac8db1343dca69fb`
- Pacchetto: `ma.pixiedust.app` — si installa sopra 1.1.1 e conserva impostazioni e cronologia

## Novità della 1.1.2

**Nuovo**
- **Caricamento su OnlineHashCrack** — invia un handshake o un PMKID catturato direttamente dall'app: aggiungi una volta l'email del tuo account gratuito in Settings, conferma, e il risultato appare nella tua dashboard OnlineHashCrack. Senza password né chiave API.
- **Wi‑Fi del telefono con root** *(opzionale)* — un telefono con root può usare il proprio Wi‑Fi: scegli una volta all'avvio tra Wi‑Fi del telefono (root) o solo USB OTG, con attivazione automatica del Wi‑Fi se serve. Modificabile in Settings. I telefoni senza root non sono interessati.
- **Aggiornamenti nell'app** — il download avviene in PixieCoreX con barra di progresso e notifica, poi verifica (SHA-256 + certificato di firma) e installazione dall'installer integrato — niente in coda nell'app Download di sistema.
- **Sostieni il progetto** — pulsante cuore accanto a Telegram nella schermata di scansione, scheda Support in Settings, link di supporto una tantum dopo il primo risultato riuscito e USDT (TRC20) aggiunto agli indirizzi di donazione. Nessuna funzione bloccata dietro un pagamento.

**Miglioramenti**
- **Copy log** — dopo un errore copia un breve blocco diagnostico (dispositivo, adattatore, fase, coda del log; PIN/PSK mascherati).
- **Pulsante WPA Cracker** — ora ambra e posizionato subito sotto **Upload to OnlineHashCrack** su un handshake o PMKID catturato.
- **PixieDust più veloce** — motore pixiewps nativo integrato (`libpixie_crack.so`), con fallback forward-Ralink.
- **Catture PMKID** — la raccolta salva anche un `.pcap` accanto al `.hc22000`.

**Correzioni**
- **Inizializzazione degli adattatori USB su Android** — tentativi MT7601U e gestione RTL8812AU.
- **Scansione dei canali** — un salto di canale bloccato non interrompe più la scansione.
- **Sessioni WPS** — gestione e chiusura delle sessioni più pulite.
- **Gestione USB e diagnostica** — report di errore e recupero più chiari.

## Descrizione breve

**PixieCoreX** è un banco di lavoro Android per l'audit Wi‑Fi. Funziona con un adattatore **USB OTG** senza root e, su un telefono con root, può usare in opzione **il Wi‑Fi del telefono stesso**:

1. **Scansiona** i punti di accesso vicini e scegli il bersaglio.
2. **Cattura** un handshake WPA a 4 vie, oppure **raccogli un PMKID** senza aspettare un client.
3. **Converti** una cattura nel formato `hashcat` (`.hc22000`).
4. **Cracca** il file offline sul telefono: wordlist, lista integrata, varianti dello SSID o maschera.
5. **Carica** handshake o PMKID su **OnlineHashCrack** (opzionale, senza password né chiave API).
6. **Verifica** la rete con tre controlli: **PBC WPS**, **rivela SSID nascosto** ed **Evil twin**.

L'interfaccia è **Java + XML**; il motore radio è **Python 3.11** (Chaquopy) su **libusb**. La modalità USB OTG non richiede root e non tocca `wpa_supplicant`; la modalità Wi‑Fi del telefono opzionale richiede root e pilota il supplicant del telefono. Nessun secondo dispositivo.

## Funzionalità

| Capacità | Dettagli |
|---|---|
| 🤝 **Cattura handshake WPA 4-way** | Validata dal validatore integrato prima di salvare un pcap |
| 🆔 **Raccolta PMKID** | Una associazione forgiata e lettura del PMKID dal primo EAPOL — senza aspettare un client. WPA2-PSK su 2,4 GHz. Salva anche un `.pcap` (beacon + M1) accanto al `.hc22000` |
| ☁️ **Caricamento su OnlineHashCrack** *(opzionale)* | Aggiungi l'email dell'account gratuito in Settings, conferma, la cattura va su onlinehashcrack.com; risultato nella tua dashboard. Senza password né chiave API |
| 📱 **Wi‑Fi del telefono con root** *(opzionale)* | Scelta unica all'avvio (Wi‑Fi del telefono o solo USB OTG, modificabile in Settings): scansione gestita, PBC WPS e PixieDust tramite il Wi‑Fi del telefono. Telefoni senza root non interessati |
| ⚡ **Motore PixieDust** | Recupero PIN WPS con il motore **pixiewps** nativo integrato (`libpixie_crack.so`), fallback forward-Ralink, senza attacco PIN online |
| 🔑 **Cracker WPA offline** | Un `.hc22000` contro una wordlist sul dispositivo: liste GitHub, lista integrata, varianti dello SSID o maschera (fino a 10.000.000 candidati) |
| ⚡ **Pulsante WPA Cracker** | Dopo una cattura riuscita, pulsante ambra sotto **Upload to OnlineHashCrack** che apre il cracker con il file caricato |
| 🔁 **Convertitore di catture** | `.pcap`, `.pcapng` o `.cap` in `hashcat -m 22000` offline; formato rilevato dai byte |
| 🧰 **Gestore hash** | Unisce `.hc22000`, elimina duplicati, ispeziona reti, esporta il set o un CSV |
| 🚀 **Test di velocità** | Misura i tentativi PBKDF2/s su questo telefono senza toccare la radio |
| 📶 **Audit PBC WPS** | Una sessione push-button dopo aver premuto il pulsante WPS del router; il PSK appare con Copy |
| 🕵️ **Rivela SSID nascosto** | Campagna di probe limitata che recupera il nome della rete nascosta |
| 👥 **Controllo Evil twin** | Confronta tutti gli AP con lo stesso nome dell'ultima scansione e segnala un clone più debole o un altro produttore — senza trasmettere nulla |
| 🛰️ **Controllo Rogue AP** | Stesso confronto su tutta l'ultima scansione, da Tools, report in sola lettura |
| 🟢 **Router noti** | Database offline di oltre 800 router con WPS debole (Ralink / Realtek / Broadcom) |
| 📡 **Tabella client in tempo reale** | Traccia indirizzi MAC e potenza del segnale durante scansione/cattura |
| 📶 **Lista ordinata per segnale** | I più forti per primi, con produttore e modello se noti, in cache |
| 📁 **Archiviazione handshake** | In `Download/Handshake` (non `Android/data`), modificabile in Settings |
| 📊 **Risultati e cronologia privata** | Due schede **Handshake** / **PixieDust**, solo locali |
| ❌ **Errori onesti + Copy log** | Ogni errore mostra una X rossa e il motivo reale; **Copy log** copia una diagnostica breve (dispositivo, adattatore, fase, log; PIN/PSK mascherati) |
| 🔄 **Aggiornamenti integrati** | Controllo changelog GitHub; download interno con barra e notifica; verifica SHA-256 + certificato; installazione con un tocco dall'installer integrato |
| ❤️ **Sostieni il progetto** | Pulsante cuore nell'header della scansione, scheda Support in Settings, link di supporto una tantum dopo il primo successo, indirizzi BTC / ETH / LTC / SOL / TRX / USDT (TRC20) con copia in un tocco — nessuna funzione a pagamento |
| 🌍 **12 lingue** | English, Français, العربية (RTL), Español, Português, Русский, 中文, Türkçe, Deutsch, Italiano, 日本語, Bahasa Indonesia |
| **Font di sistema** | Roboto (font Android); solo tema chiaro |

## Strumenti e audit Wi‑Fi

**Schermata Tools** (senza adattatore): WPA Cracker con wordlist, convertitore di catture, gestore hash, test di velocità, controllo Rogue AP, Settings e link del progetto GitHub.

**Audit Wi‑Fi** all'apertura di una rete:

| Controllo | Cosa fa | Limite |
|---|---|---|
| **PBC WPS** | Una sessione WPS push-button; il router restituisce il PSK. Premi prima il pulsante WPS | Un tentativo poi si ferma |
| **Rivela SSID nascosto** | Campagna di probe limitata e confronto delle risposte per recuperare il nome | Numero limitato; nessun flood |
| **Evil twin** | Confronta tutti gli AP con lo stesso nome nell'ultima scansione; clone più debole o altro produttore viene segnalato | Sola lettura |

Sugli adattatori USB, **PBC WPS** è l'unica via WPS. Su un telefono con root, la modalità **Wi‑Fi del telefono** aggiunge **PixieDust** (stile OneShot): due scambi WPS via supplicant del telefono e poi recupero offline del PIN con il motore pixiewps — senza attacco PIN online né flood deauth. Le righe provenienti dal Wi‑Fi del telefono offrono **PBC WPS** e **PixieDust**; cattura, PMKID e SSID nascosto richiedono ancora un adattatore USB.

## Architettura tecnica

| Livello | Stack |
|---|---|
| Interfaccia | Java + XML, 12 lingue |
| Motore | Python 3.11 (Chaquopy) + libusb 1.0.30 |
| Nativo | `libwpa.so` / `libwpa_ce.so` (PBKDF2 / WPA), `libpixie_crack.so` (pixiewps), driver per chipset |
| Root (opzionale) | Wi‑Fi del telefono: `su` + `wpa_supplicant` / `wpa_cli` + `tcpdump` integrato per PixieDust |
| ABI | `arm64-v8a`, `armeabi-v7a` *(niente x86 né emulatore)* |
| Firma | Release, v2 — SHA-256 del certificato `18fab90662b96344e4548c36bcc5eebbb7c714582af2b120b746cdbfcfabb17c` |
| Aggiornamenti | `docs/update.json` all'avvio (silenzioso offline) → download interno con barra e notifica → verifica SHA-256 + certificato → installer integrato |

## Supporto Android

| Proprietà | Valore |
|---|---|
| `minSdk` | 21 — Android 5.0 (Lollipop) |
| `targetSdk` / `compileSdk` | 34 — Android 14 |
| ABI | `arm64-v8a`, `armeabi-v7a` |
| Lingue | 12 |
| Tema | Solo chiaro |
| Root | Opzionale — solo per la modalità Wi‑Fi del telefono; USB OTG senza root |
| Permesso Internet | Solo per controllo/download aggiornamenti, download wordlist e caricamento OnlineHashCrack opzionale |

Funziona su Android 5.0 e successivi con USB OTG (gli adattatori ad alta potenza possono richiedere un hub alimentato); un telefono con root può usare in opzione il proprio Wi‑Fi.

## Sicurezza e privacy

- **USB OTG senza root** — niente `wpa_supplicant` e nessun secondo dispositivo. Root richiesto solo se scegli la modalità Wi‑Fi del telefono.
- **PBC WPS un solo tentativo** — nessun nuovo tentativo, nessun attacco PIN online, nessuna lista PIN.
- **PixieDust sul Wi‑Fi del telefono (root, opzionale)** — due scambi WPS tramite il supplicant del telefono per recuperare il PIN offline e leggere il PSK. Gira solo dopo aver scelto la modalità Wi‑Fi del telefono e accettato il dialogo di consenso. Nessun WEP.
- **Rivela SSID nascosto** — campagna di probe limitata, poi si ferma e riporta.
- **Evil twin** e **Rogue AP** — sola lettura dell'ultima scansione; non trasmettono nulla.
- **Deauth opzionale durante la cattura** — limitato e mirato, mai un flood. Usare solo su reti autorizzate.
- **Raccolta PMKID** — una associazione forgiata e lettura della risposta; nessun deauth ai client.
- **Dati sul dispositivo**: handshake, PIN e password restano nell'archivio privato dell'app; cancellare la cronologia li elimina. **Niente viene caricato automaticamente.** L'unica uscita è il caricamento OnlineHashCrack opzionale che confermi (invia il file di cattura scelto a onlinehashcrack.com per l'email inserita); **Copy log** copia solo diagnostica mascherata (PIN/PSK nascosti).
- **Chiamate di rete**: controllo/download aggiornamenti, catalogo e download wordlist, caricamento OnlineHashCrack opzionale.

## Come funziona

### 1. Cattura dell'handshake WPA 4-way
L'app si sintonizza sulla rete bersaglio e ascolta un handshake client (M1–M4). Se nessun client si riconnette da solo, raffiche di deauth **limitate e mirate** vengono inviate ai client già visti su quel BSSID (max 3 client × 3 giri, 4 raffiche max). Il pcap viene salvato **solo** se il validatore trova una coppia craccabile.

### 2. Raccolta PMKID
Associazione forgiata unica e lettura del PMKID dal primo EAPOL. Se l'AP non lo espone, viene riportato onestamente. WPA2-PSK su 2,4 GHz. `.hc22000` e `.pcap` (beacon + M1) salvati insieme.

### 3. Audit PBC WPS
Premi il pulsante WPS del router, l'app apre l'adattatore e avvia **una sessione**. Successo = scheda PSK con Copy; errore = X rossa con il motivo, senza loop di tentativi.

### 4. Rivela SSID nascosto
Campagna di probe limitata al BSSID nascosto e confronto delle risposte; il risultato è il nome oppure il numero di probe e il motivo.

### 5. Controllo Evil twin
Raggruppa tutti gli AP con lo stesso nome nell'ultima scansione; clone più debole o OUI diverso viene segnalato. Sola lettura.

### 6. Caricamento su OnlineHashCrack (opzionale)
1. In **Settings → OnlineHashCrack**, inserisci l'email del tuo account gratuito (nessuna password o chiave API memorizzata).
2. Dopo aver catturato un handshake o PMKID, tocca **Upload to OnlineHashCrack** e conferma.
3. Il file (`.pcap`, `.cap` o `.pcapng`, fino a 100 MB) viene inviato a onlinehashcrack.com; la scheda risultato mostra hash accettati, già inviati o rifiutati.
4. Il task e lo stato appaiono nella tua dashboard OnlineHashCrack e la notifica arriva all'email dell'account.

### 7. Wi‑Fi del telefono con root (opzionale)
Su un telefono con root, il primo avvio propone **Use the phone's own Wi-Fi (root)** o **USB OTG only** (con "Don't ask again"); modificabile in **Settings → Phone Wi-Fi (root)**.

- **Scansione** — il `wpa_supplicant` di Android esegue una scansione gestita (risultati con flag WPS), senza adattatore OTG.
- **PBC WPS** — uno scambio push-button tramite il supplicant del telefono.
- **PixieDust** — stile OneShot: un supplicant privato (`-dd -K`) e il `tcpdump` integrato catturano M1–M3, il motore pixiewps recupera il PIN offline, poi un secondo scambio con il PIN reale legge la Network Key. Il supplicant di sistema viene fermato e poi riavviato.
- Cattura, PMKID e SSID nascosto richiedono ancora un adattatore USB; i telefoni senza root non vedono mai la richiesta di root.

## Hardware supportato

La colonna **Bande** indica se l'adattatore raggiunge 5/6 GHz o è limitato a 2,4 GHz.

| Gruppo | Chipset | Adattatore / variante | Bande |
|---|---|---|---|
| Ralink | RT5370 | — | Solo 2,4 GHz |
| Ralink | RT5372 | — | 2,4 / 5 GHz |
| Ralink | RT5572 | MIMO | 2,4 / 5 GHz |
| Ralink | RT3070 | high power | Solo 2,4 GHz |
| Ralink | RT2570 | legacy | Solo 2,4 GHz |
| MediaTek | MT7601U | (Ralink id) | Solo 2,4 GHz |
| MediaTek | MT7610U | AC600 | 2,4 / 5 GHz |
| MediaTek | MT7612U | AC1200 | 2,4 / 5 GHz |
| MediaTek | MT7921AU | Wi-Fi 6 | 2,4 / 5 GHz |
| MediaTek | MT7925U | Wi-Fi 7 | 2,4 / 5 / 6 GHz |
| Atheros | AR9271 | AWUS036NHA | Solo 2,4 GHz |
| Realtek | RTL8187 / RTL8188EUS / RTL8192FU | — | Solo 2,4 GHz |
| Realtek | RTL8188FTV | — | Solo 2,4 GHz |
| Realtek | RTL8192EU | DWA-131 rev. E | Solo 2,4 GHz |
| Realtek | RTL8192CU / RTL8188CU / RTL8188RU *(sperimentale)* | AWUS036NHR, EW-7811Un, WNA1000M | Solo 2,4 GHz |
| Realtek | RTL8812AU | AWUS036ACH | 2,4 / 5 GHz |
| Realtek | RTL8814AU | AC1900 | 2,4 / 5 GHz |
| Realtek | RTL8821AU | AC600 | 2,4 / 5 GHz |
| Realtek | RTL8822BU | AC1200 | 2,4 / 5 GHz |
| Realtek | RTL8922AU | Wi-Fi 7 | 2,4 / 5 / 6 GHz |
| Realtek | RTL8811CU / RTL8822CU | — | 2,4 / 5 GHz |
| TP-Link | RTL8192EU | TL-WN821N v5/v6, TL-WN822N v4, TL-WN823N v2/v3 | Solo 2,4 GHz |
| TP-Link | RTL8188EUS | TL-WN722N v2/v3 | Solo 2,4 GHz |
| TP-Link | Archer T2U Plus | — | 2,4 / 5 GHz |

Solo ARM — `arm64-v8a` e `armeabi-v7a`.

## Interfaccia e aggiornamenti

- **Scan** — punti di accesso vicini, segnale più forte per primo, con produttore e modello; pulsante cuore e Telegram nell'header.
- **Rete** — scheda con BSSID, canale, cifratura, versione WPS, numero client, poi **Wi‑Fi audit**, **Capture WPA handshake**, **PMKID**.
- **Capture** — cinque fasi con spiegazione semplice e un solo pulsante Start/Stop.
- **Successo/errore** — percorso con Open/Copy, oppure X rossa e motivo con **Copy log**.
- **Tools** — WPA Cracker, Capture converter, Hash manager, Test crack, Rogue AP check, Settings, link del progetto.
- **Settings** — archiviazione handshake, durata scansione, email OnlineHashCrack, aggiornamenti, lingua, driver adattatore, modalità Wi‑Fi del telefono (root), scheda Support, "mostra tutte le reti".
- **Cronologia** — schede **Handshake** / **PixieDust**; Clear cancella solo la scheda visibile.
- **Support** — pulsante cuore, scheda in Settings, link una tantum dopo il primo successo.

**Aggiornamenti:**
1. All'avvio con connessione l'app legge `docs/update.json` da GitHub (silenzioso offline).
2. Versione più recente → notifica a bassa priorità + dialogo: **What's new / Later / Download**.
3. **Download** scarica l'APK dentro l'app (servizio in primo piano + barra di progresso + notifica — nessun `DownloadManager`), poi verifica SHA-256 + certificato di firma; qualsiasi differenza cancella il file e blocca l'installazione.
4. La notifica "pronto per l'installazione" apre l'installer integrato, che riverifica e passa all'installer di sistema quando tocchi Install.
5. **Later** nasconde quel rilascio fino al successivo; **What's new** funziona offline dopo l'aggiornamento dal changelog integrato e in **About → Release notes**.

## Limiti onesti

- Un modello nella lista è un **indizio**, non una promessa — chipset e firmware variano e l'app non dichiara mai una falla prima del tentativo.
- **Nessun attacco PIN online** — lista PIN e tentativi PIN online sono stati rimossi in 1.1.x. Su USB, PBC WPS è l'unica via. Su un telefono con root, la modalità Wi‑Fi del telefono aggiunge PixieDust: due scambi WPS e recupero offline del PIN con pixiewps.
- **Nessun aggiramento del lockout** — un tentativo PBC, poi si ferma e riporta.
- **PMKID** richiede una rete WPA2-PSK a 2,4 GHz che esponga davvero il PMKID.
- **La maschera è limitata** a 10.000.000 candidati; un telefono è più lento di una GPU.
- **Solo 2,4 GHz** sulla maggior parte degli adattatori economici — 5/6 GHz richiede gli adattatori sopra; i canali non supportati vengono rifiutati, non simulati.
- **USB OTG senza root** — la via USB passa dall'adattatore e dai driver integrati. Root e `wpa_supplicant` del telefono si usano solo se attivi la modalità Wi‑Fi del telefono su un dispositivo con root; non tutte le radio interne supportano la modalità monitor e PixieDust richiede un supplicant compilato con WPS.
- **Nessun test su dispositivo reale dichiarato qui** — compila e prova sul tuo telefono, adattatore e rete.

## FAQ

<details>
<summary><strong>È legale?</strong></summary>
Verificare la propria rete, o una rete per cui si ha un permesso scritto, è l'uso previsto. Attaccare una rete che non possiedi è illegale nella maggior parte dei paesi.
</details>

<details>
<summary><strong>Perché l'APK è così grande?</strong></summary>
Contiene Python 3.11 (Chaquopy), libusb, il motore, i firmware, pixiewps nativo e gli strumenti root (`tcpdump`), estratti all'installazione.
</details>

<details>
<summary><strong>Serve Internet?</strong></summary>
No — scansione, cattura, PMKID, audit e cracker funzionano offline. Solo controllo/download aggiornamenti, wordlist e caricamento OnlineHashCrack opzionale toccano la rete.
</details>

<details>
<summary><strong>Le mie password vengono inviate?</strong></summary>
No. Handshake, PIN e password restano nell'archivio privato del dispositivo. Niente viene caricato automaticamente; l'unico caricamento è l'OnlineHashCrack opzionale che confermi (invia il file di cattura scelto, non PIN o password, a onlinehashcrack.com).
</details>

<details>
<summary><strong>Posso craccare una cattura di un altro strumento?</strong></summary>
Sì. Apri il `.hc22000` direttamente nel cracker, oppure importa `.pcap` / `.pcapng` / `.cap` e lascia che il convertitore lo prepari.
</details>

## Sostieni il progetto

PixieCoreX è gratuito e indipendente. Se ti è utile, qualsiasi importo aiuta — copia un indirizzo dal tuo wallet:

| Moneta | Indirizzo |
|---|---|
| <img src="https://cdn.simpleicons.org/bitcoin/F7931A" width="18" height="18" alt="Bitcoin" /> **Bitcoin (BTC)** | `bc1qkcxl9wssq0ulfkapshupu6s4p9m9spyypgyudw` |
| <img src="https://cdn.simpleicons.org/ethereum/627EEA" width="18" height="18" alt="Ethereum" /> **Ethereum (ETH)** | `0x785D5A5a29FC25D7460095f8c09CEC4C6c10c8e0` |
| <img src="https://cdn.simpleicons.org/litecoin/345D9D" width="18" height="18" alt="Litecoin" /> **Litecoin (LTC)** | `ltc1qpsn499zgzu9sqap67w8l4vumjlda3mk7gnrnfc` |
| <img src="https://cdn.simpleicons.org/solana/9945FF" width="18" height="18" alt="Solana" /> **Solana (SOL)** | `8xnMikxK2SADx4ZAo46WRZ6cMZ2gdLjhegNi1PBuf1oe` |
| <img src="docs/icons/tron.png" width="18" height="18" alt="Tron" /> **Tron (TRX)** | `TXUYnmCwXAXV7HRntyKzkkrZSDRaBVTFzK` |
| <img src="https://cdn.simpleicons.org/tether/26A17B" width="18" height="18" alt="Tether" /> **USDT (TRC20)** | `TDaku4eHSeTWAGYEJWUKj3ujXuYFg5u6Ve` |

Indirizzi solo informativi — PixieCoreX non chiede mai un pagamento per sbloccare una funzione. Contatto: [t.me/PixieDustapp](https://t.me/PixieDustapp)

## Codice e licenza

Codice sorgente completo, istruzioni di compilazione, note di rilascio e APK firmato: **https://github.com/mohadexter/PixieCoreX**

GPL-2.0 — Java/XML per l'interfaccia, Python per il motore, libusb per la radio. USB OTG senza root; root opzionale solo per la modalità Wi‑Fi del telefono. Vedi [LICENSE](LICENSE) e [NOTICE](NOTICE).
