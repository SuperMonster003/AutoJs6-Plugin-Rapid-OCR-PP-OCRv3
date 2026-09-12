<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <p>
    <picture>
      <source srcset="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/app/src/main/res/mipmap-night/ic_launcher.png?raw=true" media="(prefers-color-scheme: dark)" />
      <img src="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/app/src/main/res/mipmap/ic_launcher.png?raw=true" alt="autojs6-plugin-rapid-ocr-pp-ocrv3-ic-launcher" border="0" width="128" />
    </picture>
  </p>

  <p>إضافة Rapid OCR PP-OCRv3 Mobile للتعرف على النصوص في AutoJs6</p>

  <p>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/releases"><img alt="GitHub release (latest by date)" src="https://img.shields.io/github/v/release/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3?label=Release"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/issues"><img alt="GitHub closed issues" src="https://img.shields.io/github/issues/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3?color=A24232&label=Issues"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/LICENSE"><img alt="GitHub License" src="https://img.shields.io/github/license/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3?color=534BAE&label=License"/></a>
  </p>
</div>

******

### اللغات

******

يدعم README.md الحالي اللغات التالية:

- [简体中文 [zh-Hans]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-zh-Hans.md)
- [繁體中文 (香港) [zh-Hant-HK]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-zh-Hant-HK.md)
- [繁體中文 (台灣) [zh-Hant-TW]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-zh-Hant-TW.md)
- [English [en]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-en.md)
- [Français [fr]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-fr.md)
- [Español [es]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-es.md)
- [日本語 [ja]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-ja.md)
- [한국어 [ko]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-ko.md)
- [Русский [ru]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-ru.md)
- العربية [ar] # الحالي

******

### مقدمة

******

تضيف إضافة Rapid OCR (PP-OCRv3 Mobile) إلى AutoJs6 التعرف الضوئي المحلي على الحروف بواسطة Rapid OCR, مع دعم لقطات الشاشة, وملفات الصور المحلية, وإدخال الصور الخام.

******

### الميزات

******

- يوفر خدمة المكون الإضافي `rapid-ocr-pp-ocrv3`, مع معرف المكون الإضافي `rapid-ocr-pp-ocrv3`.
- يدعم `ocr.rapid.recognizeText(image)` و `ocr.rapid.detect(image)` في AutoJs6.
- يدعم لقطات الشاشة, وملفات الصور المحلية, وإدخال صور ARGB_8888 الخام.
- تتضمن نتائج اكتشاف النص النص المتعرف عليه, ودرجات الثقة, ومربعات الإحاطة.
- تدعم معلومات المكون الإضافي, والتعليمات, و README, و CHANGELOG الإسبانية/الفرنسية/الروسية/العربية/اليابانية/الكورية/الإنجليزية/الصينية المبسطة/الصينية التقليدية في هونغ كونغ/الصينية التقليدية في تايوان.
- يتضمن نماذج PP-OCRv3 Mobile ONNX للمعالج من RapidOcrOnnx 1.2.2, ويشغلها باستخدام ONNX Runtime 1.14.0 و OpenCV Mobile 4.5.3.

******

### الاستخدام

******

التعرف على المحتوى النصي في لقطة شاشة:

```js
let capt = images.captureScreen();
let texts = ocr.rapid.recognizeText(capt);
console.log(texts.join("\n"));
```

التعرف على المحتوى النصي في ملف صورة محلي, باستخدام `test.png` كمثال:

```js
let img = images.read("test.png");
let results = ocr.rapid.detect(img);
console.log(results);
```

تتوفر أيضا صيغ مختصرة:

```js
ocr.rapid.recognizeText();
ocr.rapid("test.png");
```

******

### طرق API

******

تشمل واجهات OCR الشائعة:

```text
ocr.rapid.recognizeText(image)
ocr.rapid.detect(image)
ocr.rapid(image)
ocr.rapid.recognizeText()
ocr.rapid()
```

يتعرف `ocr.rapid()` افتراضيا على لقطة الشاشة الحالية, ويتعرف `ocr.rapid(path)` على ملف صورة محلي.

******

### سجل الإصدارات

******

# v1.0.2

###### 2026/09/12

* `إصلاح` إصلاح غياب `libc++_shared.so` من المكتبات الأصلية المضمنة: يستخدم CMake الآن مكتبة STL `c++_shared` صراحةً بحيث يضمّن AGP مكتبة libc++ من NDK r28.2 لجميع ABI الأربعة, ويعود محرك OCR للتحميل على الأجهزة ذات صفحات 16 كيلوبايت
* `إصلاح` فشل مهمة `clean` عندما لم تتم تهيئة خيار تنظيف التبعيات الأصلية لـ Rapid OCR
* `تحسين` مزامنة مكتبة OpenCV 4.8.0 الأصلية مع إعادة بناء NDK r28c (Clang 19.0.1) (المصدر: AutoJs6-Plugin-OpenCV); تحافظ `libopencv_java4.so` لجميع ABI الأربعة على محاذاة `PT_LOAD` بحجم 16 كيلوبايت وتأتي مع بيان provenance

# v1.0.1

###### 2026/09/11

* `إصلاح` تعطل عند استخدام Paddle OCR و Rapid OCR بالتتابع في التطبيق المعبأ نفسه
* `تحسين` التحقق أثناء البناء من محاذاة صفحات 16 KB للمكتبات الأصلية ذات 64 بت, مع فحص عقد manifest وتقارير JSON
* `اعتماد` ترقية ONNX Runtime (com.microsoft.onnxruntime:onnxruntime-android) من الاصدار 1.14.0 -> 1.21.1
* `اعتماد` ترقية إصدار OpenCV من 4.5.3 إلى 4.8.0

# v1.0.0

###### 2026/09/01

* `إضافة` خدمة المكون الإضافي Rapid OCR (PP-OCRv3 Mobile), مع معرف المكون الإضافي `rapid-ocr-pp-ocrv3`, والمحرك `rapid-ocr`, والمتغير `pp-ocrv3`
* `إضافة` دعم اكتشاف المكون الإضافي واستدعائه عبر إجراء OCR AIDL المشترك `org.autojs.plugin.PADDLE_OCR`
* `إضافة` دعم التعرف على النص `ocr.rapid.recognizeText(image)` واكتشاف النص `ocr.rapid.detect(image)` للقطات الشاشة, وملفات الصور المحلية, وإدخال صور ARGB_8888 الخام
* `إضافة` تتضمن نتائج اكتشاف النص النص المتعرف عليه, ودرجات الثقة, ومربعات الإحاطة
* `إضافة` يتضمن نماذج PP-OCRv3 Mobile ONNX للمعالج من RapidOcrOnnx 1.2.2, ويشغلها باستخدام ONNX Runtime 1.14.0 و OpenCV Mobile 4.5.3
* `إضافة` موارد متعددة اللغات لمعلومات المكون الإضافي, والتعليمات, و README, و CHANGELOG: الإسبانية/الفرنسية/الروسية/العربية/اليابانية/الكورية/الإنجليزية/الصينية المبسطة/الصينية التقليدية في هونغ كونغ/الصينية التقليدية في تايوان
* `تحسين` دعم بناء APK حسب ABI, بما في ذلك `arm64-v8a`/`armeabi-v7a`/`x86_64` وحزمة `universal`
* `تحسين` الإبلاغ عن قائمة ABI المدعومة في معلومات وقت تشغيل المكون الإضافي
* `تحسين` تتضمن أسماء ملفات APK المنشورة اسم المشروع, ورقم الإصدار, ومتغير ABI
* `تحسين` توفير مهمة إضافية تنسخ ملفات APK المنشورة إلى دليل منفصل وتضيف ملخص CRC32 إلى اسم كل ملف
* `تحسين` توحيد تخطيط README وطريقة إدارة إصدارات منصة Gradle

##### لمزيد من سجل الإصدارات, راجع

* [CHANGELOG-ar.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/app/src/main/assets/doc/CHANGELOG-ar.md)

******

### البناء

******

```powershell
.\gradlew.bat :app:assembleDebug
```

بناء Release:

```powershell
.\gradlew.bat :app:assembleRelease
```

تأتي معلمات البناء من `version.properties`, مع حد SDK أدنى حالي 24 و SDK هدف 36.

******

### هيكل الموارد

******

```text
.readme/lang_*.json
.changelog/lang_*.json
.python/generate_markdown.py
app/src/main/assets/doc/CHANGELOG*.md
app/src/main/res/values-*/strings.xml
app/src/main/res/raw-*/plugin_instruction.md
```

يوفر `strings.xml` أوصاف المكون الإضافي المترجمة; ويوفر `plugin_instruction.md` تعليمات المكون الإضافي التي يعرضها المضيف. يتم توليد README و CHANGELOG بواسطة `.python/generate_markdown.py` من ملفات JSON المصدرية.

******

### روابط

******

- وثائق AutoJs6 OCR: https://docs.autojs6.com/#/ocr
- مشروع Rapid OCR الرسمي: https://github.com/RapidAI/RapidOCR
- مشروع RapidOcrOnnx الرسمي: https://github.com/RapidAI/RapidOcrOnnx
- مشروع OpenCV Mobile: https://github.com/nihui/opencv-mobile


[16 KB page alignment and build verification](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/docs/16kb.md)
