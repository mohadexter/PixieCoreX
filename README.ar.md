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

# PixieCoreX — افحص أمان الواي فاي والتقط الهاندشيك من الأندرويد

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

**امسح، التقط، اكسر، وافحص شبكات الواي فاي من هاتف أندرويد عبر USB OTG — بلا root، مع خيار استعمال واي فاي الهاتف نفسه في الأجهزة المروتة.**

## تحميل الـ APK 📥

**[PixieCoreX 1.1.2 — releases/tag/v1.1.2](https://github.com/mohadexter/PixieCoreX/releases/tag/v1.1.2)**

- الملف: `PixieCoreX-1.1.2.apk` — 33,445,608 بايت
- SHA-256: `1ad7aaee3123236189963f419b27bb75d0d9322693981eb3ac8db1343dca69fb`
- الحزمة: `ma.pixiedust.app` — يتثبّت فوق 1.1.1 ويحافظ على الإعدادات والسجل

## الجديد في 1.1.2

**جديد**
- **رفع إلى OnlineHashCrack** — صيفط الهاندشيك ولا الـ PMKID اللي التقطت مباشرة من التطبيق: زيد بريد حسابك المجاني مرة وحدة في Settings، أكّد، والنتيجة كتبان في لوحة OnlineHashCrack. بلا كلمة سر وبلا مفتاح API.
- **واي فاي الهاتف مع root** *(اختياري)* — الهاتف المروت يقدر يستعمل الواي فاي الخاص به: عند أول فتح تختار بين واي فاي الهاتف (root) ولا USB OTG فقط، والواي فاي كيتشعل تلقائياً إلا احتاج. تقدر تبدّل الاختيار من Settings. الهواتف غير المروتة ما يتغير ليها والو.
- **تحديثات من داخل التطبيق** — التحديث كيتحمّل داخل PixieCoreX مع شريط تقدّم وإشعار، ومن بعد كيتحقّق منو (SHA-256 + شهادة التوقيع) وكيتثبّت من المثبّت الداخلي — ما كاين حتى شي حاجة كتمشي لتطبيق التنزيلات.
- **دعم المشروع** — زر القلب حدا Telegram في شاشة المسح، بطاقة Support في Settings، رابط دعم مرة وحدة بعد أول نتيجة ناجحة، وUSDT (TRC20) تزادت لعناوين التبرع. حتى شي ميزة ما مقفولة وراء الدفع.

**تحسينات**
- **Copy log** — بعد أي فشل، زر واحد كينسخ تشخيص قصير (الجهاز، المحوّل، المرحلة، آخر السجل؛ PIN/PSK مخفيين) باش تلصقو في دردشة الدعم.
- **زر WPA Cracker** — ولّى لونو amber وكيجي مباشرة تحت **Upload to OnlineHashCrack** ملي كتلتقط هاندشيك ولا PMKID.
- **PixieDust أسرع** — محرك pixiewps الأصلي المدمج (`libpixie_crack.so`)، مع fallback forward-Ralink.
- **التقاط PMKID** — الحصاد كيحفظ أيضاً ملف `.pcap` حدا `.hc22000`.

**إصلاحات**
- **تشغيل محوّلات USB على أندرويد** — إعادة محاولات MT7601U وRTL8812AU مع أجهزة أندرويد الجديدة.
- **مسح القنوات** — قفزة القناة اللي كتوقف ما بقاتش كتقطع المسح.
- **جلسات WPS** — معالجة وإغلاق أنظف للجلسات.
- **USB والتشخيص** — تقارير أوضح على الأعطال والتعافي.

## وصف مختصر

**PixieCoreX** هو تطبيق أندرويد لفحص أمان الواي فاي. كيخدم مع محوّل **USB OTG** بلا root، وفي الهاتف المروت يقدر اختيارياً يستعمل **واي فاي الهاتف نفسه**:

1. **امسح** نقاط الاتصال القريبة واختار الهدف.
2. **التقط** هاندشيك WPA الرباعي، ولا **اجمع PMKID** بلا ما تستنى شي عميل.
3. **حوّل** الالتقاط لصيغة `hashcat` (`.hc22000`).
4. **اكسر** الملف محلياً في الهاتف بقائمة كلمات، القائمة المدمجة، تخمينات من SSID، ولا mask.
5. **ارفع** الهاندشيك ولا PMKID لـ **OnlineHashCrack** (اختياري، بلا كلمة سر وبلا مفتاح API).
6. **افحص** الشبكة بثلاث خطوات: **PBC WPS**، **كشف SSID المخفي**، و**Evil twin**.

الواجهة بـ **Java + XML**، ومحرك الراديو **Python 3.11** (Chaquopy) فوق **libusb**. وضع USB OTG ما كيحتاجش root وما كيمسّش `wpa_supplicant`؛ وضع واي فاي الهاتف الاختياري كيحتاج root وكيسوق supplicant الهاتف. بلا حاسوب ثاني.

## المميزات

| القدرة | التفاصيل |
|---|---|
| 🤝 **التقاط هاندشيك WPA 4-way** | المدقق المدمج كيتحقق منو قبل ما يتحفظ أي pcap |
| 🆔 **جمع PMKID** | اتصال مصنوع مرة وحدة وقراءة PMKID من أول رسالة EAPOL — بلا انتظار العميل. WPA2-PSK على 2.4 GHz. وكيحفظ أيضاً `.pcap` (beacon + M1) حدا `.hc22000` |
| ☁️ **رفع إلى OnlineHashCrack** *(اختياري)* | زيد بريد حسابك المجاني في Settings، أكّد، والالتقاط كيتبعث لـ onlinehashcrack.com؛ النتيجة كتبان في اللوحة ديالك. بلا كلمة سر وبلا مفتاح API |
| 📱 **واي فاي الهاتف مع root** *(اختياري)* | اختيار مرة وحدة عند الفتح (واي فاي الهاتف ولا USB OTG فقط، قابل للتغيير في Settings): مسح مُدار، PBC WPS، وPixieDust عبر واي فاي الهاتف. الهواتف غير المروتة ما معنيّةش |
| ⚡ **محرك PixieDust** | استرجاع WPS PIN بمحرك **pixiewps** الأصلي المدمج (`libpixie_crack.so`) مع fallback forward-Ralink، وبلا تخمين PIN عبر الإنترنت |
| 🔑 **كاسر WPA محلي** | `.hc22000` ضد قائمة كلمات في الجهاز: قوائم GitHub، القائمة المدمجة، تخمينات من SSID، ولا mask (حتى 10,000,000 مرشح) |
| ⚡ **زر WPA Cracker** | بعد التقاط ناجح، زر amber تحت **Upload to OnlineHashCrack** كيحل الكاسر والملف محمّل |
| 🔁 **محوّل الالتقاطات** | `.pcap`، `.pcapng`، ولا `.cap` → `hashcat -m 22000` محلياً؛ الصيغة كتتعرف من البايتات |
| 🧰 **مدير الـ hash** | دمج ملفات `.hc22000`، حذف المكرر، عرض الشبكات، تصدير المجموعة ولا CSV |
| 🚀 **اختبار السرعة** | قياس PBKDF2 في الثانية على هاد الهاتف بلا ما يمسّ الراديو |
| 📶 **فحص PBC WPS** | جلسة push-button واحدة بعد ما تضغط زر WPS في الراوتر؛ PSK كتبان في بطاقة مع Copy |
| 🕵️ **كشف SSID المخفي** | حملة probe محدودة كترجّع اسم الشبكة المخفية |
| 👥 **فحص Evil twin** | كيقارن كل AP بنفس الاسم في آخر مسح وكيعلّم النسخة الأضعف ولا الشركة المختلفة — بلا ما يصيفط أي إطار |
| 🛰️ **فحص Rogue AP** | نفس المقارنة على كل آخر مسح، من Tools، تقرير قراءة فقط |
| 🟢 **الراوترات المعروفة** | قاعدة محلية فيها أكثر من 800 راوتر ضعيف في WPS (Ralink / Realtek / Broadcom) |
| 📡 **جدول العملاء المباشر** | تتبّع عناوين MAC وقوة الإشارة أثناء المسح/الالتقاط |
| 📶 **قائمة مرتّبة بالإشارة** | الأقوى أولاً، مع الشركة والموديل إلا كانو معروفين، مخزّنة في الجهاز |
| 📁 **تخزين الهاندشيك** | في `Download/Handshake` (ماشي `Android/data`)، قابل للتغيير في Settings |
| 📊 **النتائج والسجل الخاص** | جوج تابات **Handshake** / **PixieDust**، محليين فقط |
| ❌ **أخطاء واضحة + Copy log** | كل فشل كيبيّن X حمراء والسبب الحقيقي؛ **Copy log** كينسخ تشخيص قصير (الجهاز، المحوّل، المرحلة، السجل؛ PIN/PSK مخفيين) |
| 🔄 **تحديثات داخل التطبيق** | فحص changelog من GitHub؛ تحميل داخلي بشريط تقدّم وإشعار؛ تحقق SHA-256 + شهادة؛ تثبيت بضغطة من المثبّت الداخلي |
| ❤️ **دعم المشروع** | زر القلب في رأس المسح، بطاقة Support في Settings، رابط دعم مرة وحدة بعد أول نجاح، وعناوين BTC / ETH / LTC / SOL / TRX / USDT (TRC20) مع نسخ بضغطة — بلا أي ميزة مدفوعة |
| 🌍 **12 لغة** | English, Français, العربية (RTL), Español, Português, Русский, 中文, Türkçe, Deutsch, Italiano, 日本語, Bahasa Indonesia |
| **خط النظام** | Roboto (خط أندرويد)؛ ثيم فاتح فقط |

## الأدوات وفحص الواي فاي

**شاشة Tools** (ما كتحتاجش المحوّل): WPA Cracker بقائمة كلمات، محوّل الالتقاطات، مدير الـ hash، اختبار السرعة، فحص Rogue AP، Settings، ورابط المشروع على GitHub.

**فحص الواي فاي** ملي كتفتح شبكة:

| الفحص | شنو كيدير | الحدّ |
|---|---|---|
| **PBC WPS** | جلسة WPS push-button وحدة؛ الراوتر كيرجّع PSK. اضغط زر WPS أولاً | محاولة وحدة ومن بعد كيتوقف |
| **كشف SSID المخفي** | حملة probe محدودة ومطابقة الردود باش يرجّع الاسم | عدد محدود؛ بلا flood |
| **Evil twin** | مقارنة كل AP بنفس الاسم في آخر مسح؛ النسخة الأضعف ولا الشركة المختلفة كتتعلم | قراءة فقط |

في محوّلات USB، **PBC WPS** هو الطريق الوحيد لـ WPS. في الهاتف المروت، وضع **واي فاي الهاتف** كيزيد **PixieDust** (على طريقة OneShot): جوج تبادلات WPS عبر supplicant الهاتف، ومن بعد استرجاع الـ PIN أوفلاين بمحرك pixiewps — بلا تخمين PIN عبر الإنترنت وبلا deauth flood. الصفوف اللي كتجي من واي فاي الهاتف كتعرض **PBC WPS** و**PixieDust**؛ الالتقاط وPMKID وكشف SSID المخفي باقي كيحتاجو محوّل USB.

## البنية التقنية

| الطبقة | التقنية |
|---|---|
| الواجهة | Java + XML، 12 لغة |
| المحرك | Python 3.11 (Chaquopy) + libusb 1.0.30 |
| Native | `libwpa.so` / `libwpa_ce.so` (PBKDF2 / WPA)، `libpixie_crack.so` (pixiewps)، تعريفات الشرائح |
| Root (اختياري) | واي فاي الهاتف: `su` + `wpa_supplicant` / `wpa_cli` + `tcpdump` المدمج لـ PixieDust |
| المعماريات | `arm64-v8a`، `armeabi-v7a` *(بلا x86 ولا محاكي)* |
| التوقيع | Release، v2 — SHA-256 للشهادة `18fab90662b96344e4548c36bcc5eebbb7c714582af2b120b746cdbfcfabb17c` |
| التحديثات | `docs/update.json` عند الفتح (صامت أوفلاين) ← تحميل داخلي بشريط تقدّم وإشعار ← تحقق SHA-256 + شهادة ← مثبّت داخلي |

## دعم أندرويد

| الخاصية | القيمة |
|---|---|
| `minSdk` | 21 — Android 5.0 (Lollipop) |
| `targetSdk` / `compileSdk` | 34 — Android 14 |
| المعماريات | `arm64-v8a`، `armeabi-v7a` |
| اللغات | 12 |
| الثيم | فاتح فقط |
| Root | اختياري — فقط لوضع واي فاي الهاتف؛ USB OTG بلا root |
| إذن الإنترنت | فقط لفحص/تنزيل التحديث، قوائم الكلمات، ورفع OnlineHashCrack الاختياري |

كيخدم على Android 5.0 فأحدث مع دعم USB OTG (المحوّلات عالية القدرة يقدر تحتاج hub فيه الطاقة)؛ والهاتف المروت يقدر اختيارياً يستعمل الواي فاي الخاص به.

## الأمان والخصوصية

- **USB OTG بلا root** — بلا `wpa_supplicant` وبلا حاسوب ثاني. Root كيتطلب غير إلا اخترت وضع واي فاي الهاتف.
- **PBC WPS محاولة وحدة** — بلا إعادة محاولة، بلا تخمين PIN عبر الإنترنت، وبلا قائمة PIN معروفة.
- **PixieDust على واي فاي الهاتف (root، اختياري)** — جوج تبادلات WPS عبر supplicant الهاتف باش يرجّع الـ PIN أوفلاين ويقرا PSK. ما كيخدمش إلا بعد ما تختار وضع واي فاي الهاتف وتقبل نافذة الموافقة. بلا WEP.
- **كشف SSID المخفي** — حملة probe محدودة، ومن بعد كيتوقف وكيبلّغ بالنتيجة.
- **Evil twin** و**Rogue AP** — قراءة فقط من آخر مسح؛ ما كيصيفطو حتى شي حاجة.
- **deauth اختياري أثناء الالتقاط** — محدود وموجّه، ماشي flood. استعملو غير في الشبكات المسموح لك بها.
- **جمع PMKID** — اتصال مصنوع مرة وحدة وقراءة الجواب؛ بلا deauth للعملاء.
- **البيانات في الجهاز**: الهاندشيكات وPINs وكلمات السر كيبقاو في التخزين الخاص بالتطبيق؛ حذف السجل كيمسحهم. **ما كيتحمّل حتى شي حاجة بوحدها.** الطريق الوحيد للخروج هو رفع OnlineHashCrack الاختياري اللي كتأكدو بنفسك (كيصيفط ملف الالتقاط اللي اخترت لـ onlinehashcrack.com للبريد اللي دخلت)؛ **Copy log** كينسخ غير تشخيص مخفي (PIN/PSK مخفيين).
- **الاتصالات بالشبكة**: فحص/تنزيل التحديث، فهرس وتنزيل قوائم الكلمات، ورفع OnlineHashCrack الاختياري.

## كيف يشتغل؟

### 1. التقاط هاندشيك WPA 4-way
التطبيق كيضبط على الشبكة الهدف وكيسمع لهاندشيك ديال شي عميل (M1–M4). إلا ما عاودش شي عميل اتصل بوحدو، كيتصيفطو دفعات deauth **محدودة وموجّهة** للعملاء اللي تشافو من قبل على نفس BSSID (حتى 3 عملاء × 3 جولات، 4 دفعات كحد أقصى). الـ pcap كيتحفظ **غير** إلا لقى المدقق جوج قابل للكسر.

### 2. جمع PMKID
بدل ما تستنى شي عميل، التطبيق كيدير اتصال مصنوع مرة وحدة وكيقرا الـ PMKID من أول رسالة EAPOL. إلا الراوتر ما بيّنوش، كيتقال ليك بصراحة. كيخدم على شبكات WPA2-PSK في 2.4 GHz. وكيتحفظ `.hc22000` و`.pcap` (beacon + M1) بجوج.

### 3. فحص PBC WPS
اضغط زر WPS في الراوتر، التطبيق كيحل المحوّل وكيبدا **جلسة وحدة**. النجاح = بطاقة PSK مع Copy؛ الفشل = X حمراء مع السبب، بلا حلقة إعادة محاولة.

### 4. كشف SSID المخفي
حملة probe محدودة للـ BSSID المخفي ومقارنة الردود؛ النتيجة هي الاسم ولا عدد الـ probes والسبب.

### 5. فحص Evil twin
كيجمّع كل AP بنفس الاسم في آخر مسح؛ النسخة الأضعف ولا OUI مختلف كتتعلم. قراءة فقط.

### 6. رفع OnlineHashCrack (اختياري)
1. في **Settings → OnlineHashCrack**، اكتب بريد حسابك المجاني (ما كيتخزنش لا كلمة سر ولا مفتاح API).
2. بعد ما تلتقط هاندشيك ولا PMKID، اضغط **Upload to OnlineHashCrack** وأكّد.
3. الملف (`.pcap`، `.cap`، ولا `.pcapng`، حتى 100 MB) كيتبعث لـ onlinehashcrack.com؛ بطاقة النتيجة كتبيّن شحال من hash تقبل، ولا تصيفط من قبل، ولا ترفض.
4. المهمة والحالة ديالها كتبان في لوحة OnlineHashCrack ديالك، والإشعار كيوصل لبريد الحساب.

### 7. واي فاي الهاتف مع root (اختياري)
في الهاتف المروت، أول فتح كيعرض **Use the phone's own Wi-Fi (root)** ولا **USB OTG only** (مع "Don't ask again")؛ تقدر تبدّل من **Settings → Phone Wi-Fi (root)**.

- **المسح** — `wpa_supplicant` ديال أندرويد كيدير مسح مُدار (النتائج فيها علم WPS)، بلا محوّل OTG.
- **PBC WPS** — تبادل push-button واحد عبر supplicant الهاتف.
- **PixieDust** — على طريقة OneShot: supplicant خاص (`-dd -K`) و`tcpdump` المدمج كيلتقطو M1–M3، محرك pixiewps كيرجّع الـ PIN أوفلاين، ومن بعد تبادل ثاني بالـ PIN الحقيقي كيقرا Network Key. الـ supplicant ديال النظام كيتوقف ومن بعد كيرجع.
- الالتقاط وPMKID وكشف SSID المخفي باقي كيحتاجو محوّل USB؛ الهواتف غير المروتة ما كتشوفش طلب root أبداً.

## العتاد المدعوم

عمود **Bands** كيبيّن واش المحوّل كيوصل لـ 5/6 GHz ولا غير 2.4 GHz.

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

- **Scan** — نقاط الاتصال القريبة، الأقوى أولاً، مع الشركة والموديل؛ زر القلب وTelegram في الرأس.
- **الشبكة** — بطاقة فيها BSSID، القناة، التشفير، إصدار WPS، عدد العملاء، ومن بعد **Wi‑Fi audit**، **Capture WPA handshake**، **PMKID**.
- **Capture** — خمس مراحل بشرح بسيط وزر واحد Start/Stop.
- **نجاح/فشل** — المسار مع Open/Copy، ولا X حمراء والسبب مع **Copy log**.
- **Tools** — WPA Cracker، Capture converter، Hash manager، Test crack، Rogue AP check، Settings، رابط المشروع.
- **Settings** — تخزين الهاندشيك، مدة المسح، بريد OnlineHashCrack، التحديثات، اللغة، تعريف المحوّل، وضع واي فاي الهاتف (root)، بطاقة Support، «إظهار كل الشبكات».
- **السجل** — تابات **Handshake** / **PixieDust**؛ Clear كيمسح غير التاب اللي كتشوف.
- **Support** — زر القلب، بطاقة في Settings، رابط مرة وحدة بعد أول نجاح.

**التحديثات:**
1. عند الفتح ومع الاتصال، التطبيق كيقرا `docs/update.json` من GitHub (صامت إلا كان أوفلاين).
2. نسخة جديدة ← إشعار خفيف + نافذة: **What's new / Later / Download**.
3. **Download** كينزّل الـ APK داخل التطبيق (خدمة أمامية + شريط تقدّم + إشعار تقدّم — بلا `DownloadManager`)، ومن بعد كيتحقق من SHA-256 + شهادة التوقيع؛ أي اختلاف كيمسح الملف وكيمنع التثبيت.
4. إشعار «جاهز للتثبيت» كيحل المثبّت الداخلي، اللي كيعاود يتحقق وكيسلّم لمثبّت النظام ملي تضغط Install.
5. **Later** كيخبّي هاد النسخة حتى تظهر وحدة جديدة؛ **What's new** كيخدم أوفلاين بعد التحديث من الـ changelog المدمج، ومن **About → Release notes**.

## حدود واضحة

- الموديل في اللائحة **تلميح** ماشي وعد — الشرائح والـ firmware كيختلفو، والتطبيق ما كيدّعيش وجود ثغرة قبل ما يجرّب.
- **بلا هجوم PIN عبر الإنترنت** — قائمة PIN والتخمين عبر الإنترنت تحيّدو في 1.1.x. على USB، PBC WPS هو الطريق الوحيد. في الهاتف المروت، وضع واي فاي الهاتف كيزيد PixieDust: جوج تبادلات WPS ومن بعد استرجاع PIN أوفلاين بـ pixiewps.
- **بلا تجاوز lockout** — محاولة PBC وحدة ومن بعد كيتوقف وكيبلّغ.
- **PMKID** كيحتاج شبكة WPA2-PSK في 2.4 GHz اللي كتُظهر PMKID بصح.
- **الـ mask محدود** بـ 10,000,000 مرشح؛ الهاتف أبطأ من GPU.
- **2.4 GHz فقط** في أغلب المحوّلات الرخيصة — 5/6 GHz كيحتاج المحوّلات اللي فوق؛ القنوات غير المدعومة كترفض، ماشي كتتزيّف.
- **USB OTG بلا root** — الطريق ديال USB كيدوز عبر المحوّل والتعريفات المدمجة. Root و`wpa_supplicant` ديال الهاتف كيتستعملو غير إلا فعّلت وضع واي فاي الهاتف في جهاز مروت؛ ماشي كل الراديوهات الداخلية كيدعمو monitor mode، وPixieDust كيحتاج supplicant مبني بدعم WPS.
- **ما كاين حتى شي اختبار على جهاز حقيقي مذكور هنا** — بنيه وجرّبو في الهاتف والمحوّل والشبكة ديالك.

## أسئلة شائعة

<details>
<summary><strong>واش هادشي قانوني؟</strong></summary>
فحص الشبكة ديالك، ولا شبكة عندك إذن كتابي باش تفحصها، هو الاستعمال المقصود. مهاجمة شبكة ماشي ديالك غير قانونية في أغلب الدول.
</details>

<details>
<summary><strong>علاش الـ APK كبير؟</strong></summary>
فيه Python 3.11 (Chaquopy)، libusb، المحرك، firmware، pixiewps الأصلي، وأدوات root (`tcpdump`)، وكيتفكّو عند التثبيت.
</details>

<details>
<summary><strong>واش كيحتاج إنترنت؟</strong></summary>
لا — المسح، الالتقاط، PMKID، الفحص، والكاسر كيخدمو أوفلاين. غير فحص/تنزيل التحديث، قوائم الكلمات، ورفع OnlineHashCrack الاختياري هما اللي كيمسّو الشبكة.
</details>

<details>
<summary><strong>واش كيصيفط كلمات السر ديالي؟</strong></summary>
لا. الهاندشيكات وPINs وكلمات السر كيبقاو في التخزين الخاص بالتطبيق في الجهاز. ما كيتحمّل حتى شي حاجة بوحدها؛ الرفع الوحيد هو OnlineHashCrack الاختياري اللي كتأكدو بنفسك (كيصيفط ملف الالتقاط اللي اخترت، ماشي PINs ولا كلمات السر، لـ onlinehashcrack.com).
</details>

<details>
<summary><strong>واش نقدر نكسر التقاط من أداة أخرى؟</strong></summary>
أيوا. حل `.hc22000` مباشرة في الكاسر، ولا استورد `.pcap` / `.pcapng` / `.cap` وخلي المحوّل يجهّزو.
</details>

## دعم المشروع

PixieCoreX مجاني ومستقل. إلا أفادك، أي مبلغ كيعاون — انسخ عنوان من المحفظة ديالك:

| العملة | العنوان |
|---|---|
| <img src="https://cdn.simpleicons.org/bitcoin/F7931A" width="18" height="18" alt="Bitcoin" /> **Bitcoin (BTC)** | `bc1qkcxl9wssq0ulfkapshupu6s4p9m9spyypgyudw` |
| <img src="https://cdn.simpleicons.org/ethereum/627EEA" width="18" height="18" alt="Ethereum" /> **Ethereum (ETH)** | `0x785D5A5a29FC25D7460095f8c09CEC4C6c10c8e0` |
| <img src="https://cdn.simpleicons.org/litecoin/345D9D" width="18" height="18" alt="Litecoin" /> **Litecoin (LTC)** | `ltc1qpsn499zgzu9sqap67w8l4vumjlda3mk7gnrnfc` |
| <img src="https://cdn.simpleicons.org/solana/9945FF" width="18" height="18" alt="Solana" /> **Solana (SOL)** | `8xnMikxK2SADx4ZAo46WRZ6cMZ2gdLjhegNi1PBuf1oe` |
| <img src="docs/icons/tron.png" width="18" height="18" alt="Tron" /> **Tron (TRX)** | `TXUYnmCwXAXV7HRntyKzkkrZSDRaBVTFzK` |
| <img src="https://cdn.simpleicons.org/tether/26A17B" width="18" height="18" alt="Tether" /> **USDT (TRC20)** | `TDaku4eHSeTWAGYEJWUKj3ujXuYFg5u6Ve` |

العناوين للمعلومة فقط — PixieCoreX ما كيطلبش أبداً الدفع باش يحل أي ميزة. للتواصل: [t.me/PixieDustapp](https://t.me/PixieDustapp)

## الكود والرخصة

الكود الكامل، تعليمات البناء، ملاحظات الإصدار، والـ APK الموقّع: **https://github.com/mohadexter/PixieCoreX**

GPL-2.0 — Java/XML للواجهة، Python للمحرك، libusb للراديو. USB OTG بلا root؛ root اختياري غير لوضع واي فاي الهاتف. شوف [LICENSE](LICENSE) و[NOTICE](NOTICE).

</div>
