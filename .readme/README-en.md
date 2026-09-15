<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <p>
    <picture>
      <source srcset="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/app/src/main/res/mipmap-night/ic_launcher.png?raw=true" media="(prefers-color-scheme: dark)" />
      <img src="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/app/src/main/res/mipmap/ic_launcher.png?raw=true" alt="autojs6-plugin-rapid-ocr-pp-ocrv3-ic-launcher" border="0" width="128" />
    </picture>
  </p>

  <p>Rapid OCR PP-OCRv3 Mobile text recognition plugin for AutoJs6</p>

  <p>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/releases"><img alt="GitHub release (latest by date)" src="https://img.shields.io/github/v/release/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3?label=Release"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/issues"><img alt="GitHub closed issues" src="https://img.shields.io/github/issues/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3?color=A24232&label=Issues"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/LICENSE"><img alt="GitHub License" src="https://img.shields.io/github/license/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3?color=534BAE&label=License"/></a>
  </p>
</div>

******

### Languages

******

Current README.md supports the following languages:

- [简体中文 [zh-Hans]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-zh-Hans.md)
- [繁體中文 (香港) [zh-Hant-HK]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-zh-Hant-HK.md)
- [繁體中文 (台灣) [zh-Hant-TW]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-zh-Hant-TW.md)
- English [en] # current
- [Français [fr]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-fr.md)
- [Español [es]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-es.md)
- [日本語 [ja]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-ja.md)
- [한국어 [ko]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-ko.md)
- [Русский [ru]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-ru.md)
- [العربية [ar]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-ar.md)

******

### Introduction

******

The AutoJs6 Rapid OCR (PP-OCRv3 Mobile) plugin adds local optical character recognition powered by Rapid OCR, with support for screenshots, local image files, and raw image input.

******

### Features

******

- Provides the `rapid-ocr-pp-ocrv3` plugin service, with plugin ID `rapid-ocr-pp-ocrv3`.
- Supports `ocr.rapid.recognizeText(image)` and `ocr.rapid.detect(image)` in AutoJs6.
- Supports screenshots, local image files, and raw ARGB_8888 image input.
- Text detection results include recognized text, confidence scores, and bounding boxes.
- Plugin information, instructions, README, and CHANGELOG support Spanish/French/Russian/Arabic/Japanese/Korean/English/Simplified Chinese/Hong Kong Traditional Chinese/Taiwan Traditional Chinese.
- Bundles PP-OCRv3 Mobile ONNX CPU models from RapidOcrOnnx 1.2.2 and runs them with ONNX Runtime 1.21.1 and OpenCV Mobile 4.8.0.
- Images may contain at most 16777216 pixels; raw image buffers are limited to 64 MiB
- Encoded image input is limited to 64 MiB and supports file descriptors and pipes

******

### Usage

******

Recognize text content in a screenshot:

```js
let capt = images.captureScreen();
let texts = ocr.rapid.recognizeText(capt);
console.log(texts.join("\n"));
```

Recognize text content in a local image file, using `test.png` as an example:

```js
let img = images.read("test.png");
let results = ocr.rapid.detect(img);
console.log(results);
```

Shortcut forms are also available:

```js
ocr.rapid.recognizeText();
ocr.rapid("test.png");
```

******

### API Methods

******

Common OCR APIs include:

```text
ocr.rapid.recognizeText(image)
ocr.rapid.detect(image)
ocr.rapid(image)
ocr.rapid.recognizeText()
ocr.rapid()
```

`ocr.rapid()` recognizes the current screenshot by default, and `ocr.rapid(path)` recognizes a local image file.

******

### Release History

******

# v1.0.4

###### 2026/09/13

* `Fix` JNI local references accumulated when converting many text blocks, potentially overflowing the reference table on Android 7.x _[`issue #575`](http://issues.autojs6.com/575)_
* `Fix` Native buffers and temporary JNI references retained during initialization string conversion, and incorrect handling of empty strings _[`issue #575`](http://issues.autojs6.com/575)_
* `Fix` Plugin center version and ABI information matches the installed plugin APK
* `Fix` Encoded image input is limited to 64 MiB and supports file descriptors and pipes
* `Fix` Version dates use a consistent English format
* `Improvement` Validate release APK versions, signing and the complete variant set before creating download artifacts
* `Improvement` Images may contain at most 16777216 pixels; raw image buffers are limited to 64 MiB
* `Improvement` Extend native ABI packaging and plugin metadata to arm64-v8a, armeabi-v7a, x86 and x86_64, with matching universal and per-ABI APKs

# v1.0.3

###### 2026/09/12

* `Fix` Incorrect recognized text after plugin service recreation or repeated engine initialization caused by appending the OCR dictionary again
* `Fix` Old ONNX sessions retained during reinitialization and races between initialization and recognition in the same process

# v1.0.2

###### 2026/09/12

* `Fix` Fixed the missing `libc++_shared.so` in the packaged native libraries: CMake now uses the `c++_shared` STL explicitly so AGP bundles the NDK r28.2 libc++ for all 4 ABIs, and the OCR engine loads again on 16 KB page size devices
* `Fix` The `clean` task failed when the Rapid OCR native dependency cleanup flag was not initialized
* `Improvement` Synced the OpenCV 4.8.0 native library to the NDK r28c (Clang 19.0.1) rebuild (donor: AutoJs6-Plugin-OpenCV); `libopencv_java4.so` for all 4 ABIs keeps 16 KB `PT_LOAD` alignment and ships with a provenance manifest

##### For more release history, see

* [CHANGELOG-en.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/app/src/main/assets/doc/CHANGELOG-en.md)

******

### Build

******

```powershell
.\gradlew.bat :app:assembleDebug
```

Release build:

```powershell
.\gradlew.bat :app:assembleRelease
```

Build parameters come from `version.properties`, with current min SDK 24 and target SDK 36.

******

### Resource Layout

******

```text
.readme/lang_*.json
.changelog/lang_*.json
.python/generate_markdown.py
app/src/main/assets/doc/CHANGELOG*.md
app/src/main/res/values-*/strings.xml
app/src/main/res/raw-*/plugin_instruction.md
```

`strings.xml` provides localized plugin descriptions; `plugin_instruction.md` provides plugin instructions shown by the host. README and CHANGELOG are generated by `.python/generate_markdown.py` from JSON source files.

******

### Links

******

- AutoJs6 OCR docs: https://docs.autojs6.com/#/ocr
- Rapid OCR official project: https://github.com/RapidAI/RapidOCR
- RapidOcrOnnx official project: https://github.com/RapidAI/RapidOcrOnnx
- OpenCV Mobile project: https://github.com/nihui/opencv-mobile


[16 KB page alignment and build verification](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/docs/16kb.md)
