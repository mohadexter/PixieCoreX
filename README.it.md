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

# PixieCoreX — Controlla la sicurezza del Wi‑Fi e cattura gli handshake da Android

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

## Scarica l'APK 📥

**[PixieCoreX 1.1.2 — releases/tag/v1.1.2](https://github.com/mohadexter/PixieCoreX/releases/tag/v1.1.2)**

- File: `PixieCoreX-1.1.2.apk` — 33.445.608 byte
- SHA-256: `1ad7aaee3123236189963f419b27bb75d0d9322693981eb3ac8db1343dca69fb`
- Pacchetto: `ma.pixiedust.app` — si installa sopra la 1.1.1 e tiene impostazioni e cronologia

## Novità della 1.1.2

**Nuovo**
- **Caricamento su OnlineHashCrack** — manda un handshake o un PMKID catturato dritto dall'app: metti una volta l'email del tuo account gratuito in Settings, conferma, e il risultato salta fuori nella tua dashboard OnlineHashCrack. Niente password né chiave API.
- **Wi‑Fi del telefono con root** *(opzionale)* — un telefono rootato può usare il proprio Wi‑Fi: al primo avvio scegli una volta Wi‑Fi del telefono (root) o solo USB OTG, e il Wi‑Fi si accende da solo se serve. Si cambia quando vuoi in Settings. I telefoni senza root non se ne accorgono.
- **Aggiornamenti dentro l'app** — il download parte in PixieCoreX con barra di progresso e notifica, poi si controlla (SHA-256 + certificato di firma) e si installa dall'installer integrato — nell'app Download di sistema non finisce niente.
- **Sostieni il progetto** — pulsante cuore accanto a Telegram nella schermata di scansione, scheda Support in Settings, link di supporto una volta sola dopo il primo risultato riuscito e USDT (TRC20) aggiunto agli indirizzi per le donazioni. Nessuna funzione bloccata a pagamento.

**Miglioramenti**
- **Copy log** — se qualcosa va storto copia un blocco corto di diagnosi (dispositivo, adattatore, fase, coda del log; PIN/PSK mascherati) da incollare nella chat di supporto.
- **Pulsante WPA Cracker** — ora è ambra e sta subito sotto **Upload to OnlineHashCrack** quando catturi un handshake o un PMKID.
- **PixieDust più veloce** — motore pixiewps nativo incluso (`libpixie_crack.so`), con fallback forward-Ralink.
- **Catture PMKID** — la raccolta salva anche un `.pcap` accanto al `.hc22000`.

**Correzioni**
- **Avvio degli adattatori USB su Android** — nuovi tentativi per MT7601U e gestione migliore dell'RTL8812AU.
- **Scansione dei canali** — un salto di canale bloccato non fa più saltare la scansione.
- **Sessioni WPS** — gestione e chiusura più pulite.
- **USB e diagnostica** — report degli errori e recupero più chiari.

## Descrizione breve

**PixieCoreX** è un attrezzo Android per controllare la sicurezza del Wi‑Fi. Funziona con un adattatore **USB OTG** senza root e, su un telefono rootato, può usare in più **il Wi‑Fi del telefono stesso**:

1. Scansiona gli access point intorno e scegli il bersaglio.
2. Cattura un handshake WPA a 4 vie, oppure **raccogli un PMKID** senza aspettare un client.
3. Converti la cattura nel formato `hashcat` (`.hc22000`).
4. Cracca il file offline sul telefono: wordlist, lista integrata, varianti dello SSID o maschera.
5. Carica handshake o PMKID su **OnlineHashCrack** (opzionale, senza password né chiave API).
6. Controlla la rete con tre verifiche: **PBC WPS**, **scopri SSID nascosto** ed **Evil twin**.

L'interfaccia è **Java + XML**; il motore radio è **Python 3.11** (Chaquopy) su **libusb**. La modalità USB OTG non chiede root e non tocca `wpa_supplicant`; la modalità Wi‑Fi del telefono, opzionale, vuole root e pilota il supplicant del telefono. Niente secondo dispositivo.

## Funzionalità

| Capacità | Dettagli |
|---|---|
| 🤝 **Cattura handshake WPA 4-way** | Il validatore integrato lo controlla prima di salvare un pcap |
| 🆔 **Raccolta PMKID** | Un'associazione finta e lettura del PMKID dal primo EAPOL — senza aspettare un client. WPA2-PSK su 2,4 GHz. Salva anche un `.pcap` (beacon + M1) accanto al `.hc22000` |
| ☁️ **Caricamento su OnlineHashCrack** *(opzionale)* | Metti l'email dell'account gratuito in Settings, conferma, e la cattura va su onlinehashcrack.com; il risultato lo vedi nella tua dashboard. Senza password né chiave API |
| 📱 **Wi‑Fi del telefono con root** *(opzionale)* | Scelta una volta all'avvio (Wi‑Fi del telefono o solo USB OTG, si cambia in Settings): scansione gestita, PBC WPS e PixieDust con il Wi‑Fi del telefono. I telefoni senza root non sono toccati |
| ⚡ **Motore PixieDust** | Recupera il PIN WPS con il **pixiewps** nativo incluso (`libpixie_crack.so`), fallback forward-Ralink, senza tentare PIN online |
| 🔑 **Cracker WPA offline** | Un `.hc22000` contro una wordlist sul telefono: liste GitHub, lista integrata, varianti dello SSID o maschera (fino a 10.000.000 candidati) |
| ⚡ **Pulsante WPA Cracker** | Dopo una cattura riuscita, il pulsante ambra sta subito sotto **Upload to OnlineHashCrack** e apre il cracker con il file già caricato |
| 🔁 **Convertitore di catture** | `.pcap`, `.pcapng` o `.cap` in `hashcat -m 22000` offline; il formato si riconosce dai byte |
| 🧰 **Gestore hash** | Unisce `.hc22000`, toglie i doppioni, guarda le reti, esporta il set o un CSV |
| 🚀 **Test di velocità** | Misura quanti tentativi PBKDF2 al secondo fa questo telefono senza toccare la radio |
| 📶 **Controllo PBC WPS** | Una sessione push-button dopo che premi il pulsante WPS del router; il PSK salta fuori in una scheda con Copy |
| 🕵️ **Scopri SSID nascosto** | Una serie di probe limitata che tira fuori il nome della rete nascosta |
| 👥 **Controllo Evil twin** | Confronta tutti gli AP con lo stesso nome dell'ultima scansione e segnala un clone più debole o di un altro produttore — senza trasmettere niente |
| 🛰️ **Controllo Rogue AP** | Lo stesso confronto su tutta l'ultima scansione, da Tools, report in sola lettura |
| 🟢 **Router conosciuti** | Database offline con oltre 800 router deboli sul WPS (Ralink / Realtek / Broadcom) |
| 📡 **Tabella client in diretta** | Segue indirizzi MAC e potenza del segnale durante scansione/cattura |
| 📶 **Lista ordinata per segnale** | I più forti in cima, con produttore e modello se noti, tenuta in cache sul telefono |
| 📁 **Dove finiscono gli handshake** | In `Download/Handshake` (non in `Android/data`), si cambia in Settings |
| 📊 **Risultati e cronologia privata** | Due schede **Handshake** / **PixieDust**, tutto resta sul telefono |
| ❌ **Errori chiari + Copy log** | Ogni errore mostra una X rossa e il motivo vero; **Copy log** copia una diagnosi corta (dispositivo, adattatore, fase, log; PIN/PSK mascherati) |
| 🔄 **Aggiornamenti dentro l'app** | Controlla il changelog su GitHub; scarica dentro l'app con barra e notifica; verifica SHA-256 + certificato; installa con un tocco dall'installer integrato |
| ❤️ **Sostieni il progetto** | Pulsante cuore nell'header della scansione, scheda Support in Settings, link di supporto una volta dopo il primo successo, indirizzi BTC / ETH / LTC / SOL / TRX / USDT (TRC20) da copiare con un tocco — nessuna funzione a pagamento |
| 🌍 **12 lingue** | English, Français, العربية (RTL), Español, Português, Русский, 中文, Türkçe, Deutsch, Italiano, 日本語, Bahasa Indonesia |
| **Font di sistema** | Roboto (il font di Android); solo tema chiaro |

## Strumenti e controllo Wi‑Fi

**Schermata Tools** (non serve l'adattatore): WPA Cracker con wordlist, convertitore di catture, gestore hash, test di velocità, controllo Rogue AP, Settings e link del progetto su GitHub.

**Controllo Wi‑Fi** quando apri una rete:

| Verifica | Cosa fa | Limite |
|---|---|---|
| **PBC WPS** | Una sessione WPS push-button; il router restituisce il PSK. Prima premi il pulsante WPS | Un tentativo e poi si ferma |
| **Scopri SSID nascosto** | Serie di probe limitata e confronto delle risposte per tirare fuori il nome | Numero limitato; niente flood |
| **Evil twin** | Confronta tutti gli AP con lo stesso nome dell'ultima scansione; clone più debole o altro produttore viene segnalato | Sola lettura |

Sugli adattatori USB, **PBC WPS** è l'unica strada per il WPS. Su un telefono rootato, la modalità **Wi‑Fi del telefono** aggiunge **PixieDust** (stile OneShot): due scambi WPS tramite il supplicant del telefono e poi il PIN si recupera offline con il motore pixiewps — senza tentare PIN online né flood deauth. Le righe che arrivano dal Wi‑Fi del telefono offrono **PBC WPS** e **PixieDust**; cattura, PMKID e SSID nascosto vogliono ancora un adattatore USB.

## Architettura tecnica

| Livello | Stack |
|---|---|
| Interfaccia | Java + XML, 12 lingue |
| Motore | Python 3.11 (Chaquopy) + libusb 1.0.30 |
| Nativo | `libwpa.so` / `libwpa_ce.so` (PBKDF2 / WPA), `libpixie_crack.so` (pixiewps), driver per chipset |
| Root (opzionale) | Wi‑Fi del telefono: `su` + `wpa_supplicant` / `wpa_cli` + `tcpdump` integrato per PixieDust |
| ABI | `arm64-v8a`, `armeabi-v7a` *(niente x86 né emulatore)* |
| Firma | Release, v2 — SHA-256 del certificato `18fab90662b96344e4548c36bcc5eebbb7c714582af2b120b746cdbfcfabb17c` |
| Aggiornamenti | `docs/update.json` all'avvio (se sei offline resta zitto) → download dentro l'app con barra e notifica → verifica SHA-256 + certificato → installer integrato |

## Supporto Android

| Proprietà | Valore |
|---|---|
| `minSdk` | 21 — Android 5.0 (Lollipop) |
| `targetSdk` / `compileSdk` | 34 — Android 14 |
| ABI | `arm64-v8a`, `armeabi-v7a` |
| Lingue | 12 |
| Tema | Solo chiaro |
| Root | Opzionale — solo per la modalità Wi‑Fi del telefono; USB OTG senza root |
| Permesso Internet | Solo per controllo/download aggiornamenti, download delle wordlist e caricamento OnlineHashCrack opzionale |

Funziona da Android 5.0 in su con USB OTG (gli adattatori più affamati possono volere un hub alimentato); un telefono rootato può usare in più il proprio Wi‑Fi.

## Sicurezza e privacy

- **USB OTG senza root** — niente `wpa_supplicant` e niente secondo dispositivo. Il root si chiede solo se scegli la modalità Wi‑Fi del telefono.
- **PBC WPS un tentativo solo** — niente nuovi tentativi, niente PIN tentati online, niente lista di PIN.
- **PixieDust sul Wi‑Fi del telefono (root, opzionale)** — due scambi WPS tramite il supplicant del telefono per recuperare il PIN offline e leggere il PSK. Parte solo dopo che hai scelto la modalità Wi‑Fi del telefono e accettato il dialogo di consenso. Niente WEP.
- **Scopri SSID nascosto** — serie di probe limitata, poi si ferma e riferisce.
- **Evil twin** e **Rogue AP** — solo lettura dell'ultima scansione; non trasmettono niente.
- **Deauth opzionale durante la cattura** — limitato e mirato, mai un flood. Usalo solo su reti per cui hai il permesso.
- **Raccolta PMKID** — un'associazione finta e lettura della risposta; nessun deauth ai client.
- **Dati sul telefono**: handshake, PIN e password restano nello spazio privato dell'app; se cancelli la cronologia spariscono. **Niente parte da solo.** L'unica uscita è il caricamento OnlineHashCrack opzionale che confermi tu (manda la cattura scelta a onlinehashcrack.com per l'email che hai inserito); **Copy log** copia solo una diagnosi mascherata (PIN/PSK nascosti).
- **Chiamate di rete**: controllo/download aggiornamenti, catalogo e download delle wordlist e caricamento OnlineHashCrack opzionale.

## Come funziona

### 1. Cattura dell'handshake WPA 4-way
L'app si sintonizza sulla rete bersaglio e ascolta l'handshake di un client (M1–M4). Se nessun client si riconnette da solo, partono raffiche di deauth **limitate e mirate** verso i client già visti su quel BSSID (massimo 3 client × 3 giri, 4 raffiche al massimo). Il pcap si salva **solo** se il validatore trova una coppia craccabile.

### 2. Raccolta PMKID
Un'associazione finta e lettura del PMKID dal primo EAPOL. Se l'AP non lo mostra, te lo dice chiaramente. WPA2-PSK su 2,4 GHz. `.hc22000` e `.pcap` (beacon + M1) si salvano insieme.

### 3. Controllo PBC WPS
Premi il pulsante WPS del router, l'app apre l'adattatore e avvia **una sola sessione**. Riuscito = scheda PSK con Copy; fallito = X rossa con il motivo, senza giri di nuovi tentativi.

### 4. Scopri SSID nascosto
Serie di probe limitata al BSSID nascosto e confronto delle risposte; il risultato è il nome, oppure il numero di probe e il motivo.

### 5. Controllo Evil twin
Raggruppa tutti gli AP con lo stesso nome nell'ultima scansione; un clone più debole o un OUI diverso viene segnalato. Sola lettura.

### 6. Caricamento su OnlineHashCrack (opzionale)
1. In **Settings → OnlineHashCrack**, inserisci l'email del tuo account gratuito (non si salva né password né chiave API).
2. Dopo aver catturato un handshake o un PMKID, tocca **Upload to OnlineHashCrack** e conferma.
3. Il file (`.pcap`, `.cap` o `.pcapng`, fino a 100 MB) va su onlinehashcrack.com; la scheda del risultato dice quanti hash sono stati accettati, già inviati o rifiutati.
4. Il task e il suo stato compaiono nella tua dashboard OnlineHashCrack e la notifica arriva all'email dell'account.

### 7. Wi‑Fi del telefono con root (opzionale)
Su un telefono rootato, al primo avvio compare **Use the phone's own Wi-Fi (root)** oppure **USB OTG only** (con "Don't ask again"); si cambia in **Settings → Phone Wi-Fi (root)**.

- **Scansione** — il `wpa_supplicant` di Android fa una scansione gestita (i risultati portano il flag WPS), senza adattatore OTG.
- **PBC WPS** — uno scambio push-button tramite il supplicant del telefono.
- **PixieDust** — stile OneShot: un supplicant privato (`-dd -K`) e il `tcpdump` integrato catturano M1–M3, il motore pixiewps recupera il PIN offline, poi un secondo scambio con il PIN vero legge la Network Key. Il supplicant di sistema viene fermato e poi riavviato.
- Cattura, PMKID e SSID nascosto vogliono ancora l'adattatore USB; i telefoni senza root non vedono mai la richiesta di root.

## Hardware supportato

La colonna **Bande** dice se l'adattatore arriva a 5/6 GHz o si ferma a 2,4 GHz.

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

## Screenshot (1.1.2)

Questi screenshot sono stati fatti su un vero telefono con **1.1.2** — mostrano la schermata Tools, l'audit Wi‑Fi, il cracker offline, l'invio a OnlineHashCrack, il Wi‑Fi del telefono con root e gli aggiornamenti in‑app.

| Scheda rete | Schermata cattura | Risultato | Schermata scansione |
|---|---|---|---|
| ![Scheda rete](docs/screenshots/screen1.jpg) | ![Schermata cattura](docs/screenshots/screen2.jpg) | ![Risultato](docs/screenshots/screen3.jpg) | ![Schermata scansione](docs/screenshots/screen4.jpg) |

| Schermata Tools | WPA Cracker |
|---|---|
| ![Schermata Tools](docs/screenshots/screen5.jpg) | ![WPA Cracker](docs/screenshots/IMG_20261204_225415.jpg) |

- **Scheda rete** — schede azione per catturare l'handshake e l'attacco PixieDust, con sicurezza, canale e WPS della rete.
- **Schermata cattura** — vista di cattura in cinque step con la finestra "Handshake saved" e il percorso del file.
- **Risultato** — riepilogo di PIN e PSK recuperati con pulsanti di copia e "New scan".
- **Schermata scansione** — elenco reti con segnale, badge WPS, numero di client e pulsanti Adapter/Scan.
- **Schermata Tools** — WPA Cracker, Convertitore catture, Gestore hash, Test crack, Controllo Rogue AP, Impostazioni, link GitHub.
- **WPA Cracker** — cracking offline con dizionario: selezione hash e wordlist, percentuale live, velocità e tempo rimanente.

## Interfaccia e aggiornamenti

- **Scan** — access point intorno, segnale più forte in cima, con produttore e modello; pulsante cuore e Telegram nell'header.
- **Rete** — scheda con BSSID, canale, cifratura, versione WPS, numero di client e poi **Wi‑Fi audit**, **Capture WPA handshake**, **PMKID**.
- **Capture** — cinque fasi spiegate in modo semplice e un solo pulsante Start/Stop.
- **Riuscito/fallito** — percorso con Open/Copy, oppure X rossa con il motivo e **Copy log**.
- **Tools** — WPA Cracker, Capture converter, Hash manager, Test crack, Rogue AP check, Settings, link del progetto.
- **Settings** — dove si salvano gli handshake, durata della scansione, email OnlineHashCrack, aggiornamenti, lingua, driver dell'adattatore, modalità Wi‑Fi del telefono (root), scheda Support, "mostra tutte le reti".
- **Cronologia** — schede **Handshake** / **PixieDust**; Clear cancella solo la scheda che stai guardando.
- **Support** — pulsante cuore, scheda in Settings, link una volta dopo il primo successo.

**Aggiornamenti:**
1. All'avvio, se c'è connessione, l'app legge `docs/update.json` da GitHub (offline resta zitta).
2. Versione nuova → notifica discreta + finestra: **What's new / Later / Download**.
3. **Download** scarica l'APK dentro l'app (servizio in primo piano + barra di progresso + notifica — niente `DownloadManager`) e poi controlla SHA-256 + certificato di firma; se qualcosa non torna, cancella il file e blocca l'installazione.
4. La notifica "pronto da installare" apre l'installer integrato, che ricontrolla e passa all'installer di sistema quando tocchi Install.
5. **Later** nasconde quella versione fino alla successiva; **What's new** funziona offline dopo l'aggiornamento grazie al changelog integrato e da **About → Release notes**.

## Limiti onesti

- Un modello nella lista è un **indizio**, non una promessa — chipset e firmware cambiano, e l'app non promette una falla prima di averci provato.
- **Niente attacchi PIN online** — lista dei PIN e tentativi online sono stati tolti nella 1.1.x. Su USB, PBC WPS è l'unica strada. Su un telefono rootato, la modalità Wi‑Fi del telefono aggiunge PixieDust: due scambi WPS e poi il PIN si recupera offline con pixiewps.
- **Niente aggiramento del lockout** — un tentativo PBC e poi si ferma e riferisce.
- **PMKID** vuole una rete WPA2-PSK a 2,4 GHz che mostri davvero il PMKID.
- **La maschera è limitata** a 10.000.000 candidati; un telefono è più lento di una GPU.
- **Solo 2,4 GHz** sulla maggior parte degli adattatori economici — 5/6 GHz vuole gli adattatori qui sopra; i canali non supportati vengono rifiutati, non finti.
- **USB OTG senza root** — la strada USB passa dall'adattatore e dai driver inclusi. Root e `wpa_supplicant` del telefono si usano solo se attivi la modalità Wi‑Fi del telefono su un dispositivo rootato; non tutte le radio interne supportano la modalità monitor, e PixieDust vuole un supplicant compilato con il supporto WPS.
- **Qui non si dichiara nessun test su un dispositivo vero** — compilalo e provalo sul tuo telefono, sul tuo adattatore e sulla tua rete.

## FAQ

<details>
<summary><strong>È legale?</strong></summary>
Controllare la propria rete, o una rete per cui hai un permesso scritto, è l'uso previsto. Attaccare una rete che non è tua è illegale nella maggior parte dei paesi.
</details>

<details>
<summary><strong>Perché l'APK è così grosso?</strong></summary>
Dentro c'è Python 3.11 (Chaquopy), libusb, il motore, i firmware, il pixiewps nativo e gli strumenti root (`tcpdump`), che vengono estratti all'installazione.
</details>

<details>
<summary><strong>Serve Internet?</strong></summary>
No — scansione, cattura, PMKID, controllo e cracker funzionano offline. Solo controllo/download aggiornamenti, wordlist e caricamento OnlineHashCrack opzionale toccano la rete.
</details>

<details>
<summary><strong>Le mie password vengono inviate?</strong></summary>
No. Handshake, PIN e password restano nello spazio privato dell'app sul telefono. Niente parte da solo; l'unico caricamento è quello OnlineHashCrack opzionale che confermi tu (manda il file di cattura scelto, non i tuoi PIN o password, a onlinehashcrack.com).
</details>

<details>
<summary><strong>Posso craccare una cattura di un altro strumento?</strong></summary>
Sì. Apri il `.hc22000` dritto nel cracker, oppure importa `.pcap` / `.pcapng` / `.cap` e lascia che il convertitore lo prepari.
</details>

## Sostieni il progetto

PixieCoreX è gratis e indipendente. Se ti è utile, qualsiasi cifra dà una mano — copia un indirizzo dal tuo wallet:

| Moneta | Indirizzo |
|---|---|
| <img src="https://cdn.simpleicons.org/bitcoin/F7931A" width="18" height="18" alt="Bitcoin" /> **Bitcoin (BTC)** | `bc1qkcxl9wssq0ulfkapshupu6s4p9m9spyypgyudw` |
| <img src="https://cdn.simpleicons.org/ethereum/627EEA" width="18" height="18" alt="Ethereum" /> **Ethereum (ETH)** | `0x785D5A5a29FC25D7460095f8c09CEC4C6c10c8e0` |
| <img src="https://cdn.simpleicons.org/litecoin/345D9D" width="18" height="18" alt="Litecoin" /> **Litecoin (LTC)** | `ltc1qpsn499zgzu9sqap67w8l4vumjlda3mk7gnrnfc` |
| <img src="https://cdn.simpleicons.org/solana/9945FF" width="18" height="18" alt="Solana" /> **Solana (SOL)** | `8xnMikxK2SADx4ZAo46WRZ6cMZ2gdLjhegNi1PBuf1oe` |
| <img src="docs/icons/tron.png" width="18" height="18" alt="Tron" /> **Tron (TRX)** | `TXUYnmCwXAXV7HRntyKzkkrZSDRaBVTFzK` |
| <img src="https://cdn.simpleicons.org/tether/26A17B" width="18" height="18" alt="Tether" /> **USDT (TRC20)** | `TDaku4eHSeTWAGYEJWUKj3ujXuYFg5u6Ve` |

Gli indirizzi sono solo per informazione — PixieCoreX non chiede mai un pagamento per sbloccare una funzione. Contatto: [t.me/PixieDustapp](https://t.me/PixieDustapp)

## Codice e licenza

Codice sorgente completo, istruzioni di compilazione, note di rilascio e APK firmato: **https://github.com/mohadexter/PixieCoreX**

GPL-2.0 — Java/XML per l'interfaccia, Python per il motore, libusb per la radio. USB OTG senza root; root opzionale solo per la modalità Wi‑Fi del telefono. Vedi [LICENSE](LICENSE) e [NOTICE](NOTICE).
