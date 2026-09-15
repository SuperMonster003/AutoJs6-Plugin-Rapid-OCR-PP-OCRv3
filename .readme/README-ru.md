<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <p>
    <picture>
      <source srcset="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/app/src/main/res/mipmap-night/ic_launcher.png?raw=true" media="(prefers-color-scheme: dark)" />
      <img src="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/app/src/main/res/mipmap/ic_launcher.png?raw=true" alt="autojs6-plugin-rapid-ocr-pp-ocrv3-ic-launcher" border="0" width="128" />
    </picture>
  </p>

  <p>Плагин распознавания текста Rapid OCR PP-OCRv3 Mobile для AutoJs6</p>

  <p>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/releases"><img alt="GitHub release (latest by date)" src="https://img.shields.io/github/v/release/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3?label=Release"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/issues"><img alt="GitHub closed issues" src="https://img.shields.io/github/issues/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3?color=A24232&label=Issues"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/LICENSE"><img alt="GitHub License" src="https://img.shields.io/github/license/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3?color=534BAE&label=License"/></a>
  </p>
</div>

******

### Языки

******

Текущий README.md поддерживает следующие языки:

- [简体中文 [zh-Hans]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-zh-Hans.md)
- [繁體中文 (香港) [zh-Hant-HK]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-zh-Hant-HK.md)
- [繁體中文 (台灣) [zh-Hant-TW]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-zh-Hant-TW.md)
- [English [en]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-en.md)
- [Français [fr]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-fr.md)
- [Español [es]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-es.md)
- [日本語 [ja]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-ja.md)
- [한국어 [ko]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-ko.md)
- Русский [ru] # текущий
- [العربية [ar]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-ar.md)

******

### Введение

******

Плагин AutoJs6 Rapid OCR (PP-OCRv3 Mobile) добавляет локальное оптическое распознавание символов на базе Rapid OCR, с поддержкой снимков экрана, локальных файлов изображений и необработанного ввода изображений.

******

### Функции

******

- Предоставляет сервис плагина `rapid-ocr-pp-ocrv3`, с ID плагина `rapid-ocr-pp-ocrv3`.
- Поддерживает `ocr.rapid.recognizeText(image)` и `ocr.rapid.detect(image)` в AutoJs6.
- Поддерживает снимки экрана, локальные файлы изображений и необработанный ввод ARGB_8888.
- Результаты обнаружения текста содержат распознанный текст, оценки уверенности и ограничивающие рамки.
- Информация о плагине, инструкции, README и CHANGELOG поддерживают испанский/французский/русский/арабский/японский/корейский/английский/упрощенный китайский/традиционный китайский Гонконга/традиционный китайский Тайваня.
- Включает модели ONNX для CPU PP-OCRv3 Mobile из RapidOcrOnnx 1.2.2, работающие на ONNX Runtime 1.21.1 и OpenCV Mobile 4.8.0.
- Изображения могут содержать до 16777216 пикселей; размер буферов необработанных изображений ограничен 64 MiB
- Размер закодированного изображения ограничен 64 MiB с поддержкой файловых дескрипторов и каналов

******

### Примеры

******

Распознать текстовое содержимое на снимке экрана:

```js
let capt = images.captureScreen();
let texts = ocr.rapid.recognizeText(capt);
console.log(texts.join("\n"));
```

Распознать текстовое содержимое в локальном файле изображения, используя `test.png` как пример:

```js
let img = images.read("test.png");
let results = ocr.rapid.detect(img);
console.log(results);
```

Также доступны краткие формы:

```js
ocr.rapid.recognizeText();
ocr.rapid("test.png");
```

******

### Методы API

******

Распространенные OCR API включают:

```text
ocr.rapid.recognizeText(image)
ocr.rapid.detect(image)
ocr.rapid(image)
ocr.rapid.recognizeText()
ocr.rapid()
```

`ocr.rapid()` по умолчанию распознает текущий снимок экрана, а `ocr.rapid(path)` распознает локальный файл изображения.

******

### История выпусков

******

# v1.0.4

###### 2026/09/13

* `Исправлено` Накопление локальных ссылок JNI при преобразовании большого числа текстовых блоков, которое могло переполнить таблицу ссылок в Android 7.x _[`issue #575`](http://issues.autojs6.com/575)_
* `Исправлено` Сохранение нативных буферов и временных ссылок JNI при преобразовании строк во время инициализации, а также некорректная обработка пустых строк _[`issue #575`](http://issues.autojs6.com/575)_
* `Исправлено` Информация о версии и ABI в центре плагинов соответствует установленному APK
* `Исправлено` Размер закодированного изображения ограничен 64 MiB с поддержкой файловых дескрипторов и каналов
* `Исправлено` Даты версий используют единый английский формат
* `Улучшено` Проверка версий, подписей и полного набора вариантов APK перед подготовкой файлов для загрузки
* `Улучшено` Изображения могут содержать до 16777216 пикселей; размер буферов необработанных изображений ограничен 64 MiB
* `Улучшено` Расширение набора нативных ABI и метаданных плагина до arm64-v8a, armeabi-v7a, x86 и x86_64 с согласованными универсальными и отдельными APK для каждой ABI

# v1.0.3

###### 2026/09/12

* `Исправлено` Неверный распознанный текст после пересоздания службы или повторной инициализации движка из-за повторного добавления словаря OCR
* `Исправлено` Сохранение старых сессий ONNX при повторной инициализации и гонки между инициализацией и распознаванием в одном процессе

# v1.0.2

###### 2026/09/12

* `Исправлено` Исправлено отсутствие `libc++_shared.so` в упакованных нативных библиотеках: CMake теперь явно использует STL `c++_shared`, AGP упаковывает libc++ из NDK r28.2 для всех 4 ABI, и движок OCR снова загружается на устройствах со страницами 16 КБ
* `Исправлено` Сбой задачи `clean` при неинициализированном флаге очистки нативных зависимостей Rapid OCR
* `Улучшено` Нативная библиотека OpenCV 4.8.0 синхронизирована с пересборкой NDK r28c (Clang 19.0.1) (донор: AutoJs6-Plugin-OpenCV); `libopencv_java4.so` для всех 4 ABI сохраняет выравнивание `PT_LOAD` 16 КБ и поставляется с манифестом provenance

##### Дополнительную историю выпусков см.

* [CHANGELOG-ru.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/app/src/main/assets/doc/CHANGELOG-ru.md)

******

### Сборка

******

```powershell
.\gradlew.bat :app:assembleDebug
```

Сборка Release:

```powershell
.\gradlew.bat :app:assembleRelease
```

Параметры сборки берутся из `version.properties`, текущий min SDK 24 и target SDK 36.

******

### Структура ресурсов

******

```text
.readme/lang_*.json
.changelog/lang_*.json
.python/generate_markdown.py
app/src/main/assets/doc/CHANGELOG*.md
app/src/main/res/values-*/strings.xml
app/src/main/res/raw-*/plugin_instruction.md
```

`strings.xml` предоставляет локализованные описания плагина; `plugin_instruction.md` предоставляет инструкции плагина, отображаемые хостом. README и CHANGELOG генерируются `.python/generate_markdown.py` из исходных файлов JSON.

******

### Ссылки

******

- Документация AutoJs6 OCR: https://docs.autojs6.com/#/ocr
- Официальный проект Rapid OCR: https://github.com/RapidAI/RapidOCR
- Официальный проект RapidOcrOnnx: https://github.com/RapidAI/RapidOcrOnnx
- Проект OpenCV Mobile: https://github.com/nihui/opencv-mobile


[16 KB page alignment and build verification](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/docs/16kb.md)
