<div dir="rtl" align="right">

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

# PixieCoreX — فحص أمان الشبكات اللاسلكية والتقاط الهاندشيك من نظام Android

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

## تحميل الـ APK 📥

**[PixieCoreX 1.1.2 — releases/tag/v1.1.2](https://github.com/mohadexter/PixieCoreX/releases/tag/v1.1.2)**

- الملف: `PixieCoreX-1.1.2.apk` — 33,445,608 بايت
- SHA-256: `1ad7aaee3123236189963f419b27bb75d0d9322693981eb3ac8db1343dca69fb`
- الحزمة: `ma.pixiedust.app` — يثبت فوق الإصدار 1.1.1 مع الحفاظ على الإعدادات والسجل

## الجديد في الإصدار 1.1.2

**ميزات جديدة**
- **رفع إلى OnlineHashCrack** — أرسل الهاندشيك أو PMKID الملتقط مباشرة من التطبيق: أدخل بريد حسابك المجاني مرة واحدة في الإعدادات، أكد، وستظهر النتيجة في لوحة تحكم OnlineHashCrack. لا حاجة لكلمة مرور أو مفتاح API.
- **Wi‑Fi الهاتف مع صلاحيات الجذر** *(اختياري)* — يمكن للهاتف الذي يملك صلاحيات الجذر استخدام Wi‑Fi الخاص به: عند الفتح الأول تختار بين "Wi‑Fi الهاتف (root)" أو "USB OTG فقط"، وسيتم تفعيل Wi‑Fi تلقائياً عند الحاجة. يمكن تغيير الخيار من الإعدادات في أي وقت. الهواتف التي لا تملك صلاحيات الجذر لا تتأثر بهذا الخيار.
- **تحديثات من داخل التطبيق** — يتم تحميل التحديث داخل PixieCoreX مع شريط تقدم وإشعار، ثم يتم التحقق منه (SHA-256 + شهادة التوقيع) وتثبيته عبر المثبت الداخلي — لا يتم تنزيل أي شيء إلى تطبيق "التنزيلات" في النظام.
- **دعم المشروع** — زر القلب بجانب Telegram في شاشة المسح، بطاقة Support في الإعدادات، رابط دعم يظهر مرة واحدة بعد أول نتيجة ناجحة، وإضافة USDT (TRC20) إلى عناوين التبرع. لا توجد أي ميزة مقفولة خلف الدفع.

**تحسينات**
- **Copy log** — عند حدوث أي خطأ، زر واحد ينسخ تشخيصاً مختصراً (الجهاز، المحول، المرحلة، نهاية السجل؛ PIN/PSK مخفيان) لتتمكن من لصقه في محادثة الدعم.
- **زر WPA Cracker** — أصبح باللون العنبري (amber) ويظهر مباشرة تحت **Upload to OnlineHashCrack** عند التقاط هاندشيك أو PMKID.
- **PixieDust أسرع** — محرك pixiewps الأصلي المدمج (`libpixie_crack.so`)، مع احتياطي forward-Ralink.
- **التقاط PMKID** — يتم حفظ ملف `.pcap` بجانب `.hc22000`.

**إصلاحات**
- **تشغيل محولات USB على Android** — إعادة محاولات لـ MT7601U وRTL8812AU مع أجهزة Android الحديثة.
- **مسح القنوات** — لم يعد تبديل القناة المعلق يقطع عملية المسح.
- **جلسات WPS** — معالجة وإغلاق أنظف للجلسات.
- **USB والتشخيص** — تقارير أوضح للأعطال والتعافي.

## وصف مختصر

**PixieCoreX** هو تطبيق Android لفحص أمان الشبكات اللاسلكية. يعمل مع محول **USB OTG** دون حاجة إلى صلاحيات الجذر، وفي الهواتف التي تتمتع بصلاحيات الجذر يمكن اختيارياً استخدام **Wi‑Fi الهاتف نفسه**:

1. امسح نقاط الوصول القريبة واختر الهدف.
2. التقط هاندشيك WPA رباعي الاتجاهات، أو **اجمع PMKID** دون انتظار عميل.
3. حوّل البيانات الملتقطة إلى صيغة `hashcat` (`.hc22000`).
4. اكسر الملف محلياً في الهاتف باستخدام قائمة كلمات، القائمة المدمجة، تخمينات مستمدة من SSID، أو قناع (mask).
5. ارفع الهاندشيك أو PMKID إلى **OnlineHashCrack** (اختياري، دون كلمة مرور أو مفتاح API).
6. افحص الشبكة بثلاث خطوات: **PBC WPS**، **كشف SSID المخفي**، و **Evil twin**.

الوحدة بـ **Java + XML**، ومحرك الراديو **Python 3.11** (Chaquopy) فوق **libusb**. وضع USB OTG لا يتطلب صلاحيات الجذر ولا يتعامل مع `wpa_supplicant`؛ وضع Wi‑Fi الهاتف الاختياري يتطلب صلاحيات الجذر ويقود supplicant الهاتف. لا حاجة لجهاز ثانٍ.

## المميزات

| القدرة | التفاصيل |
|---|---|
| 🤝 **التقاط هاندشيك WPA 4-way** | المدقق المدمج يتحقق منه قبل حفظ أي ملف pcap |
| 🆔 **جمع PMKID** | ارتباط مصطنع مرة واحدة وقراءة PMKID من أول رسالة EAPOL — دون انتظار العميل. WPA2-PSK على 2.4 GHz. ويتم حفظ `.pcap` (beacon + M1) بجانب `.hc22000` |
| ☁️ **رفع إلى OnlineHashCrack** *(اختياري)* | أدخل بريد حسابك المجاني في الإعدادات، أكد، والالتقاط يُرسل إلى onlinehashcrack.com؛ النتيجة تظهر في لوحتك. لا حاجة لكلمة مرور أو مفتاح API |
| 📱 **Wi‑Fi الهاتف مع صلاحيات الجذر** *(اختياري)* | اختيار مرة واحدة عند الفتح (Wi‑Fi الهاتف أو USB OTG فقط، قابل للتغيير في الإعدادات): مسح مُدار، PBC WPS، و PixieDust عبر Wi‑Fi الهاتف. الهواتف التي لا تملك صلاحيات الجذر لا تتأثر |
| ⚡ **محرك PixieDust** | استرجاع WPS PIN بمحرك **pixiewps** الأصلي المدمج (`libpixie_crack.so`) مع احتياطي forward-Ralink، دون تخمين PIN عبر الإنترنت |
| 🔑 **كاسر WPA محلي** | `.hc22000` مقابل قائمة كلمات في الجهاز: قوائم GitHub، القائمة المدمجة، تخمينات من SSID، أو قناع (حتى 10,000,000 مرشح) |
| ⚡ **زر WPA Cracker** | بعد التقاط ناجح، زر عنبري تحت **Upload to OnlineHashCrack** يفتح الكاسر والملف محمل مسبقاً |
| 🔁 **محوّل الالتقاطات** | `.pcap`، `.pcapng`، أو `.cap` → `hashcat -m 22000` محلياً؛ الصيغة تتعرف تلقائياً من البايتات |
| 🧰 **مدير الـ hash** | دمج ملفات `.hc22000`، حذف المكرر، عرض الشبكات، تصدير المجموعة أو CSV |
| 🚀 **اختبار السرعة** | قياس PBKDF2 في الثانية على هذا الهاتف دون المساس بالراديو |
| 📶 **فحص PBC WPS** | جلسة push-button واحدة بعد ضغط زر WPS في الراوتر؛ PSK يظهر في بطاقة مع نسخ |
| 🕵️ **كشف SSID المخفي** | حملة probe محدودة تستعيد اسم الشبكة المخفية |
| 👥 **فحص Evil twin** | يقارن كل نقاط الوصول بالاسم نفسه في آخر مسح ويعلّم النسخة الأضعف أو الشركة المختلفة — دون إرسال أي حزمة |
| 🛰️ **فحص Rogue AP** | نفس المقارنة على كل آخر مسح، من Tools، تقرير للقراءة فقط |
| 🟢 **الراوترات المعروفة** | قاعدة محلية تضم أكثر من 800 راوتر ضعيف في WPS (Ralink / Realtek / Broadcom) |
| 📡 **جدول العملاء المباشر** | تتبع عناوين MAC وقوة الإشارة أثناء المسح/الالتقاط |
| 📶 **قائمة مرتبة بالإشارة** | الأقوى أولاً، مع الشركة والموديل إن كانا معروفين، مخزنة في الجهاز |
| 📁 **تخزين الهاندشيك** | في `Download/Handshake` (وليس `Android/data`)، قابل للتغيير في الإعدادات |
| 📊 **النتائج والسجل الخاص** | تبويبان **Handshake** / **PixieDust**، محليان فقط |
| ❌ **أخطاء واضحة + Copy log** | كل فشل يظهر X حمراء والسبب الحقيقي؛ **Copy log** ينسخ تشخيصاً مختصراً (الجهاز، المحول، المرحلة، السجل؛ PIN/PSK مخفيان) |
| 🔄 **تحديثات داخل التطبيق** | فحص changelog من GitHub؛ تحميل داخلي بشريط تقدم وإشعار؛ تحقق SHA-256 + شهادة؛ تثبيت بضغطة من المثبت الداخلي |
| ❤️ **دعم المشروع** | زر القلب في رأس المسح، بطاقة في الإعدادات، رابط مرة واحدة بعد أول نجاح، وعناوين BTC / ETH / LTC / SOL / TRX / USDT (TRC20) مع نسخ بضغطة — لا توجد أي ميزة مدفوعة |
| 🌍 **12 لغة** | English, Français, العربية (RTL), Español, Português, Русский, 中文, Türkçe, Deutsch, Italiano, 日本語, Bahasa Indonesia |
| **خط النظام** | Roboto (خط Android الافتراضي)؛ ثيم فاتح فقط |

## الأدوات وفحص Wi‑Fi

**شاشة Tools** (لا تتطلب المحول): WPA Cracker بقائمة كلمات، محوّل الالتقاطات، مدير الـ hash، اختبار السرعة، فحص Rogue AP، الإعدادات، ورابط المشروع على GitHub.

**فحص Wi‑Fi** عند فتح شبكة:

| الفحص | ماذا يفعل | الحد |
|---|---|---|
| **PBC WPS** | جلسة WPS push-button واحدة؛ الراوتر يعيد PSK. اضغط زر WPS أولاً | محاولة واحدة ثم يتوقف |
| **كشف SSID المخفي** | حملة probe محدودة ومطابقة الردود لاستعادة الاسم | عدد محدود؛ لا flood |
| **Evil twin** | مقارنة كل نقاط الوصول بالاسم نفسه في آخر مسح؛ النسخة الأضعف أو الشركة المختلفة تُعلَّم | للقراءة فقط |

في محولات USB، **PBC WPS** هو المسار الوحيد لـ WPS. في الهاتف الذي يملك صلاحيات الجذر، وضع **Wi‑Fi الهاتف** يضيف **PixieDust** (على نهج OneShot): تبادلان WPS عبر supplicant الهاتف، ثم استرجاع PIN أوفلاين بمحرك pixiewps — دون تخمين PIN عبر الإنترنت ودون deauth flood. الصفوف القادمة من Wi‑Fi الهاتف تعرض **PBC WPS** و **PixieDust**؛ الالتقاط، PMKID، وكشف SSID المخفي لا يزالان يتطلبان محول USB.

## البنية التقنية

| الطبقة | التقنية |
|---|---|
| الواجهة | Java + XML، 12 لغة |
| المحرك | Python 3.11 (Chaquopy) + libusb 1.0.30 |
| Native | `libwpa.so` / `libwpa_ce.so` (PBKDF2 / WPA)، `libpixie_crack.so` (pixiewps)، تعريفات الشرائح |
| Root (اختياري) | Wi‑Fi الهاتف: `su` + `wpa_supplicant` / `wpa_cli` + `tcpdump` المدمج لـ PixieDust |
| المعماريات | `arm64-v8a`، `armeabi-v7a` *(لا x86، لا محاكي)* |
| التوقيع | Release، v2 — SHA-256 للشهادة `18fab90662b96344e4548c36bcc5eebbb7c714582af2b120b746cdbfcfabb17c` |
| التحديثات | `docs/update.json` عند الفتح (صامت أوفلاين) → تحميل داخلي بشريط تقدم وإشعار → تحقق SHA-256 + شهادة → مثبت داخلي |

## دعم Android

| الخاصية | القيمة |
|---|---|
| `minSdk` | 21 — Android 5.0 (Lollipop) |
| `targetSdk` / `compileSdk` | 34 — Android 14 |
| المعماريات | `arm64-v8a`، `armeabi-v7a` |
| اللغات | 12 |
| الثيم | فاتح فقط |
| Root | اختياري — فقط لوضع Wi‑Fi الهاتف؛ USB OTG لا يتطلب root |
| إذن الإنترنت | فقط لفحص/تنزيل التحديث، قوائم الكلمات، ورفع OnlineHashCrack الاختياري |

يعمل على Android 5.0 وما فوق مع دعم USB OTG (المحولات عالية الاستهلاك قد تحتاج hub مزود بالطاقة)؛ والهاتف الذي يملك صلاحيات الجذر يمكنه اختيارياً استخدام Wi‑Fi الخاص به.

## الأمان والخصوصية

- **USB OTG دون root** — دون `wpa_supplicant` ودون جهاز ثانٍ. صلاحيات الجذر تُطلب فقط عند اختيار وضع Wi‑Fi الهاتف.
- **PBC WPS محاولة واحدة** — لا إعادة محاولة، لا تخمين PIN عبر الإنترنت، ولا قائمة PIN معروفة.
- **PixieDust على Wi‑Fi الهاتف (root، اختياري)** — تبادلان WPS عبر supplicant الهاتف لاسترجاع PIN أوفلاين وقراءة PSK. يعمل فقط بعد اختيار وضع Wi‑Fi الهاتف وقبول نافذة الموافقة. لا يدعم WEP.
- **كشف SSID المخفي** — حملة probe محدودة، ثم يتوقف ويبلغ بالنتيجة.
- **Evil twin** و **Rogue AP** — قراءة فقط من آخر مسح؛ لا يتم إرسال أي شيء.
- **deauth اختياري أثناء الالتقاط** — محدود وموجه، ليس flood. استخدمه فقط في الشبكات المصرح لك بها.
- **جمع PMKID** — ارتباط مصطنع مرة واحدة وقراءة الرد؛ لا deauth للعملاء.
- **البيانات في الجهاز**: الهاندشيكات، PINs، وكلمات السر تبقى في التخزين الخاص بالتطبيق؛ حذف السجل يمسحها. **لا يتم رفع أي شيء تلقائياً.** المسار الوحيد للخروج هو رفع OnlineHashCrack الاختياري الذي تؤكده بنفسك (يرسل ملف الالتقاط الذي اخترته إلى onlinehashcrack.com بالبريد الذي أدخلته)؛ **Copy log** ينسخ فقط تشخيصاً مخفياً (PIN/PSK مخفيان).
- **الاتصالات بالشبكة**: فحص/تنزيل التحديث، فهرس وتنزيل قوائم الكلمات، ورفع OnlineHashCrack الاختياري.

## كيف يعمل؟

### 1. التقاط هاندشيك WPA 4-way
يضبط التطبيق على الشبكة الهدف وينتظر هاندشيك عميل (M1–M4). إذا لم يعاود أي عميل الاتصال من تلقاء نفسه، يرسل دفعات deauth **محدودة وموجهة** للعملاء الذين شوهدوا سابقاً على نفس BSSID (حتى 3 عملاء × 3 جولات، 4 دفعات كحد أقصى). يُحفظ ملف pcap **فقط** إذا وجد المدقق زوجاً قابلاً للكسر.

### 2. جمع PMKID
بدلاً من انتظار عميل، ينشئ التطبيق ارتباطاً مصطنعاً مرة واحدة ويقرأ PMKID من أول رسالة EAPOL. إذا لم يعطِ الراوتر PMKID، يُصرح بذلك صراحة. يعمل على شبكات WPA2-PSK في 2.4 GHz. ويُحفظ `.hc22000` و `.pcap` (beacon + M1) معاً.

### 3. فحص PBC WPS
اضغط زر WPS في الراوتر، يفتح التطبيق المحول ويبدأ **جلسة واحدة**. النجاح = بطاقة PSK مع نسخ؛ الفشل = X حمراء مع السبب، دون حلقة إعادة محاولة.

### 4. كشف SSID المخفي
حملة probe محدودة لـ BSSID المخفي ومقارنة الردود؛ النتيجة إما الاسم أو عدد الـ probes والسبب.

### 5. فحص Evil twin
يجمع كل نقاط الوصول بالاسم نفسه في آخر مسح؛ النسخة الأضعف أو ذات OUI مختلف تُعلَّم. للقراءة فقط.

### 6. رفع OnlineHashCrack (اختياري)
1. في **Settings → OnlineHashCrack**، أدخل بريد حسابك المجاني (لا يُخزن لا كلمة مرور ولا مفتاح API).
2. بعد التقاط هاندشيك أو PMKID، اضغط **Upload to OnlineHashCrack** وأكد.
3. الملف (`.pcap`، `.cap`، أو `.pcapng`، حتى 100 MB) يُرسل إلى onlinehashcrack.com؛ بطاقة النتيجة تظهر عدد الهاشات المقبولة، أو المرسلة سابقاً، أو المرفوضة.
4. المهمة وحالتها تظهر في لوحة OnlineHashCrack الخاصة بك، والإشعار يصل إلى بريد الحساب.

### 7. Wi‑Fi الهاتف مع صلاحيات الجذر (اختياري)
في الهاتف الذي يملك صلاحيات الجذر، الفتح الأول يعرض **Use the phone's own Wi-Fi (root)** أو **USB OTG only** (مع خيار "Don't ask again")؛ يمكن التبديل من **Settings → Phone Wi-Fi (root)**.

- **المسح** — `wpa_supplicant` الخاص بـ Android يجري مسحاً مُداراً (النتائج تتضمن علامة WBS)، دون محول OTG.
- **PBC WPS** — تبادل push-button واحد عبر supplicant الهاتف.
- **PixieDust** — على نهج OneShot: supplicant خاص (`-dd -K`) و `tcpdump` المدمج يلتقط M1–M3، محرك pixiewps يسترجع PIN أوفلاين، ثم تبادل ثاني بـ PIN الحقيقي يقرأ Network Key. يُوقف supplicant النظام ثم يُعاد تشغيله.
- الالتقاط، PMKID، وكشف SSID المخفي لا يزالان يتطلبان محول USB؛ الهواتف التي لا تملك صلاحيات الجذر لا ترى طلب root أبداً.

## العتاد المدعوم

عمود **Bands** يوضح ما إذا كان المحول يصل إلى 5/6 GHz أم يقتصر على 2.4 GHz.

| المجموعة | الشريحة | المحول / النسخة | النطاقات |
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

دعم ARM فقط — `arm64-v8a` و `armeabi-v7a`.

## الواجهة والتحديثات

- **Scan** — نقاط الوصول القريبة، الأقوى أولاً، مع الشركة والموديل؛ زر القلب و Telegram في الرأس.
- **الشبكة** — بطاقة فيها BSSID، القناة، التشفير، إصدار WPS، عدد العملاء، ثم **Wi‑Fi audit**، **Capture WPA handshake**، **PMKID**.
- **Capture** — خمس مراحل بشرح بسيط وزر واحد Start/Stop.
- **نجاح/فشل** — المسار مع Open/Copy، أو X حمراء والسبب مع **Copy log**.
- **Tools** — WPA Cracker، Capture converter، Hash manager، Test crack، Rogue AP check، Settings، رابط المشروع.
- **Settings** — تخزين الهاندشيك، مدة المسح، بريد OnlineHashCrack، التحديثات، اللغة، تعريف المحول، وضع Wi‑Fi الهاتف (root)، بطاقة Support، «إظهار كل الشبكات».
- **السجل** — تبويبان **Handshake** / **PixieDust**؛ Clear يمسح التبويب المعروض فقط.
- **Support** — زر القلب، بطاقة في الإعدادات، رابط مرة واحدة بعد أول نجاح.

## لقطات الشاشة (1.1.2)

تم التقاط هذه اللقطات على هاتف حقيقي يعمل بإصدار **1.1.2** — تُظهر شاشة Tools، فحص Wi‑Fi، الكاسر المحلي، رفع OnlineHashCrack، Wi‑Fi الهاتف مع root، والتحديثات من داخل التطبيق.

| ورقة تفاصيل الشبكة | شاشة الالتقاط | النتيجة | شاشة المسح |
|---|---|---|---|
| ![ورقة تفاصيل الشبكة](docs/screenshots/screen1.jpg) | ![شاشة الالتقاط](docs/screenshots/screen2.jpg) | ![النتيجة](docs/screenshots/screen3.jpg) | ![شاشة المسح](docs/screenshots/screen4.jpg) |

| شاشة Tools | WPA Cracker |
|---|---|
| ![شاشة Tools](docs/screenshots/screen5.jpg) | ![WPA Cracker](docs/screenshots/IMG_20261204_225415.jpg) |

- **ورقة تفاصيل الشبكة** — بطاقات إجراء لالتقاط الهاندشيك وهجوم PixieDust، مع تفاصيل أمان الشبكة والقناة وWPS.
- **شاشة الالتقاط** — واجهة الالتقاط بخمس مراحل مع نافذة «Handshake saved» التي تعرض مسار الملف المحفوظ.
- **النتيجة** — ملخص PIN وPSK المسترجعين مع أزرار النسخ و«New scan».
- **شاشة المسح** — قائمة الشبكات مع الإشارة وشارات WPS وعدد العملاء وزرّي Adapter/Scan.
- **شاشة Tools** — كاسر WPA، محول الالتقاطات، مدير الـ hash، اختبار الكسر، فحص Rogue AP، الإعدادات، رابط GitHub.
- **WPA Cracker** — كسر محلي بقائمة كلمات: اختيار الـ hash وقائمة الكلمات، نسبة التقدم، السرعة والوقت المتبقي.

**التحديثات:**
1. عند الفتح مع وجود اتصال، يقرأ التطبيق `docs/update.json` من GitHub (صامت إذا كان أوفلاين).
2. إصدار جديد ← إشعار خفيف + نافذة: **What's new / Later / Download**.
3. **Download** يحمل الـ APK داخل التطبيق (خدمة أمامية + شريط تقدم + إشعار تقدم — دون `DownloadManager`)، ثم يتحقق من SHA-256 + شهادة التوقيع؛ أي اختلاف يمسح الملف ويمنع التثبيت.
4. إشعار «جاهز للتثبيت» يفتح المثبت الداخلي، الذي يعيد التحقق ويسلم لمثبت النظام عند الضغط على Install.
5. **Later** يخفي هذا الإصدار حتى يظهر إصدار جديد؛ **What's new** يعمل أوفلاين بعد التحديث من الـ changelog المدمج، ومن **About → Release notes**.

## حدود واضحة

- الموديل في اللائحة **تلميح** ليس التزاماً — الشرائح والـ firmware تختلف، والتطبيق لا يدّعي وجود ثغرة قبل تجربتها.
- **لا هجوم PIN عبر الإنترنت** — قائمة PIN والتخمين عبر الإنترنت أُزيلا في 1.1.x. على USB، PBC WPS هو المسار الوحيد. في الهاتف الذي يملك صلاحيات الجذر، وضع Wi‑Fi الهاتف يضيف PixieDust: تبادلان WPS ثم استرجاع PIN أوفلاين بـ pixiewps.
- **لا تجاوز lockout** — محاولة PBC واحدة ثم يتوقف ويبلغ.
- **PMKID** يحتاج شبكة WPA2-PSK في 2.4 GHz التي تقدم PMKID فعلاً.
- **القناع (mask) محدود** بـ 10,000,000 مرشح؛ الهاتف أبطأ من GPU.
- **2.4 GHz فقط** في معظم المحولات الرخيصة — 5/6 GHz يتطلب المحولات المذكورة أعلاه؛ القنوات غير المدعومة تُرفض، لا تُزيف.
- **USB OTG دون root** — مسار USB يمر عبر المحول والتعريفات المدمجة. الجذر و `wpa_supplicant` الهاتف يُستخدمان فقط عند تفعيل وضع Wi‑Fi الهاتف في جهاز يملك صلاحيات الجذر؛ ليس كل الراديوهات الداخلية تدعم monitor mode، و PixieDust يحتاج supplicant مُبنى بدعم WPS.
- **لا يوجد ادعاء باختبار على جهاز حقيقي هنا** — ابْنِه وجرِّبْه على هاتفك، محولك، وشبكتك.

## أسئلة شائعة

<details>
<summary><strong>هل هذا قانوني؟</strong></summary>
فحص شبكتك الخاصة، أو شبكة لديك إذن كتابي لفحصها، هو الاستخدام المقصود. مهاجمة شبكة ليست ملكك غير قانوني في معظم الدول.
</details>

<details>
<summary><strong>لماذا الـ APK كبير؟</strong></summary>
يحتوي على Python 3.11 (Chaquopy)، libusb، المحرك، الـ firmware، pixiewps الأصلي، وأدوات الجذر (`tcpdump`)، وتفكك عند التثبيت.
</details>

<details>
<summary><strong>هل يحتاج إنترنت؟</strong></summary>
لا — المسح، الالتقاط، PMKID، الفحص، والكاسر يعملون أوفلاين. فقط فحص/تنزيل التحديث، قوائم الكلمات، ورفع OnlineHashCrack الاختياري هم من يلمسون الشبكة.
</details>

<details>
<summary><strong>هل تُرسل كلمات مروري؟</strong></summary>
لا. الهاندشيكات، PINs، وكلمات السر تبقى في التخزين الخاص بالتطبيق على الجهاز. لا يتم رفع أي شيء تلقائياً؛ الرفع الوحيد هو OnlineHashCrack الاختياري الذي تؤكده بنفسك (يرسل ملف الالتقاط الذي اخترته، ليس PINs ولا كلمات السر، إلى onlinehashcrack.com).
</details>

<details>
<summary><strong>هل يمكنني كسر التقاط من أداة أخرى؟</strong></summary>
نعم. افتح `.hc22000` مباشرة في الكاسر، أو استورد `.pcap` / `.pcapng` / `.cap` ودع المحول يجهزه.
</details>

## دعم المشروع

PixieCoreX مجاني ومستقل. إن أفادك، أي مبلغ يُقدَّر — انسخ عنواناً من محفظتك:

| العملة | العنوان |
|---|---|
| <img src="https://cdn.simpleicons.org/bitcoin/F7931A" width="18" height="18" alt="Bitcoin" /> **Bitcoin (BTC)** | `bc1qkcxl9wssq0ulfkapshupu6s4p9m9spyypgyudw` |
| <img src="https://cdn.simpleicons.org/ethereum/627EEA" width="18" height="18" alt="Ethereum" /> **Ethereum (ETH)** | `0x785D5A5a29FC25D7460095f8c09CEC4C6c10c8e0` |
| <img src="https://cdn.simpleicons.org/litecoin/345D9D" width="18" height="18" alt="Litecoin" /> **Litecoin (LTC)** | `ltc1qpsn499zgzu9sqap67w8l4vumjlda3mk7gnrnfc` |
| <img src="https://cdn.simpleicons.org/solana/9945FF" width="18" height="18" alt="Solana" /> **Solana (SOL)** | `8xnMikxK2SADx4ZAo46WRZ6cMZ2gdLjhegNi1PBuf1oe` |
| <img src="docs/icons/tron.png" width="18" height="18" alt="Tron" /> **Tron (TRX)** | `TXUYnmCwXAXV7HRntyKzkkrZSDRaBVTFzK` |
| <img src="https://cdn.simpleicons.org/tether/26A17B" width="18" height="18" alt="Tether" /> **USDT (TRC20)** | `TDaku4eHSeTWAGYEJWUKj3ujXuYFg5u6Ve` |

العناوين للمعلومة فقط — PixieCoreX لا يطلب أبداً دفعاً لفتح أي ميزة. للتواصل: [t.me/PixieDustapp](https://t.me/PixieDustapp)

## الكود والرخصة

الكود الكامل، تعليمات البناء، ملاحظات الإصدار، والـ APK الموقّع: **https://github.com/mohadexter/PixieCoreX**

GPL-2.0 — Java/XML للواجهة، Python للمحرك، libusb للراديو. USB OTG دون root؛ root اختياري فقط لوضع Wi‑Fi الهاتف. انظر [LICENSE](LICENSE) و [NOTICE](NOTICE).

</div>
