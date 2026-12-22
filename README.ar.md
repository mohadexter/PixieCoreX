<p align="center">
  <a href="README.md">English</a> •
  <b>العربية</b> •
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

<div dir="rtl" align="right">

# PixieCoreX — تدقيق أمان Wi‑Fi والتقاط المصافحات من Android

<p align="center">
  <a href="https://github.com/mohadexter/PixieCoreX/releases/tag/v1.1.2">
    <img src="https://img.shields.io/badge/Release-1.1.2-blue" alt="Release 1.1.2">
  </a>
  <img src="https://img.shields.io/badge/Platform-Android-green?logo=android" alt="Android">
  <img src="https://img.shields.io/badge/License-GPL--2.0-blue" alt="GPL-2.0">
</p>

<p align="center">
  <a href="ARTICLE.md">📄 المقال التقني (EN)</a> •
  <a href="README-BUILD.md">🔧 دليل البناء (AR)</a> •
  <a href="https://t.me/PixieDustapp">💬 Telegram</a>
</p>

**امسح، التقط، اكسر، ودقّق شبكات Wi‑Fi من هاتف Android عبر USB OTG — بلا حاجة إلى root، مع وضع اختياري لراديو الهاتف في الأجهزة المروتة.**

## تحميل الـ APK 📥

**[PixieCoreX 1.1.2 — releases/tag/v1.1.2](https://github.com/mohadexter/PixieCoreX/releases/tag/v1.1.2)**

- الملف: `PixieCoreX-1.1.2.apk` — 33,445,608 بايت
- SHA-256: `1ad7aaee3123236189963f419b27bb75d0d9322693981eb3ac8db1343dca69fb`
- الحزمة: `ma.pixiedust.app` — يُثبَّت فوق 1.1.1 ويحافظ على الإعدادات والسجل

## الجديد في 1.1.2

**جديد**
- **رفع OnlineHashCrack** — أرسل مصافحة أو PMKID ملتقطاً مباشرة من التطبيق: أضف بريد حسابك المجاني مرة واحدة في Settings وأكّد، والنتيجة تظهر في لوحة OnlineHashCrack. بلا كلمة سر ولا API key.
- **Phone Wi-Fi مع root** *(اختياري)* — الهاتف المروت يستعمل راديو Wi‑Fi الخاص به: اختر مرة واحدة عند الإطلاق راديو الهاتف (root) أو USB OTG، مع تشغيل Wi‑Fi تلقائياً عند الحاجة. يمكن التغيير من Settings. الهواتف غير المروتة غير معنية.
- **التحديثات داخل التطبيق** — التنزيل داخل PixieCoreX بشريط تقدّم وإشعار تقدّم، ثم التحقق (SHA-256 + شهادة التوقيع)، والتثبيت من المثبّت الداخلي — لا شيء يُجدول في تطبيق التنزيلات.
- **دعم المشروع** — زر القلب بجانب Telegram في شاشة المسح، بطاقة Support في Settings، رابط دعم مرة واحدة بعد أول نتيجة ناجحة، وإضافة USDT (TRC20) إلى عناوين التبرع. لا توجد أي ميزة مقفلة وراء الدفع.

**تحسينات**
- **Copy log** — بعد أي فشل، ينسخ تشخيصاً مختصراً (الجهاز، المحوّل، المرحلة، آخر السجل؛ PIN/PSK مخفيين) للصقه في دردشة الدعم.
- **زر WPA Cracker** — صار بلون amber وتحت **Upload to OnlineHashCrack** مباشرة عند التقاط مصافحة أو PMKID.
- **PixieDust أسرع** — محرك pixiewps الأصلي المدمج (`libpixie_crack.so`)، مع fallback forward-Ralink.
- **التقاط PMKID** — الحصاد يحفظ أيضاً ملف `.pcap` بجانب `.hc22000`.

**إصلاحات**
- **تشغيل محوّلات USB على Android** — إعادة محاولات MT7601U وRTL8812AU مع أجهزة Android الأحدث.
- **مسح القنوات** — توقف قفزات القنوات لم يعد يقطع المسح.
- **جلسات WPS** — معالجة وإغلاق أنظف للجلسات.
- **معالجة USB والتشخيص** — تقارير أوضح عن الأعطال والتعافي.

## وصف مختصر

**PixieCoreX** ورشة عمل Android لاختبار أمان Wi‑Fi. يعمل عبر محوّل **USB OTG** بلا root، وفي الهاتف المروت يمكنه اختيارياً استخدام **راديو الهاتف نفسه**:

1. **امسح** نقاط الوصول القريبة واختر الهدف.
2. **التقط** مصافحة WPA رباعية الاتجاهات، أو **احصد PMKID** دون انتظار عميل.
3. **حوّل** الالتقاط إلى صيغة `hashcat` (`.hc22000`).
4. **اكسر** الملف محلياً على الهاتف بقائمة كلمات، القائمة المدمجة، تخمينات من SSID، أو mask.
5. **ارفع** المصافحة أو PMKID إلى **OnlineHashCrack** (اختياري، بلا كلمة سر ولا API key).
6. **دقّق** الشبكة بثلاث خطوات: **PBC WPS**، **كشف SSID المخفي**، و**Evil twin**.

الواجهة **Java + XML**؛ محرك الراديو **Python 3.11** (Chaquopy) فوق **libusb**. وضع USB OTG بلا root وبلا `wpa_supplicant`؛ وضع Phone Wi-Fi الاختياري يتطلب root ويقود supplicant الهاتف. بلا حاسوب ثانٍ.

## المميزات

| القدرة | التفاصيل |
|---|---|
| 🤝 **التقاط مصافحة WPA 4-way** | يتحقق منها المدقق المدمج قبل حفظ أي pcap |
| 🆔 **حصاد PMKID** | ربط واحد مُصنَّع وقراءة PMKID من أول رسالة EAPOL — دون انتظار عميل. WPA2-PSK على 2.4 GHz. ويحفظ `.pcap` (beacon + M1) بجانب `.hc22000` |
| ☁️ **رفع OnlineHashCrack** *(اختياري)* | أضف بريد حسابك المجاني في Settings، أكّد، ويُرفع الالتقاط إلى onlinehashcrack.com؛ النتيجة في لوحتك. بلا كلمة سر ولا API key |
| 📱 **Phone Wi-Fi مع root** *(اختياري)* | اختيار مرة واحدة عند الإطلاق (راديو الهاتف أو USB OTG فقط، قابل للتغيير في Settings): مسح مُدار، PBC WPS، وPixieDust عبر راديو الهاتف. الهواتف غير المروتة غير معنية |
| ⚡ **محرك PixieDust** | استرجاع WPS PIN بمحرك **pixiewps** الأصلي المدمج (`libpixie_crack.so`) مع fallback forward-Ralink، وبلا تخمين PIN عبر الشبكة |
| 🔑 **كاسر WPA محلي** | `.hc22000` ضد قائمة كلمات على الجهاز: قوائم GitHub، قائمة مدمجة، تخمينات من SSID، أو mask (حتى 10,000,000 مرشح) |
| ⚡ **زر WPA Cracker** | بعد التقاط ناجح يظهر زر amber تحت **Upload to OnlineHashCrack** ويفتح الكاسر بالملف محمّلاً |
| 🔁 **محوّل الالتقاط** | `.pcap` أو `.pcapng` أو `.cap` إلى `hashcat -m 22000` محلياً؛ الصيغة تُكتشف من البايتات |
| 🧰 **مدير الـ hash** | دمج ملفات `.hc22000`، حذف المكرر، عرض الشبكات، تصدير المجموعة أو CSV |
| 🚀 **اختبار السرعة** | قياس PBKDF2 في الثانية على هذا الهاتف دون لمس الراديو |
| 📶 **تدقيق PBC WPS** | جلسة push-button واحدة بعد ضغط زر WPS في الراوتر؛ PSK تظهر في بطاقة مع Copy |
| 🕵️ **كشف SSID المخفي** | حملة probe محدودة تسترجع اسم الشبكة المخفية |
| 👥 **فحص Evil twin** | يقارن كل AP بنفس الاسم في آخر مسح، ويعلّم نسخة أضعف أو شركة مختلفة — بلا إرسال أي إطار |
| 🛰️ **فحص Rogue AP** | نفس المقارنة على كل آخر مسح، من Tools، تقرير قراءة فقط |
| 🟢 **تمييز الراوترات المعروفة** | قاعدة محلية لأكثر من 800 راوتر ضعيف WPS (Ralink / Realtek / Broadcom) |
| 📡 **جدول العملاء المباشر** | تتبّع عناوين MAC وقوة الإشارة أثناء المسح/الالتقاط |
| 📶 **قائمة مرتبة بالإشارة** | الأقوى أولاً، مع الشركة والموديل عند المعرفة، مخزّنة على الجهاز |
| 📁 **تخزين المصافحات** | في `Download/Handshake` (وليس `Android/data`)، قابل للتغيير في Settings |
| 📊 **النتائج والسجل الخاص** | تبويبان **Handshake** / **PixieDust**، محليان فقط |
| ❌ **أخطاء صريحة + Copy log** | كل فشل يظهر X حمراء والسبب الحقيقي؛ **Copy log** ينسخ تشخيصاً مختصراً (الجهاز، المحوّل، المرحلة، آخر السجل؛ PIN/PSK مخفيين) |
| 🔄 **تحديثات داخل التطبيق** | فحص changelog من GitHub؛ تنزيل داخلي بشريط تقدّم وإشعار؛ تحقق SHA-256 + شهادة؛ تثبيت بلمسة من المثبّت الداخلي |
| ❤️ **دعم المشروع** | زر القلب في رأس المسح، بطاقة Support في Settings، رابط دعم مرة واحدة بعد أول نجاح، وعناوين BTC / ETH / LTC / SOL / TRX / USDT (TRC20) مع نسخ بلمسة — بلا قفل أي ميزة وراء الدفع |
| 🌍 **12 لغة** | English, Français, العربية (RTL), Español, Português, Русский, 中文, Türkçe, Deutsch, Italiano, 日本語, Bahasa Indonesia |
| **خط النظام** | Roboto (خط Android)؛ سمة فاتحة فقط |

## الأدوات وتدقيق Wi‑Fi

**شاشة Tools** (لا تحتاج المحوّل): WPA Cracker عبر قائمة كلمات، محوّل الالتقاط، مدير الـ hash، اختبار السرعة، فحص Rogue AP، Settings، ورابط المشروع على GitHub.

**تدقيق Wi‑Fi** عند فتح شبكة:

| الفحص | ما يفعله | الحدّ |
|---|---|---|
| **PBC WPS** | جلسة WPS push-button واحدة؛ الراوتر يعيد PSK. اضغط زر WPS أولاً | محاولة واحدة ثم يتوقف |
| **كشف SSID المخفي** | حملة probe محدودة ومطابقة الردود لاسترجاع الاسم | عدد محدود؛ بلا flood |
| **Evil twin** | مقارنة كل AP بنفس الاسم في آخر مسح؛ نسخة أضعف أو شركة مختلفة تُعلَّم | قراءة فقط |

في محوّلات USB، **PBC WPS** هو مسار WPS الوحيد. في الهاتف المروت، وضع **Phone Wi-Fi** يضيف **PixieDust** (OneShot-style): تبادلا WPS عبر supplicant الهاتف ثم استرجاع PIN أوفلاين بمحرك pixiewps — بلا تخمين PIN أونلاين وبلا deauth flood. الصفوف القادمة من راديو الهاتف تعرض **PBC WPS** و**PixieDust**؛ الالتقاط وPMKID وكشف SSID المخفي تحتاج محوّل USB.

## البنية التقنية

| الطبقة | التقنية |
|---|---|
| الواجهة | Java + XML، 12 لغة |
| المحرك | Python 3.11 (Chaquopy) + libusb 1.0.30 |
| Native | `libwpa.so` / `libwpa_ce.so` (PBKDF2 / WPA)، `libpixie_crack.so` (pixiewps)، تعريفات الشرائح |
| Root (اختياري) | Phone Wi-Fi: `su` + `wpa_supplicant` / `wpa_cli` + `tcpdump` المدمج لـ PixieDust |
| المعماريات | `arm64-v8a`، `armeabi-v7a` *(بلا x86 ولا محاكي)* |
| التوقيع | Release، v2 — SHA-256 للشهادة `18fab90662b96344e4548c36bcc5eebbb7c714582af2b120b746cdbfcfabb17c` |
| التحديثات | `docs/update.json` عند الإطلاق (صامت أوفلاين) ← تنزيل داخلي بشريط تقدّم وإشعار ← تحقق SHA-256 + شهادة ← مثبّت داخلي |

## دعم Android

| الخاصية | القيمة |
|---|---|
| `minSdk` | 21 — Android 5.0 (Lollipop) |
| `targetSdk` / `compileSdk` | 34 — Android 14 |
| المعماريات | `arm64-v8a`، `armeabi-v7a` |
| اللغات | 12 |
| السمة | فاتحة فقط |
| Root | اختياري — فقط لوضع Phone Wi-Fi؛ USB OTG بلا root |
| إذن الإنترنت | فقط لفحص/تنزيل التحديث، قوائم الكلمات، ورفع OnlineHashCrack الاختياري |

يعمل على Android 5.0 فأحدث مع دعم USB OTG (المحوّلات عالية القدرة قد تحتاج hub مزوّداً بالطاقة)؛ والهاتف المروت يمكنه اختيارياً استخدام Wi‑Fi الخاص به.

## الأمان والخصوصية

- **USB OTG بلا root** — بلا `wpa_supplicant` وبلا حاسوب ثانٍ. Root يُطلب فقط إذا اخترت وضع Phone Wi-Fi.
- **PBC WPS محاولة واحدة** — بلا إعادة محاولة، بلا تخمين PIN أونلاين، بلا قائمة PIN.
- **PixieDust على راديو الهاتف (root، اختياري)** — تبادلا WPS عبر supplicant الهاتف لاسترجاع PIN أوفلاين وقراءة PSK. لا يعمل إلا بعد اختيار وضع Phone Wi-Fi وقبول نافذة الموافقة. بلا WEP.
- **كشف SSID المخفي** — حملة probe محدودة ثم يتوقف ويبلّغ بالنتيجة.
- **Evil twin** و**Rogue AP** — قراءة فقط من آخر مسح؛ بلا إرسال.
- **deauth اختياري أثناء الالتقاط** — محدود وموجّه، وليس flood. استعمله فقط على شبكات مصرّح لك بها.
- **حصاد PMKID** — ربط واحد مُصنَّع وقراءة الرد؛ لا deauth للعملاء.
- **البيانات على الجهاز**: المصافحات وPINs وكلمات السر في تخزين خاص بالتطبيق؛ حذف السجل يمسحها. **لا شيء يُرفع تلقائياً.** الطريق الوحيد للخروج هو رفع OnlineHashCrack الاختياري الذي تؤكده بنفسك (يرسل الالتقاط المختار إلى onlinehashcrack.com للبريد الذي أدخلته)؛ **Copy log** ينسخ فقط تشخيصاً مخفياً (PIN/PSK).
- **نداءات الشبكة** فقط: فحص/تنزيل التحديث عند اختيارك، فهرس وتنزيل قوائم الكلمات، ورفع OnlineHashCrack الاختياري.

## كيف يعمل

### 1. التقاط مصافحة WPA 4-way
يضبط التطبيق على الشبكة الهدف ويستمع لمصافحة عميل (M1–M4). إذا لم يعد الاتصال عميل تلقائياً، تُرسل دفعات deauth **محدودة وموجّهة** للعملاء الذين شوهدوا على نفس BSSID (حتى 3 عملاء × 3 جولات، 4 دفعات كحد أقصى). يُحفظ الـ pcap **فقط** إذا وجد المدقق زوجاً قابلاً للكسر.

### 2. حصاد PMKID
ربط واحد مُصنَّع وقراءة PMKID من أول EAPOL. إن لم يُظهرها الراوتر يُبلَّغ بصراحة. WPA2-PSK على 2.4 GHz. يُحفظ `.hc22000` و`.pcap` (beacon + M1) معاً.

### 3. تدقيق PBC WPS
اضغط زر WPS في الراوتر، يفتح التطبيق المحوّل ويبدأ **جلسة واحدة**. النجاح = بطاقة PSK مع Copy؛ الفشل = X حمراء مع السبب، بلا إعادة محاولة.

### 4. كشف SSID المخفي
حملة probe محدودة إلى BSSID المخفي ومقارنة الردود؛ النتيجة الاسم أو عدد المحاولات والسبب.

### 5. فحص Evil twin
تجميع كل AP بنفس الاسم في آخر مسح؛ نسخة أضعف أو OUI مختلف يُعلَّم. قراءة فقط.

### 6. رفع OnlineHashCrack (اختياري)
1. في **Settings → OnlineHashCrack** اكتب بريد حسابك المجاني (بلا كلمة سر ولا API key).
2. بعد التقاط مصافحة أو PMKID اضغط **Upload to OnlineHashCrack** وأكّد.
3. يُرفع الملف (`.pcap`، `.cap`، `.pcapng`، حتى 100 MB) إلى onlinehashcrack.com؛ النتيجة تبيّن المقبول والمرسل سابقاً والمرفوض.
4. المهمة وحالتها في لوحة OnlineHashCrack، والإشعار على بريد الحساب.

### 7. Phone Wi-Fi مع root (اختياري)
في الهاتف المروت، أول إطلاق يعرض **Use the phone's own Wi-Fi (root)** أو **USB OTG only** (مع "Don't ask again")؛ يمكن التغيير من **Settings → Phone Wi-Fi (root)**.

- **المسح** — `wpa_supplicant` الخاص بـ Android يقوم بمسح مُدار (النتائج تحمل علم WPS) بلا OTG.
- **PBC WPS** — تبادل push-button واحد عبر supplicant الهاتف.
- **PixieDust** — OneShot-style: supplicant خاص (`-dd -K`) و`tcpdump` المدمج يلتقطان M1–M3، محرك pixiewps يسترجع PIN أوفلاين، ثم تبادل ثانٍ بالـ PIN الحقيقي يقرأ Network Key. يُوقف supplicant النظام مؤقتاً ثم يعاد.
- الالتقاط وPMKID وكشف SSID المخفي تحتاج USB؛ الهواتف غير المروتة لا ترى طلب root أبداً.

## العتاد المدعوم

**Bands** يوضح إن كان المحوّل يصل إلى 5/6 GHz أم 2.4 GHz فقط.

| المجموعة | الشريحة | المحوّل / النسخة | النطاقات |
|---|---|---|---|
| Ralink | RT5370 | — | 2.4 GHz فقط |
| Ralink | RT5372 | — | 2.4 / 5 GHz |
| Ralink | RT5572 | MIMO | 2.4 / 5 GHz |
| Ralink | RT3070 | high power | 2.4 GHz فقط |
| Ralink | RT2570 | legacy | 2.4 GHz فقط |
| MediaTek | MT7601U | (Ralink id) | 2.4 GHz فقط |
| MediaTek | MT7610U | AC600 | 2.4 / 5 GHz |
| MediaTek | MT7612U | AC1200 | 2.4 / 5 GHz |
| MediaTek | MT7921AU | Wi-Fi 6 | 2.4 / 5 GHz |
| MediaTek | MT7925U | Wi-Fi 7 | 2.4 / 5 / 6 GHz |
| Atheros | AR9271 | AWUS036NHA | 2.4 GHz فقط |
| Realtek | RTL8187 / RTL8188EUS / RTL8192FU | — | 2.4 GHz فقط |
| Realtek | RTL8188FTV | — | 2.4 GHz فقط |
| Realtek | RTL8192EU | DWA-131 rev. E | 2.4 GHz فقط |
| Realtek | RTL8192CU / RTL8188CU / RTL8188RU *(تجريبي)* | AWUS036NHR, EW-7811Un, WNA1000M | 2.4 GHz فقط |
| Realtek | RTL8812AU | AWUS036ACH | 2.4 / 5 GHz |
| Realtek | RTL8814AU | AC1900 | 2.4 / 5 GHz |
| Realtek | RTL8821AU | AC600 | 2.4 / 5 GHz |
| Realtek | RTL8822BU | AC1200 | 2.4 / 5 GHz |
| Realtek | RTL8922AU | Wi-Fi 7 | 2.4 / 5 / 6 GHz |
| Realtek | RTL8811CU / RTL8822CU | — | 2.4 / 5 GHz |
| TP-Link | RTL8192EU | TL-WN821N v5/v6, TL-WN822N v4, TL-WN823N v2/v3 | 2.4 GHz فقط |
| TP-Link | RTL8188EUS | TL-WN722N v2/v3 | 2.4 GHz فقط |
| TP-Link | Archer T2U Plus | — | 2.4 / 5 GHz |

ARM فقط — `arm64-v8a` و`armeabi-v7a`.

## الواجهة والتحديثات

- **Scan** — نقاط وصول قريبة، الأقوى أولاً، مع الشركة والموديل؛ زر القلب وTelegram في الرأس.
- **شبكة** — بطاقة فيها BSSID، القناة، التشفير، إصدار WPS، عدد العملاء، ثم **Wi‑Fi audit**، **Capture WPA handshake**، **PMKID**.
- **Capture** — خمس مراحل مع شرح مبسّط وزر Start/Stop واحد.
- **نجاح/فشل** — المسار مع Open/Copy أو X حمراء والسبب مع **Copy log**.
- **Tools** — WPA Cracker، Capture converter، Hash manager، Test crack، Rogue AP check، Settings، رابط المشروع.
- **Settings** — تخزين المصافحات، مدة المسح، بريد OnlineHashCrack، التحديثات، اللغة، تعريف المحوّل، وضع Phone Wi-Fi (root)، بطاقة Support، «إظهار كل الشبكات».
- **السجل** — تبويبان **Handshake** / **PixieDust**؛ Clear يمسح التبويب الظاهر فقط.
- **Support** — زر القلب، بطاقة في Settings، رابط مرة واحدة بعد أول نجاح.

**التحديثات:**
1. عند الإطلاق ومع الاتصال يُقرأ `docs/update.json` من GitHub (صامت أوفلاين).
2. إصدار أحدث ← إشعار منخفض الأهمية + نافذة: **What's new / Later / Download**.
3. **Download** ينزّل الـ APK داخل التطبيق (خدمة أمامية + شريط تقدّم + إشعار تقدّم — بلا `DownloadManager`)، ثم يتحقق من SHA-256 + شهادة التوقيع؛ أي اختلاف يحذف الملف ويمنع التثبيت.
4. إشعار «جاهز للتثبيت» يفتح المثبّت الداخلي الذي يعيد التحقق ويسلّم لمثبّت النظام عند ضغط Install.
5. **Later** يخفي الإصدار حتى يظهر أحدث؛ **What's new** يعمل أوفلاين بعد التحديث من changelog المدمج، ومن **About → Release notes**.

## حدود صريحة

- الموديل في اللائحة **تلميح** لا وعد — الشرائح والـ firmware تختلف، والتطبيق لا يدّعي الثغرة قبل المحاولة.
- **بلا هجوم PIN أونلاين** — أُزيلت قائمة PIN والتخمين الأونلاين في 1.1.x. على USB، PBC WPS هو المسار الوحيد. على هاتف مروت، وضع Phone Wi-Fi يضيف PixieDust: تبادلا WPS ثم استرجاع PIN أوفلاين بمحرك pixiewps.
- **بلا تجاوز lockout** — محاولة PBC واحدة ثم يتوقف ويبلّغ.
- **PMKID** يحتاج WPA2-PSK على 2.4 GHz يُظهر PMKID.
- **mask** مسقوف بـ 10,000,000 مرشح؛ الهاتف أبطأ من GPU.
- **2.4 GHz فقط** في معظم المحوّلات الرخيصة؛ 5/6 GHz تحتاج المحوّلات أعلاه؛ القنوات غير المدعومة تُرفض بصراحة.
- **USB OTG بلا root** — مسار USB عبر المحوّل والتعريفات المدمجة. Root و`wpa_supplicant` يُستعملان فقط عند اختيار Phone Wi-Fi في هاتف مروت؛ ليست كل الراديوهات الداخلية تدعم monitor mode، وPixieDust يحتاج supplicant فيه دعم WPS.
- **لا اختبار على جهاز حقيقي مذكور هنا** — ابنِه وجرّبه على هاتفك ومحوّلك وشبكتك.

## أسئلة شائعة

<details>
<summary><strong>هل هذا قانوني؟</strong></summary>
تدقيق شبكتك أو شبكة لديك إذن كتابي باختبارها هو الاستعمال المقصود. مهاجمة شبكة لا تملكها غير قانونية في معظم الدول.
</details>

<details>
<summary><strong>لماذا الـ APK كبير؟</strong></summary>
يضم Python 3.11 (Chaquopy)، libusb، المحرك، firmware، pixiewps الأصلي، وأدوات root (`tcpdump`)، تُستخرج عند التثبيت.
</details>

<details>
<summary><strong>هل يحتاج إنترنت؟</strong></summary>
لا — المسح والالتقاط وPMKID والتدقيق والكاسر تعمل أوفلاين. فقط فحص/تنزيل التحديث، قوائم الكلمات، ورفع OnlineHashCrack الاختياري تلمس الشبكة.
</details>

<details>
<summary><strong>هل يرسل كلمات السر؟</strong></summary>
لا. المصافحات وPINs وكلمات السر تبقى في التخزين الخاص على الجهاز. لا شيء يُرفع تلقائياً؛ الرفع الوحيد هو OnlineHashCrack الاختياري الذي تؤكده بنفسك (يرسل ملف الالتقاط المختار، لا PINs ولا كلمات السر، إلى onlinehashcrack.com).
</details>

<details>
<summary><strong>هل أستطيع كسر التقاط من أداة أخرى؟</strong></summary>
نعم. افتح `.hc22000` مباشرة في الكاسر، أو استورد `.pcap` / `.pcapng` / `.cap` ودع المحوّل يجهّزه.
</details>

## دعم المشروع

PixieCoreX مجاني ومستقل. إذا أفادك، أي مبلغ يساعد — انسخ عنواناً من محفظتك:

| العملة | العنوان |
|---|---|
| <img src="https://cdn.simpleicons.org/bitcoin/F7931A" width="18" height="18" alt="Bitcoin" /> **Bitcoin (BTC)** | `bc1qkcxl9wssq0ulfkapshupu6s4p9m9spyypgyudw` |
| <img src="https://cdn.simpleicons.org/ethereum/627EEA" width="18" height="18" alt="Ethereum" /> **Ethereum (ETH)** | `0x785D5A5a29FC25D7460095f8c09CEC4C6c10c8e0` |
| <img src="https://cdn.simpleicons.org/litecoin/345D9D" width="18" height="18" alt="Litecoin" /> **Litecoin (LTC)** | `ltc1qpsn499zgzu9sqap67w8l4vumjlda3mk7gnrnfc` |
| <img src="https://cdn.simpleicons.org/solana/9945FF" width="18" height="18" alt="Solana" /> **Solana (SOL)** | `8xnMikxK2SADx4ZAo46WRZ6cMZ2gdLjhegNi1PBuf1oe` |
| <img src="docs/icons/tron.png" width="18" height="18" alt="Tron" /> **Tron (TRX)** | `TXUYnmCwXAXV7HRntyKzkkrZSDRaBVTFzK` |
| <img src="https://cdn.simpleicons.org/tether/26A17B" width="18" height="18" alt="Tether" /> **USDT (TRC20)** | `TDaku4eHSeTWAGYEJWUKj3ujXuYFg5u6Ve` |

العناوين للمعلومة فقط — PixieCoreX لا يطلب أبداً الدفع لفتح أي ميزة. للتواصل: [t.me/PixieDustapp](https://t.me/PixieDustapp)

## الكود والرخصة

الكود الكامل، تعليمات البناء، ملاحظات الإصدار، والـ APK الموقّع: **https://github.com/mohadexter/PixieCoreX**

GPL-2.0 — Java/XML للواجهة، Python للمحرك، libusb للراديو. USB OTG بلا root؛ root اختياري فقط لوضع Phone Wi-Fi. راجع [LICENSE](LICENSE) و[NOTICE](NOTICE).

</div>
