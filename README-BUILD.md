# Pixie Dust — دليل البناء

هذا المشروع تطبيق Android أصلي مكتوب بـ **Java** (بدون Kotlin ولا Compose)، ويعتمد
داخل التطبيق على محرك **Python** مضمّن عبر **Chaquopy**. الواجهة كلها views عادية،
والراديو كيتكلّم على المحوّل مباشرة عبر `libusb` — بلا root وبلا `wpa_supplicant`.

- Package / applicationId: `ma.pixiedust.app`
- Version: `1.1.1` (versionCode `19`) — المرجع الوحيد هو `app/build.gradle.kts`
- minSdk `24` / targetSdk `36` / compileSdk `36`
- ABIs: `arm64-v8a` + `armeabi-v7a` فقط (بلا x86، بلا محاكي)
- اللغات: English / Français / العربية / Español / Português / Русский / 中文 / Türkçe /
  Deutsch / Italiano / 日本語 / Bahasa Indonesia
- إذن `INTERNET` موجود فقط للتحقق الاختياري من التحديث وتحميل قوائم الكلمات؛ لا تتبّع ولا حساب

> **ملاحظة:** `versionCode` و`versionName` لازم يتطابقو مع `docs/update.json`؛
> إذا اختلفو، التحديث داخل التطبيق ما غاديش يبان للمستخدم.

---

## 1. المتطلبات

| المكوّن | النسخة المطلوبة |
|---|---|
| JDK | JDK 17 أو أحدث (المشروع كيُبنى بـ 21) |
| Android SDK | platform 36 + build-tools 36.0.0 |
| Python | **Python 3.11 بالضبط** — Chaquopy 17.2 لا يدعم غير 3.11 على `armeabi-v7a` |
| Gradle | wrapper مضمّن في المشروع (9.3.1) — ما تحتاجش تنزّلو |

حط المسار ديال الـ SDK في `local.properties`:

```properties
sdk.dir=C:/Android/Sdk
```

إذا كان Python 3.11 ماشي في الـ `PATH` على Windows، المشروع كيلقاه تلقائياً من
`app/build.gradle.kts`:

```kotlin
listOf("C:/Python311/python.exe", ...).firstOrNull { File(it).exists() }?.let { buildPython(it) }
```

إذا بدّلت المسار، غادي يطلع ليك الخطأ `Couldn't find Python 3.11`.

---

## 2. البناء (Windows)

```powershell
$env:JAVA_HOME="C:\Java\jdk-21"
$env:PATH="C:\Python311;C:\Python311\Scripts;$env:PATH"
Set-Location "C:\path\to\PixieCoreX"

# release
.\gradlew.bat :app:assembleRelease

# debug (توقيع تطويري)
.\gradlew.bat :app:assembleDebug
```

على Linux / macOS نفس الشي بلا `.bat`:

```bash
export JAVA_HOME=/path/to/jdk-21
./gradlew :app:assembleRelease
```

مكان الـ APK:

```
app/build/outputs/apk/release/app-release.apk
```

البناء الأول بطيء: كينزّل Gradle وAndroid dependencies ويحضّر Python 3.11 — توقّع
من 10 دقايق فما فوق. البناءات اللي من بعد كتكون أسرع بزاف (1–3 دقايق).

---

## 3. التوقيع (release)

التوقيع كيتقرا من `keystore.properties` أو من متغيّرات البيئة (والملف ماشي فـ git):

```properties
storeFile=pixie-release.jks
storePassword=...
keyAlias=pixiedust
keyPassword=...
```

أو من الـ CI: `KEYSTORE_PATH`, `STORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`.

إعدادات المشروع الأصلية:

- keystore: `pixie-release.jks` (RSA 4096، صلاحية 10000 يوم)
- alias: `pixiedust`
- كلمة السر: محفوظة في `keystore.properties` أو في `KEYSTORE-INFO.txt`، خارج الـ APK

> **مهم:** إذا ما كانش `pixie-release.jks`، البناء كيكمل ولكن الـ APK كيخرج
> **غير موقّع** ولن يتثبّت. أي نسخة تنشرها لازم تكون موقّعة بنفس الشهادة،
> وإلا المستخدم غادي يضطر يحذف التطبيق باش يحدّثو.

---

## 4. التحقق من الـ APK

```powershell
$bt="C:\Android\Sdk\build-tools\36.0.0"
& "$bt\apksigner.bat" verify --print-certs --verbose app\build\outputs\apk\release\app-release.apk
& "$bt\aapt2.exe" dump badging app\build\outputs\apk\release\app-release.apk
```

شنو خاصك تشوف:

- `Verifies` و`Verified using v2 scheme (APK Signature Scheme v2): true`
- package `ma.pixiedust.app`، versionCode `19`، versionName `1.1.1`
- `native-code: 'arm64-v8a' 'armeabi-v7a'`
- locales فيهم `en`, `fr`, `ar`, `es`, `pt`, `ru`, `zh-CN`, `tr`, `de`, `it`, `ja`, `id`

وزيد تحقّق بلي نفس الـ SHA-256 اللي كيتوزّع مع الإصدار:

```powershell
Get-FileHash app\build\outputs\apk\release\app-release.apk -Algorithm SHA256
```

---

## 5. بنية المشروع

```
app/src/main/java/ma/pixiedust/app/
  PixieApp.java              Application: تهيئة Python والـ singletons
  core/Data.java             نماذج البيانات (AccessPoint, Verify, Crack, Handshake)
  core/Prefs.java            SharedPreferences + إعدادات المستخدم
  core/Bridge.java           جسر Java ↔ pixie_android.bridge
  core/Repo.java             مسارات التخزين + MediaStore / SAF
  core/PixieError.java       أكواد الأخطاء (مثل no_m1)
  core/WpaCracker.java       التحقق من كلمة السر عبر libwpa (JNI) + StopFlag
  core/ApkVerifier.java      SHA-256 + التحقق من شهادة الـ APK
  core/Update*.java          قناة التحديث الاختيارية (checker/downloader/flow/receiver)
  core/HistoryStore.java     سجل النتائج المحلي
  core/KnownModels.java      قاعدة الراوترات المعروفة (offline)
  usb/UsbOtg.java            فتح OTG + file descriptor
  usb/Adapters.java          قاعدة المحوّلات المدعومة
  service/AttackService.java خدمة أمامية + wake lock
  ui/*.java                  Scan, Handshake, Pmkid, Crack, Convert, HashTool, Tools,
                             History, Settings, Drivers, About, Result, …
app/src/main/python/         المحرك: pixie, pixie_android, wifit3
  pixie/live.py              الاستقبال M1–M3 والمصافحة على مستوى الإطار
  pixie_android/bridge.py    الجسر JSON بين Python وJava
  pixie_android/libusb_fd.py libusb على fd (حلّ قيود configuration في Android)
```

كل حاجة كتمشي فـ `Repo` (listener + handler على الـ main thread)؛ المحرك كيخدم فـ
thread منفصل، والـ UI ما كيتبلوكاش أثناء USB.

---

## 6. قواعد التصميم والسلامة

- **1.1.x ما كيديرش هجوم PIN.** الفحص كيتكوّن من ثلاث خطوات فقط: PBC WPS،
  كشف SSID مخفي، وفحص evil twin. لا تخمين PIN عبر الشبكة، لا deauth flood،
  لا root، لا `wpa_supplicant`.
- **محاولة واحدة لكل جلسة** فـ PBC WPS، والنتيجة إما PSK أو فشل صريح بلا مبالغة.
- **deauth محدود** كيتستعمل غير داخل التقاط المصافحة (حتى 3 عملاء × 3 جولات،
  دفعات ≤ 4)، وواجهة الاستقبال كتبان فيه الحالة.
- **موافقة صريحة** (Disclaimer) قبل أول إطار كيتصدّر، مع تذكير بالاستخدام القانوني.
- **بلا تتبّع:** لا حساب، لا telemetry، لا رفع لأي مصافحة أو كلمة سر. الشبكة
  كتستعمل غير للتحقق من التحديث وتحميل قوائم الكلمات.
- **التحقق قبل الحفظ:** المصافحة كتتحقق قبل ما يتحفظ الـ pcap؛ و`no_m1` كتعني
  بلي الـ AP ما بعتش رسالة M1 — يعني غالباً WPS مطفي، ماشي PIN غالط.
- **لا كلمة سر على الشاشة بلا سبب:** الـ PSK كتبان غير عند نتيجة مؤكدة، مع زر Copy.
- **تاريخ محلي فقط:** الملفات كتبقى في `Download/…` والسجل في التطبيق؛ لا مشاركة تلقائية.
- **pcap نظيف:** الملف كيتحفظ فقط بعد التأكد من اكتمال المصافحة، وبنفس الصيغة
  اللي كتقبلها `hcxpcapngtool` و`hashcat -m 22000`.

---

## 7. حدود معروفة

- **الجهاز خاصو يدعم USB OTG**، والمحوّل خاصو يكون في لائحة `Adapters.java`.
  حتى مع محوّل مدعوم، بعض الهواتف كتحدّد التيار فـ RF وكيخيب الاتصال.
- **PixieDust** كيستغل ضعف PRNG؛ الراوترات المحدّثة ما كتتأثرش — التطبيق ما كيوعدش بالنجاح.
- **WPS خاصو يكون مفعّل** فـ الراوتر؛ بزاف من الراوترات الجديدة كتجيبو مطفي من المصنع.
- **التحقق من المصافحة صارم**: ملف ناقص كيترفض، حتى إذا كان صالح جزئياً.
- **linktype 105**: بعض الملفات كتحتاج تحويل بـ `hcxpcapngtool` قبل `hashcat -m 22000`.
- **الخصوصية:** أي حاجة كتسالا فـ الهاتف؛ ما كاينش سيرفر كيجمع النتائج. السجل محلي
  وكيتحيّد من Settings، وكيتضمّن ما حفظت فيه فقط.
- **حجم الـ APK حوالي 33 MB** حيت كيضمّ Python 3.11 والـ firmware ديال المحوّلات.
- **ARM فقط**: ما كاينش x86 ولا محاكي.

---

## 8. الرخصة

GPL-2.0. شوف `LICENSE` و`NOTICE` للتفاصيل، خصوصاً الأجزاء اللي جاية من
`wifit3` (GPL-2.0) و`pixiewps` (GPL-3.0) و`libusb` (LGPL-2.1).

---

اقرا زيد: [README.md](README.md) للنظرة العامة، و[ARTICLE.md](ARTICLE.md)
للمقال التقني الكامل.
