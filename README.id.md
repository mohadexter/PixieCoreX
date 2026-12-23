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

# PixieCoreX — Cek Keamanan Wi‑Fi & Tangkap Handshake Langsung dari Android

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

## Unduh APK 📥

**[PixieCoreX 1.1.2 — releases/tag/v1.1.2](https://github.com/mohadexter/PixieCoreX/releases/tag/v1.1.2)**

- Berkas: `PixieCoreX-1.1.2.apk` — 33.445.608 byte
- SHA-256: `1ad7aaee3123236189963f419b27bb75d0d9322693981eb3ac8db1343dca69fb`
- Paket: `ma.pixiedust.app` — bisa dipasang di atas 1.1.1 dan pengaturan serta riwayat tetap aman

## Yang baru di 1.1.2

**Baru**
- **Unggah ke OnlineHashCrack** — kirim handshake atau PMKID yang sudah ditangkap langsung dari aplikasi: isi sekali email akun gratis kamu di Settings, konfirmasi, dan hasilnya muncul di dasbor OnlineHashCrack. Tanpa kata sandi atau kunci API.
- **Wi‑Fi HP dengan root** *(opsional)* — HP yang sudah root bisa pakai Wi‑Fi bawaannya sendiri: waktu pertama buka, pilih Wi‑Fi HP (root) atau hanya USB OTG, dan Wi‑Fi akan menyala otomatis kalau perlu. Bisa diubah kapan saja di Settings. HP tanpa root nggak kena imbasnya.
- **Update di dalam aplikasi** — unduhan jalan di PixieCoreX lengkap dengan bilah progres dan notifikasi, lalu dicek (SHA-256 + sertifikat tanda tangan) dan dipasang lewat installer bawaan — nggak ada yang nyangkut di aplikasi Unduhan sistem.
- **Dukung proyek** — tombol hati di sebelah Telegram di layar pindai, kartu Support di Settings, tautan dukungan sekali saja setelah hasil sukses pertama, dan USDT (TRC20) ditambahkan ke alamat donasi. Nggak ada fitur yang dikunci pakai bayaran.

**Peningkatan**
- **Copy log** — kalau gagal, tombol ini menyalin blok diagnosa singkat (perangkat, adaptor, tahap, ekor log; PIN/PSK disamarkan) buat ditempel di chat bantuan.
- **Tombol WPA Cracker** — sekarang berwarna amber dan letaknya pas di bawah **Upload to OnlineHashCrack** begitu handshake atau PMKID berhasil ditangkap.
- **PixieDust lebih ngebut** — mesin pixiewps native bawaan (`libpixie_crack.so`), dengan cadangan forward-Ralink.
- **Tangkapan PMKID** — saat panen, sekarang ikut tersimpan `.pcap` di samping `.hc22000`.

**Perbaikan**
- **Adaptor USB nyala di Android** — MT7601U sekarang dicoba ulang dan RTL8812AU ditangani lebih rapi.
- **Pindai kanal** — lompatan kanal yang macet nggak lagi bikin pindaian berhenti.
- **Sesi WPS** — penanganan dan penutupan sesi lebih bersih.
- **USB & diagnosa** — laporan error dan pemulihan lebih jelas.

## Deskripsi singkat

**PixieCoreX** itu alat Android buat ngecek keamanan Wi‑Fi. Jalan pakai adaptor **USB OTG** tanpa root, dan di HP yang sudah root bisa opsional pakai **Wi‑Fi bawaannya sendiri**:

1. Pindai titik akses di sekitar dan pilih target.
2. Tangkap handshake WPA 4 arah, atau **panen PMKID** tanpa nunggu klien.
3. Konversi tangkapan ke format `hashcat` (`.hc22000`).
4. Pecahkan berkasnya offline di HP: wordlist, daftar bawaan, variasi SSID, atau mask.
5. Unggah handshake atau PMKID ke **OnlineHashCrack** (opsional, tanpa kata sandi atau kunci API).
6. Periksa jaringannya dengan tiga cek: **PBC WPS**, **ungkap SSID tersembunyi**, dan **Evil twin**.

Antarmukanya **Java + XML**; mesin radionya **Python 3.11** (Chaquopy) di atas **libusb**. Mode USB OTG nggak butuh root dan nggak nyentuh `wpa_supplicant`; mode Wi‑Fi HP opsional butuh root dan menggerakkan supplicant HP. Nggak perlu perangkat kedua.

## Fitur

| Kemampuan | Detail |
|---|---|
| 🤝 **Tangkap handshake WPA 4-way** | Dicek dulu sama validator bawaan sebelum pcap disimpan |
| 🆔 **Panen PMKID** | Sekali asosiasi palsu dan baca PMKID dari EAPOL pertama — nggak perlu nunggu klien. WPA2-PSK di 2,4 GHz. Ikut menyimpan `.pcap` (beacon + M1) di samping `.hc22000` |
| ☁️ **Unggah ke OnlineHashCrack** *(opsional)* | Isi email akun gratis di Settings, konfirmasi, dan tangkapan dikirim ke onlinehashcrack.com; hasilnya muncul di dasbor kamu. Tanpa kata sandi atau kunci API |
| 📱 **Wi‑Fi HP dengan root** *(opsional)* | Pilih sekali waktu mulai (Wi‑Fi HP atau hanya USB OTG, bisa diubah di Settings): pindai terkelola, PBC WPS, dan PixieDust lewat Wi‑Fi HP. HP tanpa root nggak terpengaruh |
| ⚡ **Mesin PixieDust** | Pulihkan PIN WPS pakai **pixiewps** native bawaan (`libpixie_crack.so`), cadangan forward-Ralink, tanpa tebak PIN online |
| 🔑 **Pemecah WPA offline** | Jalankan `.hc22000` melawan wordlist di HP: daftar GitHub, daftar bawaan, variasi SSID, atau mask (sampai 10.000.000 kandidat) |
| ⚡ **Tombol WPA Cracker** | Kalau tangkapan berhasil, tombol amber ada tepat di bawah **Upload to OnlineHashCrack** dan langsung membuka pemecah dengan berkas yang sudah dimuat |
| 🔁 **Konverter tangkapan** | Ubah `.pcap`, `.pcapng`, atau `.cap` jadi `hashcat -m 22000` offline; formatnya dikenali dari byte |
| 🧰 **Manajer hash** | Gabung `.hc22000`, buang duplikat, lihat jaringan, ekspor set atau CSV |
| 🚀 **Tes kecepatan** | Ukur berapa percobaan PBKDF2 per detik di HP ini tanpa nyentuh radio |
| 📶 **Cek PBC WPS** | Satu sesi push-button setelah kamu tekan tombol WPS di router; PSK muncul di kartu dengan Copy |
| 🕵️ **Ungkap SSID tersembunyi** | Rangkaian probe terbatas yang ngembaliin nama jaringan tersembunyi |
| 👥 **Cek Evil twin** | Bandingkan semua AP bernama sama dari pindaian terakhir dan tandai klon yang lebih lemah atau produsen lain — tanpa mengirim apa pun |
| 🛰️ **Cek Rogue AP** | Perbandingan yang sama untuk seluruh pindaian terakhir, dari Tools, laporan hanya-baca |
| 🟢 **Router dikenal** | Basis data offline berisi 800+ router yang lemah di WPS (Ralink / Realtek / Broadcom) |
| 📡 **Tabel klien langsung** | Lacak alamat MAC dan kekuatan sinyal selama pindai/tangkap |
| 📶 **Daftar urut sinyal** | Terkuat duluan, lengkap dengan produsen dan model kalau diketahui, disimpan di HP |
| 📁 **Penyimpanan handshake** | Di `Download/Handshake` (bukan `Android/data`), bisa diubah di Settings |
| 📊 **Hasil & riwayat pribadi** | Dua tab **Handshake** / **PixieDust**, semuanya cuma di HP |
| ❌ **Gagal ya gagal, jelas + Copy log** | Tiap kegagalan nampilin X merah dan alasan sebenarnya; **Copy log** nyalin diagnosa singkat (perangkat, adaptor, tahap, log; PIN/PSK disamarkan) |
| 🔄 **Update di dalam aplikasi** | Cek changelog di GitHub; unduh di dalam aplikasi dengan bilah progres dan notifikasi; verifikasi SHA-256 + sertifikat; pasang sekali ketuk dari installer bawaan |
| ❤️ **Dukung proyek** | Tombol hati di header pindai, kartu Support di Settings, tautan dukungan sekali setelah sukses pertama, alamat BTC / ETH / LTC / SOL / TRX / USDT (TRC20) tinggal salin sekali ketuk — nggak ada fitur berbayar |
| 🌍 **12 bahasa** | English, Français, العربية (RTL), Español, Português, Русский, 中文, Türkçe, Deutsch, Italiano, 日本語, Bahasa Indonesia |
| **Font sistem** | Roboto (font Android); cuma tema terang |

## Alat dan cek Wi‑Fi

**Layar Tools** (nggak perlu adaptor): WPA Cracker pakai wordlist, konverter tangkapan, manajer hash, tes kecepatan, cek Rogue AP, Settings, dan tautan proyek di GitHub.

**Cek Wi‑Fi** waktu kamu buka sebuah jaringan:

| Pemeriksaan | Apa yang dikerjakan | Batas |
|---|---|---|
| **PBC WPS** | Satu sesi WPS push-button; router ngasih PSK. Tekan tombol WPS dulu | Sekali coba, terus berhenti |
| **Ungkap SSID tersembunyi** | Rangkaian probe terbatas dan pencocokan balasan buat nemuin nama | Jumlah terbatas; tanpa flood |
| **Evil twin** | Bandingkan semua AP bernama sama di pindaian terakhir; klon lebih lemah atau produsen beda ditandai | Hanya-baca |

Di adaptor USB, **PBC WPS** satu-satunya jalan WPS. Di HP yang sudah root, mode **Wi‑Fi HP** nambahin **PixieDust** (gaya OneShot): dua pertukaran WPS lewat supplicant HP, lalu PIN dipulihkan offline pakai mesin pixiewps — tanpa tebak PIN online dan tanpa flood deauth. Baris yang datang dari Wi‑Fi HP nawarin **PBC WPS** dan **PixieDust**; tangkap, PMKID, dan SSID tersembunyi tetap butuh adaptor USB.

## Arsitektur teknis

| Lapisan | Tumpukan |
|---|---|
| Antarmuka | Java + XML, 12 bahasa |
| Mesin | Python 3.11 (Chaquopy) + libusb 1.0.30 |
| Native | `libwpa.so` / `libwpa_ce.so` (PBKDF2 / WPA), `libpixie_crack.so` (pixiewps), driver per chipset |
| Root (opsional) | Wi‑Fi HP: `su` + `wpa_supplicant` / `wpa_cli` + `tcpdump` bawaan buat PixieDust |
| ABI | `arm64-v8a`, `armeabi-v7a` *(tanpa x86, tanpa emulator)* |
| Tanda tangan | Release, v2 — SHA-256 sertifikat `18fab90662b96344e4548c36bcc5eebbb7c714582af2b120b746cdbfcfabb17c` |
| Pembaruan | `docs/update.json` waktu mulai (kalau offline diam aja) → unduh di dalam aplikasi dengan bilah dan notifikasi → verifikasi SHA-256 + sertifikat → installer bawaan |

## Dukungan Android

| Properti | Nilai |
|---|---|
| `minSdk` | 21 — Android 5.0 (Lollipop) |
| `targetSdk` / `compileSdk` | 34 — Android 14 |
| ABI | `arm64-v8a`, `armeabi-v7a` |
| Bahasa | 12 |
| Tema | Terang saja |
| Root | Opsional — cuma buat mode Wi‑Fi HP; USB OTG tanpa root |
| Izin Internet | Cuma buat cek/unduh update, unduhan wordlist, dan unggahan OnlineHashCrack opsional |

Jalan di Android 5.0 ke atas dengan USB OTG (adaptor yang rakus daya kadang butuh hub bertenaga); HP yang sudah root bisa opsional pakai Wi‑Fi bawaannya.

## Keamanan dan privasi

- **USB OTG tanpa root** — nggak pakai `wpa_supplicant` dan nggak butuh perangkat kedua. Root cuma diminta kalau kamu pilih mode Wi‑Fi HP.
- **PBC WPS sekali coba** — nggak ada coba ulang, nggak ada tebak PIN online, nggak ada daftar PIN.
- **PixieDust di Wi‑Fi HP (root, opsional)** — dua pertukaran WPS lewat supplicant HP buat memulihkan PIN offline dan membaca PSK. Cuma jalan setelah kamu pilih mode Wi‑Fi HP dan setuju di dialog konfirmasi. Tanpa WEP.
- **Ungkap SSID tersembunyi** — rangkaian probe terbatas, lalu berhenti dan lapor.
- **Evil twin** dan **Rogue AP** — cuma baca dari pindaian terakhir; nggak ngirim apa-apa.
- **Deauth opsional waktu menangkap** — terbatas dan terarah, bukan flood. Pakai cuma di jaringan yang kamu punya izin.
- **Panen PMKID** — sekali asosiasi palsu dan baca balasannya; nggak ada deauth ke klien.
- **Data di HP**: handshake, PIN, dan kata sandi tetap di penyimpanan pribadi aplikasi; hapus riwayat berarti hapus itu semua. **Nggak ada yang diunggah otomatis.** Satu-satunya jalan keluar adalah unggahan OnlineHashCrack opsional yang kamu konfirmasi sendiri (ngirim berkas tangkapan pilihan ke onlinehashcrack.com pakai email yang kamu isi); **Copy log** cuma nyalin diagnosa yang disamarkan (PIN/PSK disembunyikan).
- **Koneksi jaringan**: cek/unduh update, katalog dan unduhan wordlist, serta unggahan OnlineHashCrack opsional.

## Cara kerjanya

### 1. Tangkap handshake WPA 4-way
Aplikasi menyetel ke jaringan target dan mendengarkan handshake klien (M1–M4). Kalau nggak ada klien yang nyambung ulang sendiri, burst deauth **terbatas dan terarah** dikirim ke klien yang sudah kelihatan di BSSID itu (maks. 3 klien × 3 putaran, 4 burst maks.). pcap cuma disimpan kalau validator nemuin pasangan yang bisa dipecahkan.

### 2. Panen PMKID
Sekali asosiasi palsu dan baca PMKID dari EAPOL pertama. Kalau AP nggak nunjukin, ya dilaporkan apa adanya. WPA2-PSK di 2,4 GHz. `.hc22000` dan `.pcap` (beacon + M1) disimpan bareng.

### 3. Cek PBC WPS
Tekan tombol WPS di router, aplikasi buka adaptor dan mulai **satu sesi**. Berhasil = kartu PSK dengan Copy; gagal = X merah plus alasannya, tanpa loop coba ulang.

### 4. Ungkap SSID tersembunyi
Rangkaian probe terbatas ke BSSID tersembunyi dan pencocokan balasan; hasilnya nama, atau jumlah probe dan alasannya.

### 5. Cek Evil twin
Kelompokin semua AP bernama sama di pindaian terakhir; klon yang lebih lemah atau OUI beda ditandai. Hanya-baca.

### 6. Unggah ke OnlineHashCrack (opsional)
1. Di **Settings → OnlineHashCrack**, isi email akun gratis kamu (kata sandi maupun kunci API nggak disimpan).
2. Setelah menangkap handshake atau PMKID, ketuk **Upload to OnlineHashCrack** dan konfirmasi.
3. Berkasnya (`.pcap`, `.cap`, atau `.pcapng`, sampai 100 MB) dikirim ke onlinehashcrack.com; kartu hasil nunjukin berapa hash yang diterima, sudah pernah dikirim, atau ditolak.
4. Tugas dan statusnya muncul di dasbor OnlineHashCrack kamu, dan notifikasinya dikirim ke email akun.

### 7. Wi‑Fi HP dengan root (opsional)
Di HP yang sudah root, waktu pertama buka bakal ditawarin **Use the phone's own Wi-Fi (root)** atau **USB OTG only** (dengan "Don't ask again"); bisa diubah di **Settings → Phone Wi-Fi (root)**.

- Pindai — `wpa_supplicant` Android ngelakuin pindaian terkelola (hasilnya bawa flag WPS), tanpa adaptor OTG.
- **PBC WPS** — satu pertukaran push-button lewat supplicant HP.
- **PixieDust** — gaya OneShot: supplicant khusus (`-dd -K`) dan `tcpdump` bawaan nangkep M1–M3, mesin pixiewps memulihkan PIN offline, lalu pertukaran kedua pakai PIN asli buat baca Network Key. Supplicant sistem dihentikan lalu dinyalakan lagi.
- Tangkap, PMKID, dan SSID tersembunyi tetap butuh adaptor USB; HP tanpa root nggak bakal lihat permintaan root.

## Perangkat keras yang didukung

Kolom **Band** nunjukin apakah adaptornya sampai 5/6 GHz atau cuma 2,4 GHz.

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

Khusus ARM — `arm64-v8a` dan `armeabi-v7a`.

## Tangkapan Layar (1.1.2)

Tangkapan layar ini diambil di telepon asli dengan **1.1.2** — menampilkan layar Tools, audit Wi‑Fi, cracker offline, unggahan OnlineHashCrack, Wi‑Fi telepon dengan root, dan pembaruan in‑app.

| Detail jaringan | Layar tangkapan | Hasil | Layar pemindaian |
|---|---|---|---|
| ![Detail jaringan](docs/screenshots/screen1.jpg) | ![Layar tangkapan](docs/screenshots/screen2.jpg) | ![Hasil](docs/screenshots/screen3.jpg) | ![Layar pemindaian](docs/screenshots/screen4.jpg) |

| Layar Tools | WPA Cracker |
|---|---|
| ![Layar Tools](docs/screenshots/screen5.jpg) | ![WPA Cracker](docs/screenshots/IMG_20261204_225415.jpg) |

- **Detail jaringan** — kartu aksi untuk menangkap handshake dan serangan PixieDust, lengkap dengan keamanan, kanal, dan WPS jaringan.
- **Layar tangkapan** — tampilan tangkapan lima tahap dengan dialog "Handshake saved" yang menunjukkan path file.
- **Hasil** — ringkasan PIN dan PSK yang dipulihkan dengan tombol salin dan "New scan".
- **Layar pemindaian** — daftar jaringan dengan sinyal, lencana WPS, jumlah klien, dan tombol Adapter/Scan.
- **Layar Tools** — WPA Cracker, Konverter tangkapan, Manajer hash, Uji crack, Cek Rogue AP, Pengaturan, tautan GitHub.
- **WPA Cracker** — cracking offline dengan wordlist: pilihan hash dan wordlist, persentase langsung, kecepatan, dan sisa waktu.

## Antarmuka dan pembaruan

- **Scan** — titik akses di sekitar, sinyal terkuat duluan, lengkap dengan produsen dan model; tombol hati dan Telegram di header.
- **Jaringan** — kartu berisi BSSID, kanal, enkripsi, versi WPS, jumlah klien, lalu **Wi‑Fi audit**, **Capture WPA handshake**, **PMKID**.
- **Capture** — lima tahap dengan penjelasan gampang dan satu tombol Start/Stop.
- **Sukses/gagal** — jalur dengan Open/Copy, atau X merah plus alasan dan **Copy log**.
- **Tools** — WPA Cracker, Capture converter, Hash manager, Test crack, Rogue AP check, Settings, tautan proyek.
- **Settings** — penyimpanan handshake, durasi pindai, email OnlineHashCrack, update, bahasa, driver adaptor, mode Wi‑Fi HP (root), kartu Support, "tampilkan semua jaringan".
- **Riwayat** — tab **Handshake** / **PixieDust**; Clear cuma menghapus tab yang lagi kamu lihat.
- **Support** — tombol hati, kartu di Settings, tautan sekali setelah sukses pertama.

**Update:**
1. Waktu mulai dan ada koneksi, aplikasi baca `docs/update.json` dari GitHub (kalau offline diam aja).
2. Ada versi baru → notifikasi pelan + dialog: **What's new / Later / Download**.
3. **Download** mengunduh APK di dalam aplikasi (layanan foreground + bilah progres + notifikasi — tanpa `DownloadManager`), lalu memverifikasi SHA-256 + sertifikat tanda tangan; kalau ada yang nggak cocok, berkasnya dihapus dan pemasangan diblokir.
4. Notifikasi "siap dipasang" membuka installer bawaan, yang memverifikasi ulang dan menyerahkan ke installer sistem waktu kamu ketuk Install.
5. **Later** nyembunyiin rilis itu sampai versi berikutnya; **What's new** tetap jalan offline setelah update dari changelog bawaan, dan lewat **About → Release notes**.

## Batasan jujur

- Model di daftar cuma **petunjuk**, bukan janji — chipset dan firmware bisa beda, dan aplikasi nggak pernah ngaku ada celah sebelum dicoba.
- **Tanpa serangan PIN online** — daftar PIN dan tebakan PIN online sudah dihapus di 1.1.x. Di USB, PBC WPS satu-satunya jalan. Di HP yang sudah root, mode Wi‑Fi HP nambahin PixieDust: dua pertukaran WPS lalu PIN dipulihkan offline pakai pixiewps.
- **Tanpa ngakalin lockout** — sekali coba PBC, lalu berhenti dan lapor.
- **PMKID** butuh jaringan WPA2-PSK di 2,4 GHz yang beneran nunjukin PMKID-nya.
- **Mask dibatasi** 10.000.000 kandidat; HP lebih lambat daripada GPU.
- **Kebanyakan adaptor murah cuma 2,4 GHz** — 5/6 GHz butuh adaptor di atas; kanal yang nggak didukung ditolak, bukan dipalsukan.
- **USB OTG tanpa root** — jalur USB lewat adaptor dan driver bawaan. Root dan `wpa_supplicant` HP cuma dipakai kalau kamu nyalain mode Wi‑Fi HP di perangkat yang sudah root; nggak semua radio internal mendukung monitor mode, dan PixieDust butuh supplicant yang dibangun dengan dukungan WPS.
- **Di sini nggak ada klaim sudah diuji di perangkat asli** — build dan coba sendiri di HP, adaptor, dan jaringan kamu.

## FAQ

<details>
<summary><strong>Ini legal nggak?</strong></summary>
Ngecek jaringan sendiri, atau jaringan yang kamu punya izin tertulis, memang buat itu aplikasi ini. Nyasarang jaringan yang bukan milikmu itu ilegal di sebagian besar negara.
</details>

<details>
<summary><strong>Kenapa APK-nya gede amat?</strong></summary>
Isinya Python 3.11 (Chaquopy), libusb, mesin, firmware, pixiewps native, dan alat root (`tcpdump`), yang diekstrak waktu pemasangan.
</details>

<details>
<summary><strong>Butuh internet nggak?</strong></summary>
Nggak — pindai, tangkap, PMKID, cek, dan pemecah jalan offline. Cuma cek/unduh update, wordlist, dan unggahan OnlineHashCrack opsional yang nyentuh jaringan.
</details>

<details>
<summary><strong>Kata sandi saya dikirim nggak?</strong></summary>
Nggak. Handshake, PIN, dan kata sandi tetap di penyimpanan pribadi aplikasi di HP. Nggak ada yang diunggah otomatis; satu-satunya unggahan adalah OnlineHashCrack opsional yang kamu konfirmasi sendiri (ngirim berkas tangkapan pilihan, bukan PIN atau kata sandi kamu, ke onlinehashcrack.com).
</details>

<details>
<summary><strong>Bisa nggak mecahin tangkapan dari alat lain?</strong></summary>
Bisa. Buka `.hc22000` langsung di pemecah, atau impor `.pcap` / `.pcapng` / `.cap` dan biarin konverternya yang nyiapin.
</details>

## Dukung proyek

PixieCoreX gratis dan mandiri. Kalau kerasa membantu, berapa pun jumlahnya sangat berarti — salin alamat dari dompet kamu:

| Koin | Alamat |
|---|---|
| <img src="https://cdn.simpleicons.org/bitcoin/F7931A" width="18" height="18" alt="Bitcoin" /> **Bitcoin (BTC)** | `bc1qkcxl9wssq0ulfkapshupu6s4p9m9spyypgyudw` |
| <img src="https://cdn.simpleicons.org/ethereum/627EEA" width="18" height="18" alt="Ethereum" /> **Ethereum (ETH)** | `0x785D5A5a29FC25D7460095f8c09CEC4C6c10c8e0` |
| <img src="https://cdn.simpleicons.org/litecoin/345D9D" width="18" height="18" alt="Litecoin" /> **Litecoin (LTC)** | `ltc1qpsn499zgzu9sqap67w8l4vumjlda3mk7gnrnfc` |
| <img src="https://cdn.simpleicons.org/solana/9945FF" width="18" height="18" alt="Solana" /> **Solana (SOL)** | `8xnMikxK2SADx4ZAo46WRZ6cMZ2gdLjhegNi1PBuf1oe` |
| <img src="docs/icons/tron.png" width="18" height="18" alt="Tron" /> **Tron (TRX)** | `TXUYnmCwXAXV7HRntyKzkkrZSDRaBVTFzK` |
| <img src="https://cdn.simpleicons.org/tether/26A17B" width="18" height="18" alt="Tether" /> **USDT (TRC20)** | `TDaku4eHSeTWAGYEJWUKj3ujXuYFg5u6Ve` |

Alamat cuma buat info — PixieCoreX nggak pernah minta bayaran buat membuka fitur apa pun. Kontak: [t.me/PixieDustapp](https://t.me/PixieDustapp)

## Kode dan lisensi

Kode sumber lengkap, petunjuk build, catatan rilis, dan APK bertanda tangan: **https://github.com/mohadexter/PixieCoreX**

GPL-2.0 — Java/XML untuk antarmuka, Python untuk mesin, libusb untuk radio. USB OTG tanpa root; root opsional cuma buat mode Wi‑Fi HP. Lihat [LICENSE](LICENSE) dan [NOTICE](NOTICE).
