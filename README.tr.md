<p align="center">
  <a href="README.md">English</a> •
  <a href="README.ar.md">العربية</a> •
  <a href="README.de.md">Deutsch</a> •
  <a href="README.es.md">Español</a> •
  <a href="README.fr.md">Français</a> •
  <a href="README.id.md">Bahasa Indonesia</a> •
  <a href="README.it.md">Italiano</a> •
  <a href="README.ja.md">日本語</a> •
  <a href="README.pt.md">Português</a> •
  <a href="README.ru.md">Русский</a> •
  <b>Türkçe</b> •
  <a href="README.zh-CN.md">简体中文</a>
</p>

# PixieCoreX — Wi‑Fi Güvenliğini Kontrol Et, El Sıkışmaları Doğrudan Android'den Yakala

<p align="center">
  <a href="https://github.com/mohadexter/PixieCoreX/releases/tag/v1.1.2">
    <img src="https://img.shields.io/badge/Release-1.1.2-blue" alt="Release 1.1.2">
  </a>
  <img src="https://img.shields.io/badge/Platform-Android-green?logo=android" alt="Android">
  <img src="https://img.shields.io/badge/License-GPL--2.0-blue" alt="GPL-2.0">
</p>

<p align="center">
  <a href="ARTICLE.md">📄 Teknik makale (EN)</a> •
  <a href="README-BUILD.md">🔧 Derleme kılavuzu (AR)</a> •
  <a href="https://t.me/PixieDustapp">💬 Telegram</a>
</p>

## APK İndir 📥

**[PixieCoreX 1.1.2 — releases/tag/v1.1.2](https://github.com/mohadexter/PixieCoreX/releases/tag/v1.1.2)**

- Dosya: `PixieCoreX-1.1.2.apk` — 33.445.608 bayt
- SHA-256: `1ad7aaee3123236189963f419b27bb75d0d9322693981eb3ac8db1343dca69fb`
- Paket: `ma.pixiedust.app` — 1.1.1'in üstüne kurulur, ayarlar ve geçmiş yerinde kalır

## 1.1.2'de Neler Var

**Yeni**
- **OnlineHashCrack'e yükleme** — yakaladığın el sıkışmayı ya da PMKID'yi doğrudan uygulamadan gönder: ücretsiz hesabının e-postasını Settings'e bir kez yaz, onayla, sonuç OnlineHashCrack panelinde görünsün. Şifre yok, API anahtarı yok.
- **Root'la telefon Wi‑Fi'si** *(isteğe bağlı)* — root'lu telefon kendi Wi‑Fi'sini kullanabilir: ilk açılışta bir kez telefon Wi‑Fi'si (root) ya da sadece USB OTG seçiyorsun, gerekirse Wi‑Fi kendi kendine açılıyor. Settings'ten istediğin zaman değiştirebilirsin. Root'suz telefonlar bunun farkını bile görmez.
- **Uygulama içi güncellemeler** — indirme PixieCoreX içinde ilerleme çubuğu ve bildirimle dönüyor, sonra kontrol ediliyor (SHA-256 + imza sertifikası) ve uygulama içi yükleyiciyle kuruluyor — sistemin İndirilenler uygulamasına hiçbir şey düşmüyor.
- **Projeyi destekle** — tarama başlığında Telegram'ın yanında kalp düğmesi, Settings'te Support kartı, ilk başarılı sonuçtan sonra bir kerelik destek bağlantısı ve bağış adreslerine eklenen USDT (TRC20). Hiçbir özellik ödeme arkasına kilitli değil.

**İyileştirmeler**
- **Copy log** — bir şey ters gidince kısa bir tanılama bloğu kopyalıyor (cihaz, adaptör, aşama, günlüğün sonu; PIN/PSK gizli), destek sohbetine yapıştırıver.
- **WPA Cracker düğmesi** — artık kehribar rengi ve el sıkışma ya da PMKID yakaladığın anda **Upload to OnlineHashCrack**'in tam altında.
- **PixieDust daha hızlı** — içeride gelen yerel pixiewps motoru (`libpixie_crack.so`), yedeğinde forward-Ralink var.
- **PMKID yakalamaları** — toplama artık `.hc22000`'in yanına bir de `.pcap` kaydediyor.

**Düzeltmeler**
- **Android'de USB adaptör açılışı** — MT7601U artık birkaç kez deniyor, RTL8812AU daha düzgün ele alınıyor.
- **Kanal taraması** — takılan kanal geçişi artık taramayı kesmiyor.
- **WPS oturumları** — oturumlar daha temiz yönetiliyor ve kapatılıyor.
- **USB ve tanılama** — hata raporları ve toparlanma daha anlaşılır.

## Kısa Anlatım

**PixieCoreX**, Wi‑Fi güvenliğini kontrol etmek için bir Android aracı. **USB OTG** adaptörüyle root'suz çalışır; root'lu bir telefonda istersen **telefonun kendi Wi‑Fi'sini** de kullanabilir:

1. Tara — etraftaki erişim noktalarına bak ve hedefini seç.
2. Yakala — WPA 4 yollu el sıkışmasını kaydet ya da istemci beklemeden **PMKID topla**.
3. Dönüştür — yakalamayı `hashcat` biçimine (`.hc22000`) çevir.
4. Kır — dosyayı telefonda çevrimdışı dene: kelime listesi, yerleşik liste, SSID varyantları ya da maske.
5. Yükle — el sıkışmayı ya da PMKID'yi **OnlineHashCrack**'e gönder (isteğe bağlı, şifre ya da API anahtarı yok).
6. Kontrol et — ağı üç bakımdan geçir: **PBC WPS**, **gizli SSID'yi ortaya çıkar** ve **Evil twin**.

Arayüz **Java + XML**; radyo motoru **libusb** üstünde **Python 3.11** (Chaquopy). USB OTG modu root istemez, `wpa_supplicant`'a dokunmaz; isteğe bağlı telefon Wi‑Fi modu root ister ve telefonun supplicant'ını sürer. İkinci cihaza gerek yok.

## Özellikler

| Ne yapar | Ayrıntılar |
|---|---|
| 🤝 **WPA 4 yollu el sıkışma yakalama** | pcap kaydedilmeden önce yerleşik doğrulayıcı her şeye bakıyor |
| 🆔 **PMKID toplama** | Bir kez sahte ilişkilendirme yap, ilk EAPOL'den PMKID'yi oku — istemci beklemeden. 2,4 GHz'de WPA2-PSK. `.hc22000`'in yanına `.pcap` (beacon + M1) da kaydediyor |
| ☁️ **OnlineHashCrack'e yükleme** *(isteğe bağlı)* | Ücretsiz hesabın e-postasını Settings'e yaz, onayla, yakalama onlinehashcrack.com'a gitsin; sonuç panelinde. Şifre ya da API anahtarı yok |
| 📱 **Root'la telefon Wi‑Fi'si** *(isteğe bağlı)* | Açılışta bir kez seç (telefon Wi‑Fi'si ya da sadece USB OTG, Settings'ten değişir): yönetilen tarama, PBC WPS ve PixieDust telefon Wi‑Fi'si üzerinden. Root'suz telefonlar etkilenmez |
| ⚡ **PixieDust motoru** | WPS PIN'i içerideki yerel **pixiewps** ile (`libpixie_crack.so`) kurtarır, forward-Ralink yedeği var, çevrimiçi PIN tahmini yok |
| 🔑 **Çevrimdışı WPA kırıcı** | `.hc22000` dosyasını cihazda kelime listesine karşı dener: GitHub listeleri, yerleşik liste, SSID varyantları ya da maske (10.000.000 adaya kadar) |
| ⚡ **WPA Cracker düğmesi** | Yakalama tutunca kehribar düğme **Upload to OnlineHashCrack**'in hemen altında; kırıcıyı dosya yüklenmiş halde açar |
| 🔁 **Yakalama dönüştürücü** | `.pcap`, `.pcapng` ya da `.cap` dosyasını çevrimdışı `hashcat -m 22000` yapar; biçimi baytlardan anlar |
| 🧰 **Hash yöneticisi** | `.hc22000` dosyalarını birleştir, tekrarları sil, ağlara bak, kümeyi ya da CSV'yi dışa aktar |
| 🚀 **Hız testi** | Bu telefonun saniyede kaç PBKDF2 denemesi yaptığını ölçer, radyoya hiç dokunmadan |
| 📶 **PBC WPS kontrolü** | Yönlendiricinin WPS düğmesine bastıktan sonra bir push-button oturumu; PSK, Copy'li bir kartta çıkar |
| 🕵️ **Gizli SSID'yi ortaya çıkar** | Sınırlı bir probe turu ile gizli ağın adını geri getirir |
| 👥 **Evil twin kontrolü** | Son taramadaki aynı adlı tüm AP'leri karşılaştırır, daha zayıf klonu ya da başka üreticiyi işaretler — hiçbir şey göndermez |
| 🛰️ **Rogue AP kontrolü** | Aynı bakış tüm son tarama için, Tools'tan, salt okunur rapor |
| 🟢 **Bilinen yönlendiriciler** | WPS'te zayıf 800'den fazla yönlendiricinin çevrimdışı veritabanı (Ralink / Realtek / Broadcom) |
| 📡 **Canlı istemci tablosu** | Tarama ve yakalama sırasında MAC adreslerini ve sinyal gücünü gösterir |
| 📶 **Sinyale göre sıralı liste** | En güçlü en üstte; biliniyorsa üretici ve modeliyle, cihazda önbelleklenir |
| 📁 **El sıkışma deposu** | `Download/Handshake` içinde (`Android/data` değil), Settings'ten değiştirilebilir |
| 📊 **Sonuçlar ve özel geçmiş** | **Handshake** / **PixieDust** diye iki sekme, hepsi cihazda kalır |
| ❌ **Dürüst hata + Copy log** | Her hata kırmızı X ve gerçek nedeni gösterir; **Copy log** kısa bir tanılamayı kopyalar (cihaz, adaptör, aşama, günlük; PIN/PSK gizli) |
| 🔄 **Uygulama içi güncellemeler** | GitHub'daki changelog'a bakar; uygulama içinde çubuk ve bildirimle indirir; SHA-256 + sertifikayı doğrular; iç yükleyiciden tek dokunuşla kurar |
| ❤️ **Projeyi destekle** | Tarama başlığında kalp düğmesi, Settings'te Support kartı, ilk başarıdan sonra bir kerelik bağlantı, BTC / ETH / LTC / SOL / TRX / USDT (TRC20) adreslerini tek dokunuşla kopyala — paralı özellik yok |
| 🌍 **12 dil** | English, Français, العربية (RTL), Español, Português, Русский, 中文, Türkçe, Deutsch, Italiano, 日本語, Bahasa Indonesia |
| **Sistem yazı tipi** | Roboto (Android'in yazı tipi); sadece açık tema |

## Araçlar ve Wi‑Fi Kontrolü

**Tools ekranı** (adaptör gerekmez): kelime listeli WPA Cracker, yakalama dönüştürücü, hash yöneticisi, hız testi, Rogue AP kontrolü, Settings ve GitHub proje bağlantısı.

**Wi‑Fi kontrolü** (bir ağı açınca):

| Kontrol | Ne yapar | Sınırı |
|---|---|---|
| **PBC WPS** | Bir WPS push-button oturumu; yönlendirici PSK'yi verir. Önce WPS düğmesine bas | Tek deneme, sonra durur |
| **Gizli SSID'yi ortaya çıkar** | Sınırlı probe turu ve yanıtları karşılaştırarak adı bulma | Sınırlı sayı; flood yok |
| **Evil twin** | Son taramadaki aynı adlı tüm AP'leri karşılaştırır; zayıf klon ya da başka üretici işaretlenir | Salt okunur |

USB adaptörlerde **PBC WPS** tek WPS yolu. Root'lu telefonda **telefon Wi‑Fi'si** modu **PixieDust**'ı da ekliyor (OneShot mantığı): telefonun supplicant'ı üzerinden iki WPS alışverişi, sonra PIN pixiewps motoruyla çevrimdışı kurtarılıyor — çevrimiçi PIN tahmini yok, deauth flood yok. Telefon Wi‑Fi'sinden gelen satırlarda **PBC WPS** ve **PixieDust** var; yakalama, PMKID ve gizli SSID için yine USB adaptör gerekiyor.

## Teknik Mimari

| Katman | Ne kullanıyor |
|---|---|
| Arayüz | Java + XML, 12 dil |
| Motor | Python 3.11 (Chaquopy) + libusb 1.0.30 |
| Yerel | `libwpa.so` / `libwpa_ce.so` (PBKDF2 / WPA), `libpixie_crack.so` (pixiewps), yonga başına sürücüler |
| Root (isteğe bağlı) | Telefon Wi‑Fi'si: `su` + `wpa_supplicant` / `wpa_cli` + PixieDust için gömülü `tcpdump` |
| ABI | `arm64-v8a`, `armeabi-v7a` *(x86 yok, emülatör yok)* |
| İmza | Release, v2 — sertifika SHA-256 `18fab90662b96344e4548c36bcc5eebbb7c714582af2b120b746cdbfcfabb17c` |
| Güncellemeler | Açılışta `docs/update.json` (çevrimdışıysa sessiz) → uygulama içinde çubuk ve bildirimle indirme → SHA-256 + sertifika doğrulaması → iç yükleyici |

## Android Desteği

| Özellik | Değer |
|---|---|
| `minSdk` | 21 — Android 5.0 (Lollipop) |
| `targetSdk` / `compileSdk` | 34 — Android 14 |
| ABI | `arm64-v8a`, `armeabi-v7a` |
| Diller | 12 |
| Tema | Sadece açık |
| Root | İsteğe bağlı — sadece telefon Wi‑Fi'si modu için; USB OTG root istemez |
| İnternet izni | Sadece güncelleme kontrolü/indirmesi, kelime listeleri ve isteğe bağlı OnlineHashCrack yüklemesi için |

Android 5.0 ve üstünde USB OTG ile çalışır (çok güç çeken adaptörlere beslemeli bir hub gerekebilir); root'lu telefon isterse kendi Wi‑Fi'sini de kullanabilir.

## Güvenlik ve Gizlilik

- **USB OTG root'suz** — `wpa_supplicant` yok, ikinci cihaz yok. Root sadece telefon Wi‑Fi'si modunu seçersen istenir.
- **PBC WPS: tek deneme** — tekrar yok, çevrimiçi PIN tahmini yok, PIN listesi yok.
- **Telefon Wi‑Fi'sinde PixieDust (root, isteğe bağlı)** — telefonun supplicant'ı üzerinden iki WPS alışverişiyle PIN'i çevrimdışı kurtarıp PSK'yi okur. Sadece telefon Wi‑Fi'si modunu seçip onay penceresini kabul edince çalışır. WEP yok.
- **Gizli SSID'yi ortaya çıkar** — sınırlı probe turu, sonra durur ve raporlar.
- **Evil twin** ve **Rogue AP** — sadece son taramayı okur; hiçbir şey göndermez.
- **Yakalamada isteğe bağlı deauth** — sınırlı ve hedefli, asla flood değil. Sadece izinli ağlarda kullan.
- **PMKID toplama** — bir sahte ilişkilendirme ve yanıtı okuma; istemcilere deauth yok.
- **Cihazdaki veriler**: el sıkışmalar, PIN'ler ve şifreler uygulamanın özel deposunda kalır; geçmişi silersen onlar da gider. **Kendi kendine hiçbir şey yüklenmez.** Dışarı çıkmanın tek yolu, senin onayladığın isteğe bağlı OnlineHashCrack yüklemesi (seçtiğin yakalama dosyasını girdiğin e-postayla onlinehashcrack.com'a yollar); **Copy log** sadece maskeli bir tanılamayı kopyalar (PIN/PSK gizli).
- **Ağ bağlantıları**: güncelleme kontrolü/indirmesi, kelime listesi kataloğu ve indirmesi, isteğe bağlı OnlineHashCrack yüklemesi.

## Nasıl Çalışıyor

### 1. WPA 4 yollu el sıkışma yakalama
Uygulama hedef ağa ayarlanır ve bir istemcinin el sıkışmasını (M1–M4) dinler. İstemci kendiliğinden yeniden bağlanmazsa, o BSSID'de daha önce görülen istemcilere **sınırlı ve hedefli** deauth patlamaları gider (en fazla 3 istemci × 3 tur, en fazla 4 patlama). pcap **sadece** doğrulayıcı kırılabilir bir çift bulursa kaydedilir.

### 2. PMKID toplama
Bir kez sahte ilişkilendirme ve ilk EAPOL'den PMKID'yi okuma. AP bunu vermiyorsa açık açık söylenir. 2,4 GHz'de WPA2-PSK. `.hc22000` ve `.pcap` (beacon + M1) birlikte kaydedilir.

### 3. PBC WPS kontrolü
Yönlendiricinin WPS düğmesine bas, uygulama adaptörü açar ve **tek bir oturum** başlatır. Tuttuysa = Copy'li PSK kartı; tutmadıysa = nedeniyle birlikte kırmızı X, tekrar döngüsü yok.

### 4. Gizli SSID'yi ortaya çıkar
Gizli BSSID'ye sınırlı probe turu ve yanıtların karşılaştırılması; sonuç ya addır ya da probe sayısı ve neden.

### 5. Evil twin kontrolü
Son taramadaki aynı adlı tüm AP'leri gruplar; daha zayıf bir klon ya da farklı OUI işaretlenir. Salt okunur.

### 6. OnlineHashCrack'e yükleme (isteğe bağlı)
1. **Settings → OnlineHashCrack** bölümüne ücretsiz hesabının e-postasını yaz (şifre de API anahtarı da saklanmaz).
2. El sıkışma ya da PMKID yakaladıktan sonra **Upload to OnlineHashCrack**'e dokun ve onayla.
3. Dosya (`.pcap`, `.cap` ya da `.pcapng`, en fazla 100 MB) onlinehashcrack.com'a gider; sonuç kartı kaç hash'in kabul edildiğini, zaten gönderilmiş olduğunu ya da reddedildiğini gösterir.
4. Görev ve durumu OnlineHashCrack panelinde görünür, bildirim hesabının e-postasına gelir.

### 7. Root'la telefon Wi‑Fi'si (isteğe bağlı)
Root'lu bir telefonda ilk açılış **Use the phone's own Wi-Fi (root)** ya da **USB OTG only** diye sorar ("Don't ask again" ile); **Settings → Phone Wi-Fi (root)** bölümünden değiştirilebilir.

- **Tarama** — Android'in `wpa_supplicant`'ı yönetilen bir tarama yapar (sonuçlarda WPS bayrağı olur), OTG adaptörüne gerek yok.
- **PBC WPS** — telefonun supplicant'ı üzerinden bir push-button alışverişi.
- **PixieDust** — OneShot mantığı: ayrı bir supplicant (`-dd -K`) ve gömülü `tcpdump` M1–M3'ü yakalar, pixiewps motoru PIN'i çevrimdışı kurtarır, ardından gerçek PIN'le ikinci bir alışveriş Network Key'i okur. Sistem supplicant'ı durdurulur, sonra yeniden başlatılır.
- Yakalama, PMKID ve gizli SSID için hâlâ USB gerekiyor; root'suz telefonlar root sorusunu hiç görmez.

## Desteklenen Donanım

**Bantlar** sütunu, adaptörün 5/6 GHz'e çıkıp çıkmadığını yoksa sadece 2,4 GHz mi yaptığını söyler.

| Grup | Yonga | Adaptör / varyant | Bantlar |
|---|---|---|---|
| Ralink | RT5370 | — | Sadece 2,4 GHz |
| Ralink | RT5372 | — | 2,4 / 5 GHz |
| Ralink | RT5572 | MIMO | 2,4 / 5 GHz |
| Ralink | RT3070 | high power | Sadece 2,4 GHz |
| Ralink | RT2570 | legacy | Sadece 2,4 GHz |
| MediaTek | MT7601U | (Ralink id) | Sadece 2,4 GHz |
| MediaTek | MT7610U | AC600 | 2,4 / 5 GHz |
| MediaTek | MT7612U | AC1200 | 2,4 / 5 GHz |
| MediaTek | MT7921AU | Wi-Fi 6 | 2,4 / 5 GHz |
| MediaTek | MT7925U | Wi-Fi 7 | 2,4 / 5 / 6 GHz |
| Atheros | AR9271 | AWUS036NHA | Sadece 2,4 GHz |
| Realtek | RTL8187 / RTL8188EUS / RTL8192FU | — | Sadece 2,4 GHz |
| Realtek | RTL8188FTV | — | Sadece 2,4 GHz |
| Realtek | RTL8192EU | DWA-131 rev. E | Sadece 2,4 GHz |
| Realtek | RTL8192CU / RTL8188CU / RTL8188RU *(deneysel)* | AWUS036NHR, EW-7811Un, WNA1000M | Sadece 2,4 GHz |
| Realtek | RTL8812AU | AWUS036ACH | 2,4 / 5 GHz |
| Realtek | RTL8814AU | AC1900 | 2,4 / 5 GHz |
| Realtek | RTL8821AU | AC600 | 2,4 / 5 GHz |
| Realtek | RTL8822BU | AC1200 | 2,4 / 5 GHz |
| Realtek | RTL8922AU | Wi-Fi 7 | 2,4 / 5 / 6 GHz |
| Realtek | RTL8811CU / RTL8822CU | — | 2,4 / 5 GHz |
| TP-Link | RTL8192EU | TL-WN821N v5/v6, TL-WN822N v4, TL-WN823N v2/v3 | Sadece 2,4 GHz |
| TP-Link | RTL8188EUS | TL-WN722N v2/v3 | Sadece 2,4 GHz |
| TP-Link | Archer T2U Plus | — | 2,4 / 5 GHz |

Sadece ARM — `arm64-v8a` ve `armeabi-v7a`.

## Ekran Görüntüleri (1.1.2)

Bu ekran görüntüleri **1.1.2** çalışan gerçek bir telefonda alındı — Tools ekranı, Wi‑Fi denetimi, çevrimdışı cracker, OnlineHashCrack yüklemesi, root ile telefon Wi‑Fi'si ve uygulama içi güncellemeleri gösterir.

| Ağ detayı | Yakalama ekranı | Sonuç | Tarama ekranı |
|---|---|---|---|
| ![Ağ detayı](docs/screenshots/screen1.jpg) | ![Yakalama ekranı](docs/screenshots/screen2.jpg) | ![Sonuç](docs/screenshots/screen3.jpg) | ![Tarama ekranı](docs/screenshots/screen4.jpg) |

| Tools ekranı | WPA Cracker |
|---|---|
| ![Tools ekranı](docs/screenshots/screen5.jpg) | ![WPA Cracker](docs/screenshots/IMG_20261204_225415.jpg) |

- **Ağ detayı** — handshake yakalama ve PixieDust saldırısı için eylem kartları; ağın güvenliği, kanalı ve WPS bilgileriyle.
- **Yakalama ekranı** — kaydedilen dosya yolunu gösteren "Handshake saved" penceresiyle beş aşamalı yakalama görünümü.
- **Sonuç** — kurtarılan PIN ve PSK özeti, kopyalama düğmeleri ve "New scan".
- **Tarama ekranı** — sinyal, WPS rozetleri, istemci sayısı ve Adapter/Scan düğmeleriyle ağ listesi.
- **Tools ekranı** — WPA Cracker, Yakalama dönüştürücü, Hash yöneticisi, Crack testi, Rogue AP kontrolü, Ayarlar, GitHub bağlantısı.
- **WPA Cracker** — çevrimdışı kelime listesi kırma: hash ve kelime listesi seçimi, canlı yüzde, hız ve kalan süre.

## Arayüz ve Güncellemeler

- **Scan** — yakındaki erişim noktaları, en güçlü sinyal en üstte, üretici ve modeliyle; başlıkta kalp düğmesi ve Telegram.
- **Ağ** — BSSID, kanal, şifreleme, WPS sürümü, istemci sayısını gösteren kart, ardından **Wi‑Fi audit**, **Capture WPA handshake**, **PMKID**.
- **Capture** — beş aşama, sade anlatım ve tek bir Start/Stop düğmesi.
- **Başarı/hata** — Open/Copy'li yol ya da kırmızı X, neden ve **Copy log**.
- **Tools** — WPA Cracker, Capture converter, Hash manager, Test crack, Rogue AP check, Settings, proje bağlantısı.
- **Settings** — el sıkışmaların yeri, tarama süresi, OnlineHashCrack e-postası, güncellemeler, dil, adaptör sürücüsü, telefon Wi‑Fi'si (root) modu, Support kartı, "tüm ağları göster".
- **Geçmiş** — **Handshake** / **PixieDust** sekmeleri; Clear sadece baktığın sekmeyi siler.
- **Support** — kalp düğmesi, Settings'teki kart, ilk başarıdan sonra bir kerelik bağlantı.

**Güncellemeler:**
1. Açılışta internet varsa uygulama GitHub'daki `docs/update.json` dosyasını okur (çevrimdışıysa sessiz kalır).
2. Yeni sürüm → göze batmayan bir bildirim + pencere: **What's new / Later / Download**.
3. **Download** APK'yi uygulama içinde indirir (ön plan hizmeti + ilerleme çubuğu + bildirim — `DownloadManager` yok) ve ardından SHA-256 + imza sertifikasını kontrol eder; bir şey uymazsa dosyayı siler ve kurulumu engeller.
4. "Kuruluma hazır" bildirimi iç yükleyiciyi açar; o da bir kez daha kontrol eder ve Install'a bastığında sistem yükleyicisine devreder.
5. **Later** o sürümü bir sonrakine kadar gizler; **What's new** güncellemeden sonra gömülü changelog'dan çevrimdışı ve **About → Release notes** içinden açılır.

## Dürüst Sınırlar

- Listedeki model bir **ipucu**, söz değil — yongalar ve yazılımlar değişir; uygulama denemeden bir açık var demez.
- **Çevrimiçi PIN tahmini yok** — PIN listesi ve çevrimiçi deneme 1.1.x'te kaldırıldı. USB'de tek yol PBC WPS. Root'lu telefonda telefon Wi‑Fi'si modu PixieDust'ı ekler: iki WPS alışverişi, sonra PIN pixiewps ile çevrimdışı kurtarılır.
- **Kilit atlatma yok** — bir PBC denemesi, sonra durur ve raporlar.
- **PMKID** 2,4 GHz'de PMKID'yi gerçekten veren bir WPA2-PSK ağı ister.
- **Maske sınırı** 10.000.000 aday; telefon bir GPU'dan yavaştır.
- **Ucuz adaptörlerin çoğu sadece 2,4 GHz** — 5/6 GHz için yukarıdaki adaptörler gerekir; desteklenmeyen kanallar reddedilir, yokmuş gibi yapılmaz.
- **USB OTG root'suz** — USB yolu adaptör ve gömülü sürücüler üzerinden gider. Root ve telefonun `wpa_supplicant`'ı sadece root'lu bir cihazda telefon Wi‑Fi'si modunu açarsan kullanılır; her dahili radyo monitor mode desteklemez ve PixieDust WPS desteğiyle derlenmiş bir supplicant ister.
- **Burada gerçek cihazda test edildi diye bir iddia yok** — kendin derle, kendi telefonunda, adaptöründe ve ağında dene.

## SSS

<details>
<summary><strong>Bu yasal mı?</strong></summary>
Kendi ağını ya da yazılı iznin olan bir ağı kontrol etmek için yapıldı. Başkasının ağına saldırmak çoğu ülkede yasa dışıdır.
</details>

<details>
<summary><strong>APK neden bu kadar büyük?</strong></summary>
İçinde Python 3.11 (Chaquopy), libusb, motor, yazılımlar, yerel pixiewps ve root araçları (`tcpdump`) var; kurulumda açılıyor.
</details>

<details>
<summary><strong>İnternet gerekiyor mu?</strong></summary>
Hayır — tarama, yakalama, PMKID, kontroller ve kırıcı çevrimdışı çalışır. Ağa sadece güncelleme kontrolü/indirmesi, kelime listeleri ve isteğe bağlı OnlineHashCrack yüklemesi çıkar.
</details>

<details>
<summary><strong>Şifrelerim bir yere gönderiliyor mu?</strong></summary>
Hayır. El sıkışmalar, PIN'ler ve şifreler cihazdaki uygulamanın özel deposunda kalır. Kendi kendine hiçbir şey yüklenmez; tek yükleme senin onayladığın isteğe bağlı OnlineHashCrack yüklemesidir (seçilen yakalama dosyasını yollar, PIN'lerini ya da şifrelerini değil).
</details>

<details>
<summary><strong>Başka bir aracın yakalamasını kırabilir miyim?</strong></summary>
Evet. `.hc22000` dosyasını doğrudan kırıcıda aç ya da `.pcap` / `.pcapng` / `.cap` içe aktar, dönüştürücü hazırlasın.
</details>

## Projeyi Destekle

PixieCoreX ücretsiz ve bağımsız. İşine yaradıysa ne kadar olursa olsun makbule geçer — cüzdanından bir adres kopyala:

| Coin | Adres |
|---|---|
| <img src="https://cdn.simpleicons.org/bitcoin/F7931A" width="18" height="18" alt="Bitcoin" /> **Bitcoin (BTC)** | `bc1qkcxl9wssq0ulfkapshupu6s4p9m9spyypgyudw` |
| <img src="https://cdn.simpleicons.org/ethereum/627EEA" width="18" height="18" alt="Ethereum" /> **Ethereum (ETH)** | `0x785D5A5a29FC25D7460095f8c09CEC4C6c10c8e0` |
| <img src="https://cdn.simpleicons.org/litecoin/345D9D" width="18" height="18" alt="Litecoin" /> **Litecoin (LTC)** | `ltc1qpsn499zgzu9sqap67w8l4vumjlda3mk7gnrnfc` |
| <img src="https://cdn.simpleicons.org/solana/9945FF" width="18" height="18" alt="Solana" /> **Solana (SOL)** | `8xnMikxK2SADx4ZAo46WRZ6cMZ2gdLjhegNi1PBuf1oe` |
| <img src="docs/icons/tron.png" width="18" height="18" alt="Tron" /> **Tron (TRX)** | `TXUYnmCwXAXV7HRntyKzkkrZSDRaBVTFzK` |
| <img src="https://cdn.simpleicons.org/tether/26A17B" width="18" height="18" alt="Tether" /> **USDT (TRC20)** | `TDaku4eHSeTWAGYEJWUKj3ujXuYFg5u6Ve` |

Adresler sadece bilgi olsun diye — PixieCoreX bir özelliği açmak için asla para istemez. İletişim: [t.me/PixieDustapp](https://t.me/PixieDustapp)

## Kod ve Lisans

Tam kaynak kodu, derleme kılavuzu, sürüm notları ve imzalı APK: **https://github.com/mohadexter/PixieCoreX**

GPL-2.0 — arayüz için Java/XML, motor için Python, radyo için libusb. USB OTG root istemez; root isteğe bağlıdır ve sadece telefon Wi‑Fi'si modu içindir. [LICENSE](LICENSE) ve [NOTICE](NOTICE) dosyalarına bak.
