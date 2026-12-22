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

# PixieCoreX — Android'den Wi‑Fi Güvenlik Denetimi ve El Sıkışma Yakalama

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

**Android telefonunuzdan USB OTG ile Wi‑Fi tarayın, yakalayın, kırın ve denetleyin — root gerekmez; root'lu telefonlarda isteğe bağlı telefon Wi‑Fi modu ile.**

## APK İndir 📥

**[PixieCoreX 1.1.2 — releases/tag/v1.1.2](https://github.com/mohadexter/PixieCoreX/releases/tag/v1.1.2)**

- Dosya: `PixieCoreX-1.1.2.apk` — 33.445.608 bayt
- SHA-256: `1ad7aaee3123236189963f419b27bb75d0d9322693981eb3ac8db1343dca69fb`
- Paket: `ma.pixiedust.app` — 1.1.1 üzerine kurulur, ayarlar ve geçmiş korunur

## 1.1.2 Yenilikleri

**Yeni**
- **OnlineHashCrack'e yükleme** — yakalanan el sıkışmayı veya PMKID'yi doğrudan uygulamadan gönderin: ücretsiz hesabınızın e-postasını Settings'te bir kez ekleyin, onaylayın; sonuç OnlineHashCrack panelinizde görünür. Şifre veya API anahtarı yok.
- **Root ile telefon Wi‑Fi'si** *(isteğe bağlı)* — root'lu telefon kendi Wi‑Fi'sini kullanabilir: açılışta bir kez telefon Wi‑Fi'si (root) veya yalnızca USB OTG seçin; gerekirse Wi‑Fi otomatik açılır. Settings'ten değiştirilebilir. Root'suz telefonlar etkilenmez.
- **Uygulama içi güncellemeler** — indirme PixieCoreX içinde ilerleme çubuğu ve bildirimle yapılır, ardından doğrulanır (SHA-256 + imza sertifikası) ve uygulama içi yükleyiciden kurulur — sistem İndirilenler uygulamasında kuyruk yok.
- **Projeyi destekle** — tarama ekranında Telegram yanında kalp düğmesi, Settings'te Support kartı, ilk başarılı sonuçtan sonra tek seferlik destek bağlantısı ve bağış adreslerine USDT (TRC20) eklendi. Hiçbir özellik ödeme arkasına kilitlenmez.

**İyileştirmeler**
- **Copy log** — bir hatadan sonra kısa bir tanılama bloğu kopyalar (cihaz, adaptör, aşama, günlük sonu; PIN/PSK maskeli).
- **WPA Cracker düğmesi** — yakalanan el sıkışma veya PMKID'de artık kehribar rengi ve **Upload to OnlineHashCrack** hemen altında.
- **Daha hızlı PixieDust** — gömülü yerel pixiewps motoru (`libpixie_crack.so`) ve forward-Ralink yedeği.
- **PMKID yakalamaları** — toplama, `.hc22000` yanında bir `.pcap` de kaydeder.

**Düzeltmeler**
- **Android'de USB adaptör başlatma** — MT7601U yeniden denemeleri ve RTL8812AU işleme.
- **Kanal taramaları** — takılan kanal atlamaları taramayı artık durdurmuyor.
- **WPS oturumları** — daha temiz oturum yönetimi ve kapatma.
- **USB işleme ve tanılama** — daha net hata raporları ve kurtarma.

## Kısa açıklama

**PixieCoreX**, Android için bir Wi‑Fi güvenlik testi tezgâhıdır. **USB OTG** adaptörüyle root olmadan çalışır; root'lu bir telefonda isteğe bağlı olarak **telefonun kendi Wi‑Fi'sini** kullanabilir:

1. Yakındaki erişim noktalarını **tarayın** ve hedef seçin.
2. Bir WPA 4 yollu el sıkışması **yakalayın** veya istemci beklemeden **PMKID toplayın**.
3. Yakalamayı `hashcat` biçimine (`.hc22000`) **dönüştürün**.
4. Dosyayı telefonda çevrimdışı **kırın**: kelime listesi, yerleşik liste, SSID varyantları veya maske.
5. El sıkışmayı veya PMKID'yi **OnlineHashCrack'e yükleyin** (isteğe bağlı, şifre veya API anahtarı yok).
6. Ağı üç kontrolle **denetleyin**: **PBC WPS**, **gizli SSID'yi ortaya çıkar** ve **Evil twin**.

Arayüz **Java + XML**; radyo motoru **libusb** üzerinde **Python 3.11** (Chaquopy). USB OTG modu root ve `wpa_supplicant` gerektirmez; isteğe bağlı telefon Wi‑Fi modu root ister ve telefonun supplicant'ını sürer. İkinci cihaz yok.

## Özellikler

| Yetenek | Ayrıntılar |
|---|---|
| 🤝 **WPA 4 yollu el sıkışma yakalama** | pcap kaydedilmeden önce yerleşik doğrulayıcı ile kontrol edilir |
| 🆔 **PMKID toplama** | Tek sahte ilişkilendirme ve ilk EAPOL'den PMKID okuma — istemci beklemeden. 2,4 GHz'de WPA2-PSK. `.hc22000` yanında `.pcap` (beacon + M1) da kaydeder |
| ☁️ **OnlineHashCrack'e yükleme** *(isteğe bağlı)* | Ücretsiz hesap e-postasını Settings'e ekleyin, onaylayın; yakalama onlinehashcrack.com'a gider, sonuç panelinizde. Şifre veya API anahtarı yok |
| 📱 **Root ile telefon Wi‑Fi'si** *(isteğe bağlı)* | Açılışta tek seçim (telefon Wi‑Fi'si veya yalnız USB OTG, Settings'ten değiştirilebilir): yönetilen tarama, PBC WPS ve PixieDust. Root'suz telefonlar etkilenmez |
| ⚡ **PixieDust motoru** | Gömülü yerel **pixiewps** (`libpixie_crack.so`) ile WPS PIN kurtarma, forward-Ralink yedeği, çevrimiçi PIN tahmini yok |
| 🔑 **Çevrimdışı WPA kırıcı** | Cihazda bir `.hc22000` dosyasını kelime listesine karşı dener: GitHub listeleri, yerleşik liste, SSID varyantları veya maske (10.000.000 adaya kadar) |
| ⚡ **WPA Cracker düğmesi** | Başarılı yakalamadan sonra **Upload to OnlineHashCrack** altında kehribar düğme; kırıcıyı dosya yüklü açar |
| 🔁 **Yakalama dönüştürücü** | `.pcap`, `.pcapng` veya `.cap` → çevrimdışı `hashcat -m 22000`; biçim baytlardan algılanır |
| 🧰 **Hash yöneticisi** | `.hc22000` birleştirme, yinelenenleri silme, ağları inceleme, küme veya CSV dışa aktarma |
| 🚀 **Hız testi** | Bu telefonda saniyedeki PBKDF2 denemesini radyoya dokunmadan ölçer |
| 📶 **PBC WPS denetimi** | Yönlendiricinin WPS düğmesine bastıktan sonra bir push-button oturumu; PSK, Copy ile kartta görünür |
| 🕵️ **Gizli SSID'yi ortaya çıkar** | Gizli ağın adını kurtaran sınırlı probe kampanyası |
| 👥 **Evil twin kontrolü** | Son taramadaki aynı adlı tüm AP'leri karşılaştırır; daha zayıf klonu veya farklı üreticiyi işaretler — hiçbir çerçeve göndermez |
| 🛰️ **Rogue AP kontrolü** | Aynı karşılaştırma tüm son tarama için, Tools'tan, salt okunur rapor |
| 🟢 **Bilinen yönlendiriciler** | 800+ WPS-zayıf yönlendirici için çevrimdışı veritabanı (Ralink / Realtek / Broadcom) |
| 📡 **Canlı istemci tablosu** | Tarama/yakalama sırasında MAC adreslerini ve sinyal gücünü izler |
| 📶 **Sinyale göre sıralı liste** | En güçlü önce; üretici ve model biliniyorsa eklenir, cihazda önbelleklenir |
| 📁 **El sıkışma depolama** | `Download/Handshake` (Android/data değil), Settings'ten değiştirilebilir |
| 📊 **Sonuçlar ve özel geçmiş** | **Handshake** / **PixieDust** sekmeleri, yalnızca yerel |
| ❌ **Dürüst hatalar + Copy log** | Her hata kırmızı X ve gerçek nedeni gösterir; **Copy log** kısa tanılama kopyalar (cihaz, adaptör, aşama, günlük; PIN/PSK maskeli) |
| 🔄 **Uygulama içi güncellemeler** | GitHub changelog kontrolü; ilerleme çubuğu ve bildirimle iç indirme; SHA-256 + sertifika doğrulaması; iç yükleyiciden tek dokunuşla kurulum |
| ❤️ **Projeyi destekle** | Tarama başlığında kalp düğmesi, Settings'te Support kartı, ilk başarıdan sonra tek seferlik bağlantı, BTC / ETH / LTC / SOL / TRX / USDT (TRC20) adresleri tek dokunuşla kopyalama — ücretli özellik yok |
| 🌍 **12 dil** | English, Français, العربية (RTL), Español, Português, Русский, 中文, Türkçe, Deutsch, Italiano, 日本語, Bahasa Indonesia |
| **Sistem yazı tipi** | Roboto (Android yazı tipi); yalnızca açık tema |

## Araçlar ve Wi‑Fi denetimi

**Tools ekranı** (adaptör gerekmez): kelime listeli WPA Cracker, yakalama dönüştürücü, hash yöneticisi, hız testi, Rogue AP kontrolü, Settings ve GitHub proje bağlantısı.

**Wi‑Fi denetimi** (bir ağı açınca):

| Kontrol | Ne yapar | Sınır |
|---|---|---|
| **PBC WPS** | Bir WPS push-button oturumu; yönlendirici PSK'yi döndürür. Önce WPS düğmesine basın | Tek deneme, sonra durur |
| **Gizli SSID'yi ortaya çıkar** | Sınırlı probe kampanyası ve yanıtları eşleştirerek adı kurtarma | Sınırlı sayı; flood yok |
| **Evil twin** | Son taramadaki aynı adlı tüm AP'leri karşılaştırır; zayıf klon veya farklı üretici işaretlenir | Salt okunur |

USB adaptörlerde **PBC WPS** tek WPS yoludur. Root'lu telefonda **telefon Wi‑Fi'si** modu **PixieDust** ekler (OneShot tarzı): telefonun supplicant'ı üzerinden iki WPS alışverişi, ardından pixiewps motoruyla çevrimdışı PIN kurtarma — çevrimiçi PIN tahmini ve deauth flood yok. Telefon Wi‑Fi'sinden gelen satırlar **PBC WPS** ve **PixieDust** sunar; yakalama, PMKID ve gizli SSID hâlâ USB adaptör ister.

## Teknik mimari

| Katman | Yığın |
|---|---|
| Arayüz | Java + XML, 12 dil |
| Motor | Python 3.11 (Chaquopy) + libusb 1.0.30 |
| Yerel | `libwpa.so` / `libwpa_ce.so` (PBKDF2 / WPA), `libpixie_crack.so` (pixiewps), yonga başına sürücüler |
| Root (isteğe bağlı) | Telefon Wi‑Fi'si: `su` + `wpa_supplicant` / `wpa_cli` + PixieDust için gömülü `tcpdump` |
| ABI | `arm64-v8a`, `armeabi-v7a` *(x86 ve emülatör yok)* |
| İmzalama | Release, v2 — sertifika SHA-256 `18fab90662b96344e4548c36bcc5eebbb7c714582af2b120b746cdbfcfabb17c` |
| Güncellemeler | Açılışta `docs/update.json` (çevrimdışı sessiz) → ilerleme çubuğu ve bildirimle iç indirme → SHA-256 + sertifika doğrulaması → iç yükleyici |

## Android desteği

| Özellik | Değer |
|---|---|
| `minSdk` | 21 — Android 5.0 (Lollipop) |
| `targetSdk` / `compileSdk` | 34 — Android 14 |
| ABI | `arm64-v8a`, `armeabi-v7a` |
| Diller | 12 |
| Tema | Yalnızca açık |
| Root | İsteğe bağlı — yalnızca telefon Wi‑Fi'si modu için; USB OTG root gerektirmez |
| İnternet izni | Yalnızca güncelleme kontrolü/indirme, kelime listeleri ve isteğe bağlı OnlineHashCrack yüklemesi için |

Android 5.0 ve üzeri USB OTG destekli telefonlarda çalışır (yüksek güçlü adaptörler güç beslemeli hub gerektirebilir); root'lu bir telefon isteğe bağlı kendi Wi‑Fi'sini kullanabilir.

## Güvenlik ve gizlilik

- **USB OTG root gerektirmez** — `wpa_supplicant` yok, ikinci cihaz yok. Root yalnızca telefon Wi‑Fi'si modunu seçerseniz istenir.
- **PBC WPS tek deneme** — yeniden deneme yok, çevrimiçi PIN tahmini yok, bilinen PIN listesi yok.
- **Telefon Wi‑Fi'sinde PixieDust (root, isteğe bağlı)** — PIN'i çevrimdışı kurtarmak ve PSK'yi okumak için telefon supplicant'ı üzerinden iki WPS alışverişi. Yalnızca telefon Wi‑Fi'si modu seçilip onay penceresi kabul edildikten sonra çalışır. WEP yok.
- **Gizli SSID'yi ortaya çıkar** — sınırlı probe kampanyası, sonra durur ve raporlar.
- **Evil twin** ve **Rogue AP** — son taramayı salt okunur inceler; hiçbir şey göndermez.
- **Yakalama sırasında isteğe bağlı deauth** — sınırlı ve hedefli, asla flood değil. Yalnızca yetkili ağlarda kullanın.
- **PMKID toplama** — tek sahte ilişkilendirme ve yanıtı okuma; istemcilere deauth yapmaz.
- **Veriler cihazda**: el sıkışmalar, PIN'ler ve şifreler uygulamanın özel deposunda; geçmişi temizlemek onları siler. **Hiçbir şey otomatik yüklenmez.** Tek çıkış yolu, sizin onayladığınız isteğe bağlı OnlineHashCrack yüklemesidir (seçilen yakalamayı girdiğiniz e-posta için onlinehashcrack.com'a gönderir); **Copy log** yalnızca maskeli tanılama kopyalar (PIN/PSK gizli).
- **Ağ çağrıları**: güncelleme kontrolü/indirme, kelime listesi kataloğu ve indirmesi, isteğe bağlı OnlineHashCrack yüklemesi.

## Nasıl çalışır

### 1. WPA 4 yollu el sıkışma yakalama
Uygulama hedef ağa ayarlanır ve istemci el sıkışmasını (M1–M4) dinler. İstemci kendiliğinden yeniden bağlanmazsa, o BSSID'de görülen istemcilere **sınırlı ve hedefli** deauth patlamaları gönderilir (en fazla 3 istemci × 3 tur, en fazla 4 patlama). pcap yalnızca doğrulayıcı kırılabilir bir çift bulursa kaydedilir.

### 2. PMKID toplama
Tek sahte ilişkilendirme ve ilk EAPOL'den PMKID okuma. AP bunu sunmazsa dürüstçe bildirilir. 2,4 GHz'de WPA2-PSK. `.hc22000` ve `.pcap` (beacon + M1) birlikte kaydedilir.

### 3. PBC WPS denetimi
Yönlendiricinin WPS düğmesine basın, uygulama adaptörü açar ve **bir oturum** başlatır. Başarı = Copy'li PSK kartı; hata = kırmızı X ve neden, yeniden deneme döngüsü yok.

### 4. Gizli SSID'yi ortaya çıkar
Gizli BSSID'ye sınırlı probe kampanyası ve yanıtları karşılaştırma; sonuç ad veya probe sayısı ve nedendir.

### 5. Evil twin kontrolü
Son taramadaki aynı adlı tüm AP'leri gruplar; daha zayıf klon veya farklı OUI işaretlenir. Salt okunur.

### 6. OnlineHashCrack'e yükleme (isteğe bağlı)
1. **Settings → OnlineHashCrack** bölümüne ücretsiz hesabınızın e-postasını yazın (şifre veya API anahtarı saklanmaz).
2. El sıkışma veya PMKID yakaladıktan sonra **Upload to OnlineHashCrack**'e dokunun ve onaylayın.
3. Dosya (`.pcap`, `.cap` veya `.pcapng`, en fazla 100 MB) onlinehashcrack.com'a yüklenir; sonuç kabul edilen, daha önce gönderilen ve reddedilen hash'leri gösterir.
4. Görev ve durumu OnlineHashCrack panelinizde görünür, bildirim hesap e-postasına gelir.

### 7. Root ile telefon Wi‑Fi'si (isteğe bağlı)
Root'lu bir telefonda ilk açılış **Use the phone's own Wi-Fi (root)** veya **USB OTG only** („Don't ask again" ile) sunar; **Settings → Phone Wi‑Fi (root)** bölümünden değiştirilebilir.

- **Tarama** — Android'in `wpa_supplicant`'ı yönetilen tarama yapar (sonuçlarda WPS bayrağı), OTG adaptörü gerekmez.
- **PBC WPS** — telefon supplicant'ı üzerinden bir push-button alışverişi.
- **PixieDust** — OneShot tarzı: özel bir supplicant (`-dd -K`) ve gömülü `tcpdump` M1–M3 yakalar, pixiewps motoru PIN'i çevrimdışı kurtarır, ardından gerçek PIN ile ikinci alışveriş Network Key'i okur. Sistem supplicant'ı durdurulur ve sonra yeniden başlatılır.
- Yakalama, PMKID ve gizli SSID hâlâ USB adaptör ister; root'suz telefonlar root istemini hiç görmez.

## Desteklenen donanım

**Bantlar** sütunu adaptörün 5/6 GHz'e ulaşıp ulaşmadığını veya 2,4 GHz ile sınırlı olup olmadığını gösterir.

| Grup | Yonga | Adaptör / varyant | Bantlar |
|---|---|---|---|
| Ralink | RT5370 | — | Yalnızca 2,4 GHz |
| Ralink | RT5372 | — | 2,4 / 5 GHz |
| Ralink | RT5572 | MIMO | 2,4 / 5 GHz |
| Ralink | RT3070 | high power | Yalnızca 2,4 GHz |
| Ralink | RT2570 | legacy | Yalnızca 2,4 GHz |
| MediaTek | MT7601U | (Ralink id) | Yalnızca 2,4 GHz |
| MediaTek | MT7610U | AC600 | 2,4 / 5 GHz |
| MediaTek | MT7612U | AC1200 | 2,4 / 5 GHz |
| MediaTek | MT7921AU | Wi-Fi 6 | 2,4 / 5 GHz |
| MediaTek | MT7925U | Wi-Fi 7 | 2,4 / 5 / 6 GHz |
| Atheros | AR9271 | AWUS036NHA | Yalnızca 2,4 GHz |
| Realtek | RTL8187 / RTL8188EUS / RTL8192FU | — | Yalnızca 2,4 GHz |
| Realtek | RTL8188FTV | — | Yalnızca 2,4 GHz |
| Realtek | RTL8192EU | DWA-131 rev. E | Yalnızca 2,4 GHz |
| Realtek | RTL8192CU / RTL8188CU / RTL8188RU *(deneysel)* | AWUS036NHR, EW-7811Un, WNA1000M | Yalnızca 2,4 GHz |
| Realtek | RTL8812AU | AWUS036ACH | 2,4 / 5 GHz |
| Realtek | RTL8814AU | AC1900 | 2,4 / 5 GHz |
| Realtek | RTL8821AU | AC600 | 2,4 / 5 GHz |
| Realtek | RTL8822BU | AC1200 | 2,4 / 5 GHz |
| Realtek | RTL8922AU | Wi-Fi 7 | 2,4 / 5 / 6 GHz |
| Realtek | RTL8811CU / RTL8822CU | — | 2,4 / 5 GHz |
| TP-Link | RTL8192EU | TL-WN821N v5/v6, TL-WN822N v4, TL-WN823N v2/v3 | Yalnızca 2,4 GHz |
| TP-Link | RTL8188EUS | TL-WN722N v2/v3 | Yalnızca 2,4 GHz |
| TP-Link | Archer T2U Plus | — | 2,4 / 5 GHz |

Yalnızca ARM — `arm64-v8a` ve `armeabi-v7a`.

## Arayüz ve güncellemeler

- **Scan** — yakındaki erişim noktaları, en güçlü sinyal önce, üretici ve modelle; başlıkta kalp düğmesi ve Telegram.
- **Ağ** — BSSID, kanal, şifreleme, WPS sürümü, istemci sayısı; ardından **Wi‑Fi audit**, **Capture WPA handshake**, **PMKID**.
- **Capture** — beş aşama, sade açıklama ve tek Start/Stop düğmesi.
- **Başarı/hata** — yol ile Open/Copy veya kırmızı X, neden ve **Copy log**.
- **Tools** — WPA Cracker, Capture converter, Hash manager, Test crack, Rogue AP check, Settings, proje bağlantısı.
- **Settings** — el sıkışma depolama, tarama süresi, OnlineHashCrack e-postası, güncellemeler, dil, adaptör sürücüsü, telefon Wi‑Fi'si (root) modu, Support kartı, „tüm ağları göster".
- **Geçmiş** — **Handshake** / **PixieDust** sekmeleri; Clear yalnızca görünen sekmeyi siler.
- **Support** — kalp düğmesi, Settings kartı, ilk başarıdan sonra tek seferlik bağlantı.

**Güncellemeler:**
1. Açılışta bağlantı varsa uygulama GitHub'dan `docs/update.json` okur (çevrimdışı sessiz).
2. Daha yeni sürüm → düşük öncelikli bildirim + iletişim kutusu: **What's new / Later / Download**.
3. **Download** APK'yi uygulama içinde indirir (ön plan hizmeti + ilerleme çubuğu + bildirim — `DownloadManager` yok), sonra SHA-256 + imza sertifikasını doğrular; herhangi bir uyuşmazlık dosyayı siler ve kurulumu engeller.
4. „Kuruluma hazır" bildirimi iç yükleyiciyi açar; dosyayı yeniden doğrular ve Install'a dokunduğunuzda sistem yükleyicisine devreder.
5. **Later** o sürümü yenisi çıkana kadar gizler; **What's new** güncellemeden sonra gömülü changelog ile çevrimdışı ve **About → Release notes** içinde çalışır.

## Dürüst sınırlar

- Listedeki bir model **ipucudur**, garanti değil — yonga ve yazılım sürümleri değişir; uygulama denemeden önce güvenlik açığı iddia etmez.
- **Çevrimiçi PIN saldırısı yok** — bilinen PIN listesi ve çevrimiçi PIN tahmini 1.1.x'te kaldırıldı. USB'de tek yol PBC WPS. Root'lu telefonda telefon Wi‑Fi'si modu PixieDust ekler: iki WPS alışverişi ve pixiewps ile çevrimdışı PIN kurtarma.
- **Kilit atlatma yok** — bir PBC denemesi, sonra durur ve raporlar.
- **PMKID** 2,4 GHz'de PMKID'yi gerçekten sunan bir WPA2-PSK ağı ister.
- **Maske sınırı** 10.000.000 aday; telefon GPU'dan yavaştır.
- **Ucuz adaptörlerin çoğu yalnızca 2,4 GHz** — 5/6 GHz yukarıdaki adaptörleri ister; desteklenmeyen kanallar sahte değil, reddedilir.
- **USB OTG root gerektirmez** — USB yolu adaptör ve gömülü sürücülerden geçer. Root ve telefonun `wpa_supplicant`'ı yalnızca root'lu bir cihazda telefon Wi‑Fi'si modunu açarsanız kullanılır; her dahili radyo monitor modunu desteklemez ve PixieDust WPS destekli bir supplicant ister.
- **Burada gerçek cihaz testi iddia edilmez** — kendi telefonunuz, adaptörünüz ve ağınızda derleyip test edin.

## SSS

<details>
<summary><strong>Bu yasal mı?</strong></summary>
Kendi ağınızı veya yazılı izniniz olan bir ağı denetlemek amaçlanan kullanımdır. Sahibi olmadığınız bir ağa saldırmak çoğu ülkede yasa dışıdır.
</details>

<details>
<summary><strong>APK neden bu kadar büyük?</strong></summary>
Python 3.11 (Chaquopy), libusb, motor, yazılımlar, yerel pixiewps ve root araçları (`tcpdump`) içerir; kurulumda çıkarılır.
</details>

<details>
<summary><strong>İnternet gerekir mi?</strong></summary>
Hayır — tarama, yakalama, PMKID, denetim ve kırıcı çevrimdışı çalışır. Yalnızca güncelleme kontrolü/indirme, kelime listeleri ve isteğe bağlı OnlineHashCrack yüklemesi ağa erişir.
</details>

<details>
<summary><strong>Şifrelerim gönderiliyor mu?</strong></summary>
Hayır. El sıkışmalar, PIN'ler ve şifreler cihazın özel uygulama deposunda kalır. Hiçbir şey otomatik yüklenmez; tek yükleme onayladığınız isteğe bağlı OnlineHashCrack yüklemesidir (seçilen yakalama dosyasını gönderir, PIN veya şifrelerinizi değil).
</details>

<details>
<summary><strong>Başka bir aracın yakalamasını kırabilir miyim?</strong></summary>
Evet. `.hc22000` dosyasını doğrudan kırıcıda açın veya `.pcap` / `.pcapng` / `.cap` içe aktarın; dönüştürücü hazırlar.
</details>

## Projeyi destekle

PixieCoreX ücretsiz ve bağımsızdır. İşinize yarıyorsa her miktar yardımcı olur — cüzdanınızdan bir adres kopyalayın:

| Coin | Adres |
|---|---|
| <img src="https://cdn.simpleicons.org/bitcoin/F7931A" width="18" height="18" alt="Bitcoin" /> **Bitcoin (BTC)** | `bc1qkcxl9wssq0ulfkapshupu6s4p9m9spyypgyudw` |
| <img src="https://cdn.simpleicons.org/ethereum/627EEA" width="18" height="18" alt="Ethereum" /> **Ethereum (ETH)** | `0x785D5A5a29FC25D7460095f8c09CEC4C6c10c8e0` |
| <img src="https://cdn.simpleicons.org/litecoin/345D9D" width="18" height="18" alt="Litecoin" /> **Litecoin (LTC)** | `ltc1qpsn499zgzu9sqap67w8l4vumjlda3mk7gnrnfc` |
| <img src="https://cdn.simpleicons.org/solana/9945FF" width="18" height="18" alt="Solana" /> **Solana (SOL)** | `8xnMikxK2SADx4ZAo46WRZ6cMZ2gdLjhegNi1PBuf1oe` |
| <img src="docs/icons/tron.png" width="18" height="18" alt="Tron" /> **Tron (TRX)** | `TXUYnmCwXAXV7HRntyKzkkrZSDRaBVTFzK` |
| <img src="https://cdn.simpleicons.org/tether/26A17B" width="18" height="18" alt="Tether" /> **USDT (TRC20)** | `TDaku4eHSeTWAGYEJWUKj3ujXuYFg5u6Ve` |

Adresler yalnızca bilgi amaçlıdır — PixieCoreX bir özelliği açmak için asla ödeme istemez. İletişim: [t.me/PixieDustapp](https://t.me/PixieDustapp)

## Kod ve lisans

Tam kaynak, derleme talimatları, sürüm notları ve imzalı APK: **https://github.com/mohadexter/PixieCoreX**

GPL-2.0 — arayüz için Java/XML, motor için Python, radyo için libusb. USB OTG root gerektirmez; root isteğe bağlıdır ve yalnızca telefon Wi‑Fi'si modu için kullanılır. Bkz. [LICENSE](LICENSE) ve [NOTICE](NOTICE).
