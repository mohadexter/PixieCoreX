<p align="center">
  <a href="README.md">English</a> •
  <a href="README.ar.md">العربية</a> •
  <a href="README.de.md">Deutsch</a> •
  <a href="README.es.md">Español</a> •
  <a href="README.fr.md">Français</a> •
  <b>Bahasa Indonesia</b> •
  <a href="README.it.md">Italiano</a> •
  <a href="README.ja.md">日本語</a> •
  <a href="README.pt.md">Português</a> •
  <a href="README.ru.md">Русский</a> •
  <a href="README.tr.md">Türkçe</a> •
  <a href="README.zh-CN.md">简体中文</a>
</p>

# PixieCoreX — Audit Keamanan Wi‑Fi & Penangkapan Handshake dari Android

<p align="center">
  <a href="https://github.com/mohadexter/PixieCoreX/releases/tag/v1.1.2">
    <img src="https://img.shields.io/badge/Release-1.1.2-blue" alt="Release 1.1.2">
  </a>
  <img src="https://img.shields.io/badge/Platform-Android-green?logo=android" alt="Android">
  <img src="https://img.shields.io/badge/License-GPL--2.0-blue" alt="GPL-2.0">
</p>

<p align="center">
  <a href="ARTICLE.md">📄 Artikel teknis (EN)</a> •
  <a href="README-BUILD.md">🔧 Panduan build (AR)</a> •
  <a href="https://t.me/PixieDustapp">💬 Telegram</a>
</p>

**Pindai, tangkap, pecahkan, dan audit Wi‑Fi dari ponsel Android lewat USB OTG — tanpa root, dengan mode Wi‑Fi ponsel opsional di perangkat ber-root.**

## Unduh APK 📥

**[PixieCoreX 1.1.2 — releases/tag/v1.1.2](https://github.com/mohadexter/PixieCoreX/releases/tag/v1.1.2)**

- Berkas: `PixieCoreX-1.1.2.apk` — 33.445.608 byte
- SHA-256: `1ad7aaee3123236189963f419b27bb75d0d9322693981eb3ac8db1343dca69fb`
- Paket: `ma.pixiedust.app` — terpasang di atas 1.1.1 dan mempertahankan pengaturan serta riwayat

## Yang baru di 1.1.2

**Baru**
- **Unggah ke OnlineHashCrack** — kirim handshake atau PMKID yang ditangkap langsung dari aplikasi: tambahkan sekali email akun gratis Anda di Settings, konfirmasi, dan hasilnya muncul di dasbor OnlineHashCrack. Tanpa kata sandi atau kunci API.
- **Wi‑Fi ponsel dengan root** *(opsional)* — ponsel ber-root dapat memakai Wi‑Fi bawaannya sendiri: pilih sekali saat mulai antara Wi‑Fi ponsel (root) atau hanya USB OTG, dengan Wi‑Fi dinyalakan otomatis bila perlu. Dapat diubah di Settings. Ponsel tanpa root tidak terpengaruh.
- **Pembaruan dalam aplikasi** — unduhan berjalan di PixieCoreX dengan bilah progres dan notifikasi, lalu verifikasi (SHA-256 + sertifikat tanda tangan) dan pemasangan lewat installer internal — tidak ada antrean di aplikasi Unduhan sistem.
- **Dukung proyek** — tombol hati di samping Telegram pada layar pindai, kartu Support di Settings, tautan dukungan sekali saja setelah hasil sukses pertama, dan USDT (TRC20) ditambahkan ke alamat donasi. Tidak ada fitur yang dikunci di balik pembayaran.

**Peningkatan**
- **Copy log** — setelah kegagalan, menyalin blok diagnostik singkat (perangkat, adaptor, tahap, ekor log; PIN/PSK disamarkan).
- **Tombol WPA Cracker** — kini berwarna amber dan berada tepat di bawah **Upload to OnlineHashCrack** pada handshake atau PMKID yang ditangkap.
- **PixieDust lebih cepat** — mesin pixiewps native bawaan (`libpixie_crack.so`), dengan cadangan forward-Ralink.
- **Tangkapan PMKID** — panen juga menyimpan `.pcap` di samping `.hc22000`.

**Perbaikan**
- **Inisialisasi adaptor USB di Android** — percobaan ulang MT7601U dan penanganan RTL8812AU.
- **Pemindaian kanal** — lompatan kanal yang macet tidak lagi membatalkan pemindaian.
- **Sesi WPS** — penanganan dan penutupan sesi yang lebih bersih.
- **Penanganan USB & diagnostik** — laporan kegagalan dan pemulihan yang lebih jelas.

## Deskripsi singkat

**PixieCoreX** adalah bengkel Android untuk audit Wi‑Fi. Aplikasi ini bekerja lewat adaptor **USB OTG** tanpa root, dan pada ponsel ber-root dapat memakai secara opsional **Wi‑Fi bawaannya sendiri**:

1. **Pindai** titik akses di sekitar dan pilih target.
2. **Tangkap** handshake WPA 4 arah, atau **panen PMKID** tanpa menunggu klien.
3. **Konversi** tangkapan ke format `hashcat` (`.hc22000`).
4. **Pecahkan** berkas secara offline di ponsel: wordlist, daftar bawaan, variasi SSID, atau mask.
5. **Unggah** handshake atau PMKID ke **OnlineHashCrack** (opsional, tanpa kata sandi atau kunci API).
6. **Audit** jaringan dengan tiga pemeriksaan: **PBC WPS**, **ungkap SSID tersembunyi**, dan **Evil twin**.

Antarmuka **Java + XML**; mesin radio **Python 3.11** (Chaquopy) di atas **libusb**. Mode USB OTG tidak butuh root dan tidak menyentuh `wpa_supplicant`; mode Wi‑Fi ponsel opsional memerlukan root dan menggerakkan supplicant ponsel. Tanpa perangkat kedua.

## Fitur

| Kemampuan | Detail |
|---|---|
| 🤝 **Tangkap handshake WPA 4-way** | Divalidasi validator bawaan sebelum menyimpan pcap |
| 🆔 **Panen PMKID** | Satu asosiasi palsu dan pembacaan PMKID dari EAPOL pertama — tanpa menunggu klien. WPA2-PSK di 2,4 GHz. Juga menyimpan `.pcap` (beacon + M1) di samping `.hc22000` |
| ☁️ **Unggah ke OnlineHashCrack** *(opsional)* | Tambahkan email akun gratis di Settings, konfirmasi, tangkapan dikirim ke onlinehashcrack.com; hasil di dasbor Anda. Tanpa kata sandi atau kunci API |
| 📱 **Wi‑Fi ponsel dengan root** *(opsional)* | Pilihan sekali saat mulai (Wi‑Fi ponsel atau hanya USB OTG, dapat diubah di Settings): pindai terkelola, PBC WPS, dan PixieDust lewat Wi‑Fi ponsel. Ponsel tanpa root tidak terpengaruh |
| ⚡ **Mesin PixieDust** | Pemulihan PIN WPS dengan **pixiewps** native bawaan (`libpixie_crack.so`), cadangan forward-Ralink, tanpa tebakan PIN online |
| 🔑 **Pemecah WPA offline** | `.hc22000` terhadap wordlist di perangkat: daftar GitHub, daftar bawaan, variasi SSID, atau mask (hingga 10.000.000 kandidat) |
| ⚡ **Tombol WPA Cracker** | Setelah tangkapan sukses, tombol amber di bawah **Upload to OnlineHashCrack** membuka pemecah dengan berkas termuat |
| 🔁 **Konverter tangkapan** | `.pcap`, `.pcapng`, atau `.cap` ke `hashcat -m 22000` offline; format dideteksi dari byte |
| 🧰 **Manajer hash** | Gabungkan `.hc22000`, hapus duplikat, periksa jaringan, ekspor himpunan atau CSV |
| 🚀 **Uji kecepatan** | Mengukur percobaan PBKDF2/detik di ponsel ini tanpa menyentuh radio |
| 📶 **Audit PBC WPS** | Satu sesi push-button setelah menekan tombol WPS di router; PSK muncul di kartu dengan Copy |
| 🕵️ **Ungkap SSID tersembunyi** | Kampanye probe terbatas yang memulihkan nama jaringan tersembunyi |
| 👥 **Cek Evil twin** | Membandingkan semua AP bernama sama dari pindai terakhir dan menandai klon lemah atau produsen lain — tanpa mengirim apa pun |
| 🛰️ **Cek Rogue AP** | Perbandingan sama untuk seluruh pindai terakhir, dari Tools, laporan hanya-baca |
| 🟢 **Router dikenal** | Basis offline 800+ router dengan WPS lemah (Ralink / Realtek / Broadcom) |
| 📡 **Tabel klien langsung** | Melacak alamat MAC dan kekuatan sinyal selama pindai/tangkap |
| 📶 **Daftar urut sinyal** | Terkuat dulu, dengan produsen dan model bila diketahui, di-cache di perangkat |
| 📁 **Penyimpanan handshake** | Di `Download/Handshake` (bukan `Android/data`), dapat diubah di Settings |
| 📊 **Hasil & riwayat pribadi** | Dua tab **Handshake** / **PixieDust**, hanya lokal |
| ❌ **Kegagalan jujur + Copy log** | Setiap kegagalan menampilkan X merah dan alasan sebenarnya; **Copy log** menyalin diagnostik singkat (perangkat, adaptor, tahap, log; PIN/PSK disamarkan) |
| 🔄 **Pembaruan dalam aplikasi** | Cek changelog GitHub; unduh internal dengan bilah progres dan notifikasi; verifikasi SHA-256 + sertifikat; pasang sekali ketuk dari installer internal |
| ❤️ **Dukung proyek** | Tombol hati di header pindai, kartu Support di Settings, tautan dukungan sekali setelah sukses pertama, alamat BTC / ETH / LTC / SOL / TRX / USDT (TRC20) dengan salin sekali ketuk — tanpa fitur berbayar |
| 🌍 **12 bahasa** | English, Français, العربية (RTL), Español, Português, Русский, 中文, Türkçe, Deutsch, Italiano, 日本語, Bahasa Indonesia |
| **Font sistem** | Roboto (font Android); tema terang saja |

## Alat dan audit Wi‑Fi

**Layar Tools** (tanpa adaptor): WPA Cracker lewat wordlist, konverter tangkapan, manajer hash, uji kecepatan, cek Rogue AP, Settings, dan tautan proyek GitHub.

**Audit Wi‑Fi** saat membuka jaringan:

| Pemeriksaan | Apa yang dilakukan | Batas |
|---|---|---|
| **PBC WPS** | Satu sesi WPS push-button; router mengembalikan PSK. Tekan tombol WPS dulu | Satu percobaan lalu berhenti |
| **Ungkap SSID tersembunyi** | Kampanye probe terbatas dan pencocokan balasan untuk memulihkan nama | Jumlah terbatas; tanpa flood |
| **Evil twin** | Membandingkan semua AP bernama sama di pindai terakhir; klon lemah atau produsen berbeda ditandai | Hanya-baca |

Pada adaptor USB, **PBC WPS** adalah satu-satunya jalur WPS. Pada ponsel ber-root, mode **Wi‑Fi ponsel** menambahkan **PixieDust** (gaya OneShot): dua pertukaran WPS lewat supplicant ponsel lalu pemulihan PIN offline dengan mesin pixiewps — tanpa tebakan PIN online dan tanpa flood deauth. Baris dari Wi‑Fi ponsel menawarkan **PBC WPS** dan **PixieDust**; tangkapan, PMKID, dan SSID tersembunyi tetap memerlukan adaptor USB.

## Arsitektur teknis

| Lapisan | Tumpukan |
|---|---|
| Antarmuka | Java + XML, 12 bahasa |
| Mesin | Python 3.11 (Chaquopy) + libusb 1.0.30 |
| Native | `libwpa.so` / `libwpa_ce.so` (PBKDF2 / WPA), `libpixie_crack.so` (pixiewps), driver per chipset |
| Root (opsional) | Wi‑Fi ponsel: `su` + `wpa_supplicant` / `wpa_cli` + `tcpdump` bawaan untuk PixieDust |
| ABI | `arm64-v8a`, `armeabi-v7a` *(tanpa x86, tanpa emulator)* |
| Tanda tangan | Release, v2 — SHA-256 sertifikat `18fab90662b96344e4548c36bcc5eebbb7c714582af2b120b746cdbfcfabb17c` |
| Pembaruan | `docs/update.json` saat mulai (senyap offline) → unduh internal dengan bilah dan notifikasi → verifikasi SHA-256 + sertifikat → installer internal |

## Dukungan Android

| Properti | Nilai |
|---|---|
| `minSdk` | 21 — Android 5.0 (Lollipop) |
| `targetSdk` / `compileSdk` | 34 — Android 14 |
| ABI | `arm64-v8a`, `armeabi-v7a` |
| Bahasa | 12 |
| Tema | Terang saja |
| Root | Opsional — hanya untuk mode Wi‑Fi ponsel; USB OTG tanpa root |
| Izin Internet | Hanya untuk cek/unduh pembaruan, unduhan wordlist, dan unggahan OnlineHashCrack opsional |

Berjalan di Android 5.0 ke atas dengan USB OTG (adaptor berdaya tinggi mungkin perlu hub bertenaga); ponsel ber-root dapat memakai Wi‑Fi bawaannya secara opsional.

## Keamanan dan privasi

- **USB OTG tanpa root** — tanpa `wpa_supplicant` dan tanpa perangkat kedua. Root hanya diminta bila Anda memilih mode Wi‑Fi ponsel.
- **PBC WPS satu percobaan** — tanpa coba ulang, tanpa tebakan PIN online, tanpa daftar PIN.
- **PixieDust di Wi‑Fi ponsel (root, opsional)** — dua pertukaran WPS lewat supplicant ponsel untuk memulihkan PIN offline dan membaca PSK. Hanya berjalan setelah memilih mode Wi‑Fi ponsel dan menyetujui dialog persetujuan. Tanpa WEP.
- **Ungkap SSID tersembunyi** — kampanye probe terbatas, lalu berhenti dan melapor.
- **Evil twin** dan **Rogue AP** — hanya-baca dari pindai terakhir; tidak mengirim apa pun.
- **Deauth opsional saat menangkap** — terbatas dan terarah, bukan flood. Hanya untuk jaringan yang diizinkan.
- **Panen PMKID** — satu asosiasi palsu dan membaca balasan; tanpa deauth ke klien.
- **Data di perangkat**: handshake, PIN, dan kata sandi berada di penyimpanan privat aplikasi; menghapus riwayat menghapusnya. **Tidak ada yang diunggah otomatis.** Satu-satunya jalan keluar adalah unggahan OnlineHashCrack opsional yang Anda konfirmasi (mengirim berkas tangkapan pilihan ke onlinehashcrack.com untuk email yang dimasukkan); **Copy log** hanya menyalin diagnostik tersamar (PIN/PSK disembunyikan).
- **Panggilan jaringan**: cek/unduh pembaruan, katalog dan unduhan wordlist, serta unggahan OnlineHashCrack opsional.

## Cara kerjanya

### 1. Penangkapan handshake WPA 4-way
Aplikasi menyetel ke jaringan target dan mendengarkan handshake klien (M1–M4). Jika tidak ada klien yang tersambung ulang sendiri, burst deauth **terbatas dan terarah** dikirim ke klien yang sudah terlihat di BSSID itu (maks. 3 klien × 3 putaran, 4 burst maks.). pcap disimpan **hanya** bila validator menemukan pasangan yang dapat dipecahkan.

### 2. Panen PMKID
Satu asosiasi palsu dan pembacaan PMKID dari EAPOL pertama. Jika AP tidak mengeksposnya, dilaporkan dengan jujur. WPA2-PSK di 2,4 GHz. `.hc22000` dan `.pcap` (beacon + M1) disimpan bersama.

### 3. Audit PBC WPS
Tekan tombol WPS di router, aplikasi membuka adaptor dan memulai **satu sesi**. Sukses = kartu PSK dengan Copy; gagal = X merah dengan alasan, tanpa loop coba ulang.

### 4. Ungkap SSID tersembunyi
Kampanye probe terbatas ke BSSID tersembunyi dan pencocokan balasan; hasilnya nama atau jumlah probe dan alasannya.

### 5. Cek Evil twin
Mengelompokkan semua AP bernama sama di pindai terakhir; klon lebih lemah atau OUI berbeda ditandai. Hanya-baca.

### 6. Unggah ke OnlineHashCrack (opsional)
1. Di **Settings → OnlineHashCrack**, masukkan email akun gratis Anda (tidak ada kata sandi atau kunci API yang disimpan).
2. Setelah menangkap handshake atau PMKID, ketuk **Upload to OnlineHashCrack** dan konfirmasi.
3. Berkas (`.pcap`, `.cap`, atau `.pcapng`, hingga 100 MB) dikirim ke onlinehashcrack.com; kartu hasil menunjukkan hash yang diterima, sudah dikirim, atau ditolak.
4. Tugas dan statusnya muncul di dasbor OnlineHashCrack Anda dan notifikasi dikirim ke email akun.

### 7. Wi‑Fi ponsel dengan root (opsional)
Pada ponsel ber-root, peluncuran pertama menawarkan **Use the phone's own Wi-Fi (root)** atau **USB OTG only** (dengan "Don't ask again"); dapat diubah di **Settings → Phone Wi-Fi (root)**.

- **Pindai** — `wpa_supplicant` Android melakukan pindai terkelola (hasil membawa flag WPS), tanpa adaptor OTG.
- **PBC WPS** — satu pertukaran push-button lewat supplicant ponsel.
- **PixieDust** — gaya OneShot: supplicant privat (`-dd -K`) dan `tcpdump` bawaan menangkap M1–M3, mesin pixiewps memulihkan PIN offline, lalu pertukaran kedua dengan PIN asli membaca Network Key. Supplicant sistem dihentikan lalu dijalankan lagi.
- Tangkapan, PMKID, dan SSID tersembunyi tetap perlu adaptor USB; ponsel tanpa root tidak pernah melihat permintaan root.

## Perangkat keras yang didukung

Kolom **Band** menunjukkan apakah adaptor mencapai 5/6 GHz atau terbatas pada 2,4 GHz.

| Grup | Chipset | Adaptor / varian | Band |
|---|---|---|---|
| Ralink | RT5370 | — | Hanya 2,4 GHz |
| Ralink | RT5372 | — | 2,4 / 5 GHz |
| Ralink | RT5572 | MIMO | 2,4 / 5 GHz |
| Ralink | RT3070 | high power | Hanya 2,4 GHz |
| Ralink | RT2570 | legacy | Hanya 2,4 GHz |
| MediaTek | MT7601U | (Ralink id) | Hanya 2,4 GHz |
| MediaTek | MT7610U | AC600 | 2,4 / 5 GHz |
| MediaTek | MT7612U | AC1200 | 2,4 / 5 GHz |
| MediaTek | MT7921AU | Wi-Fi 6 | 2,4 / 5 GHz |
| MediaTek | MT7925U | Wi-Fi 7 | 2,4 / 5 / 6 GHz |
| Atheros | AR9271 | AWUS036NHA | Hanya 2,4 GHz |
| Realtek | RTL8187 / RTL8188EUS / RTL8192FU | — | Hanya 2,4 GHz |
| Realtek | RTL8188FTV | — | Hanya 2,4 GHz |
| Realtek | RTL8192EU | DWA-131 rev. E | Hanya 2,4 GHz |
| Realtek | RTL8192CU / RTL8188CU / RTL8188RU *(eksperimental)* | AWUS036NHR, EW-7811Un, WNA1000M | Hanya 2,4 GHz |
| Realtek | RTL8812AU | AWUS036ACH | 2,4 / 5 GHz |
| Realtek | RTL8814AU | AC1900 | 2,4 / 5 GHz |
| Realtek | RTL8821AU | AC600 | 2,4 / 5 GHz |
| Realtek | RTL8822BU | AC1200 | 2,4 / 5 GHz |
| Realtek | RTL8922AU | Wi-Fi 7 | 2,4 / 5 / 6 GHz |
| Realtek | RTL8811CU / RTL8822CU | — | 2,4 / 5 GHz |
| TP-Link | RTL8192EU | TL-WN821N v5/v6, TL-WN822N v4, TL-WN823N v2/v3 | Hanya 2,4 GHz |
| TP-Link | RTL8188EUS | TL-WN722N v2/v3 | Hanya 2,4 GHz |
| TP-Link | Archer T2U Plus | — | 2,4 / 5 GHz |

Hanya ARM — `arm64-v8a` dan `armeabi-v7a`.

## Antarmuka dan pembaruan

- **Scan** — titik akses terdekat, sinyal terkuat dulu, dengan produsen dan model; tombol hati dan Telegram di header.
- **Jaringan** — kartu dengan BSSID, kanal, enkripsi, versi WPS, jumlah klien, lalu **Wi‑Fi audit**, **Capture WPA handshake**, **PMKID**.
- **Capture** — lima tahap dengan penjelasan sederhana dan satu tombol Start/Stop.
- **Sukses/gagal** — jalur dengan Open/Copy, atau X merah dan alasan dengan **Copy log**.
- **Tools** — WPA Cracker, Capture converter, Hash manager, Test crack, Rogue AP check, Settings, tautan proyek.
- **Settings** — penyimpanan handshake, durasi pindai, email OnlineHashCrack, pembaruan, bahasa, driver adaptor, mode Wi‑Fi ponsel (root), kartu Support, "tampilkan semua jaringan".
- **Riwayat** — tab **Handshake** / **PixieDust**; Clear hanya menghapus tab yang terlihat.
- **Support** — tombol hati, kartu di Settings, tautan sekali setelah sukses pertama.

**Pembaruan:**
1. Saat mulai dengan koneksi, aplikasi membaca `docs/update.json` dari GitHub (senyap offline).
2. Versi lebih baru → notifikasi prioritas rendah + dialog: **What's new / Later / Download**.
3. **Download** mengunduh APK di dalam aplikasi (layanan foreground + bilah progres + notifikasi — tanpa `DownloadManager`), lalu memverifikasi SHA-256 + sertifikat tanda tangan; ketidakcocokan menghapus berkas dan memblokir pemasangan.
4. Notifikasi "siap dipasang" membuka installer internal, yang memverifikasi ulang dan menyerahkan ke installer sistem saat Anda mengetuk Install.
5. **Later** menyembunyikan rilis itu hingga versi berikutnya; **What's new** bekerja offline setelah pembaruan dari changelog bawaan, dan di **About → Release notes**.

## Batasan jujur

- Model dalam daftar adalah **petunjuk**, bukan janji — chipset dan firmware bervariasi, aplikasi tidak pernah mengklaim celah sebelum mencoba.
- **Tanpa serangan PIN online** — daftar PIN dan tebakan PIN online dihapus di 1.1.x. Di USB, PBC WPS satu-satunya jalur. Di ponsel ber-root, mode Wi‑Fi ponsel menambahkan PixieDust: dua pertukaran WPS lalu pemulihan PIN offline dengan pixiewps.
- **Tanpa melewati lockout** — satu percobaan PBC lalu berhenti dan melapor.
- **PMKID** memerlukan jaringan WPA2-PSK di 2,4 GHz yang benar-benar mengekspos PMKID.
- **Mask dibatasi** 10.000.000 kandidat; ponsel lebih lambat dari GPU.
- **Hanya 2,4 GHz** pada sebagian besar adaptor murah — 5/6 GHz memerlukan adaptor di atas; kanal tak didukung ditolak, bukan dipalsukan.
- **USB OTG tanpa root** — jalur USB lewat adaptor dan driver bawaan. Root dan `wpa_supplicant` ponsel hanya dipakai bila Anda mengaktifkan mode Wi‑Fi ponsel di perangkat ber-root; tidak semua radio internal mendukung monitor mode, dan PixieDust memerlukan supplicant yang dibangun dengan dukungan WPS.
- **Tidak ada klaim uji di perangkat nyata di sini** — build dan uji di ponsel, adaptor, dan jaringan Anda sendiri.

## FAQ

<details>
<summary><strong>Apakah ini legal?</strong></summary>
Mengaudit jaringan Anda sendiri, atau jaringan yang Anda punya izin tertulis, adalah penggunaan yang dimaksud. Menyerang jaringan yang bukan milik Anda ilegal di sebagian besar negara.
</details>

<details>
<summary><strong>Kenapa APK-nya besar?</strong></summary>
Berisi Python 3.11 (Chaquopy), libusb, mesin, firmware, pixiewps native, dan alat root (`tcpdump`), diekstrak saat pemasangan.
</details>

<details>
<summary><strong>Apakah butuh Internet?</strong></summary>
Tidak — pindai, tangkap, PMKID, audit, dan pemecah bekerja offline. Hanya cek/unduh pembaruan, wordlist, dan unggahan OnlineHashCrack opsional yang menyentuh jaringan.
</details>

<details>
<summary><strong>Apakah kata sandi saya dikirim?</strong></summary>
Tidak. Handshake, PIN, dan kata sandi tetap di penyimpanan privat perangkat. Tidak ada yang diunggah otomatis; satu-satunya unggahan adalah OnlineHashCrack opsional yang Anda konfirmasi (mengirim berkas tangkapan pilihan, bukan PIN atau kata sandi Anda, ke onlinehashcrack.com).
</details>

<details>
<summary><strong>Bisakah saya memecahkan tangkapan dari alat lain?</strong></summary>
Bisa. Buka `.hc22000` langsung di pemecah, atau impor `.pcap` / `.pcapng` / `.cap` dan biarkan konverter menyiapkannya.
</details>

## Dukung proyek

PixieCoreX gratis dan mandiri. Jika bermanfaat, jumlah berapa pun membantu — salin alamat dari dompet Anda:

| Koin | Alamat |
|---|---|
| <img src="https://cdn.simpleicons.org/bitcoin/F7931A" width="18" height="18" alt="Bitcoin" /> **Bitcoin (BTC)** | `bc1qkcxl9wssq0ulfkapshupu6s4p9m9spyypgyudw` |
| <img src="https://cdn.simpleicons.org/ethereum/627EEA" width="18" height="18" alt="Ethereum" /> **Ethereum (ETH)** | `0x785D5A5a29FC25D7460095f8c09CEC4C6c10c8e0` |
| <img src="https://cdn.simpleicons.org/litecoin/345D9D" width="18" height="18" alt="Litecoin" /> **Litecoin (LTC)** | `ltc1qpsn499zgzu9sqap67w8l4vumjlda3mk7gnrnfc` |
| <img src="https://cdn.simpleicons.org/solana/9945FF" width="18" height="18" alt="Solana" /> **Solana (SOL)** | `8xnMikxK2SADx4ZAo46WRZ6cMZ2gdLjhegNi1PBuf1oe` |
| <img src="docs/icons/tron.png" width="18" height="18" alt="Tron" /> **Tron (TRX)** | `TXUYnmCwXAXV7HRntyKzkkrZSDRaBVTFzK` |
| <img src="https://cdn.simpleicons.org/tether/26A17B" width="18" height="18" alt="Tether" /> **USDT (TRC20)** | `TDaku4eHSeTWAGYEJWUKj3ujXuYFg5u6Ve` |

Alamat hanya untuk informasi — PixieCoreX tidak pernah meminta pembayaran untuk membuka fitur apa pun. Kontak: [t.me/PixieDustapp](https://t.me/PixieDustapp)

## Kode dan lisensi

Kode sumber lengkap, petunjuk build, catatan rilis, dan APK bertanda tangan: **https://github.com/mohadexter/PixieCoreX**

GPL-2.0 — Java/XML untuk antarmuka, Python untuk mesin, libusb untuk radio. USB OTG tanpa root; root opsional hanya untuk mode Wi‑Fi ponsel. Lihat [LICENSE](LICENSE) dan [NOTICE](NOTICE).
