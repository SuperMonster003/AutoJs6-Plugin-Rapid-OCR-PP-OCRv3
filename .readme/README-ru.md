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
- Включает модели ONNX для CPU PP-OCRv3 Mobile из RapidOcrOnnx 1.2.2, работающие на ONNX Runtime 1.14.0 и OpenCV Mobile 4.5.3.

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

# v1.0.2

###### 2026/09/12

* `Исправлено` Исправлено отсутствие `libc++_shared.so` в упакованных нативных библиотеках: CMake теперь явно использует STL `c++_shared`, AGP упаковывает libc++ из NDK r28.2 для всех 4 ABI, и движок OCR снова загружается на устройствах со страницами 16 КБ
* `Исправлено` Сбой задачи `clean` при неинициализированном флаге очистки нативных зависимостей Rapid OCR
* `Улучшено` Нативная библиотека OpenCV 4.8.0 синхронизирована с пересборкой NDK r28c (Clang 19.0.1) (донор: AutoJs6-Plugin-OpenCV); `libopencv_java4.so` для всех 4 ABI сохраняет выравнивание `PT_LOAD` 16 КБ и поставляется с манифестом provenance

# v1.0.1

###### 2026/09/11

* `Исправлено` Сбой при последовательном использовании Paddle OCR и Rapid OCR в одном упакованном приложении
* `Улучшено` Проверка выравнивания страниц 16 KB для 64-битных нативных библиотек при сборке, включая контракт manifest и отчеты JSON
* `Зависимость` Обновлен ONNX Runtime (com.microsoft.onnxruntime:onnxruntime-android) с версии 1.14.0 -> 1.21.1
* `Зависимость` Обновление версии OpenCV с 4.5.3 до 4.8.0

# v1.0.0

###### 2026/09/01

* `Добавлено` Сервис плагина Rapid OCR (PP-OCRv3 Mobile), с ID плагина `rapid-ocr-pp-ocrv3`, движком `rapid-ocr` и вариантом `pp-ocrv3`
* `Добавлено` Поддержка обнаружения и вызова плагина через общее действие OCR AIDL `org.autojs.plugin.PADDLE_OCR`
* `Добавлено` Поддержка распознавания текста `ocr.rapid.recognizeText(image)` и обнаружения текста `ocr.rapid.detect(image)` для снимков экрана, локальных файлов изображений и необработанного ввода ARGB_8888
* `Добавлено` Результаты обнаружения текста содержат распознанный текст, оценки уверенности и ограничивающие рамки
* `Добавлено` Включает модели ONNX для CPU PP-OCRv3 Mobile из RapidOcrOnnx 1.2.2, работающие на ONNX Runtime 1.14.0 и OpenCV Mobile 4.5.3
* `Добавлено` Многоязычные ресурсы для информации о плагине, инструкций, README и CHANGELOG: испанский/французский/русский/арабский/японский/корейский/английский/упрощенный китайский/традиционный китайский Гонконга/традиционный китайский Тайваня
* `Улучшено` Поддержка сборок APK по ABI, включая `arm64-v8a`/`armeabi-v7a`/`x86_64` и пакет `universal`
* `Улучшено` Передача списка поддерживаемых ABI в информации о среде выполнения плагина
* `Улучшено` Имена файлов APK выпуска включают имя проекта, номер версии и вариант ABI
* `Улучшено` Дополнительная задача копирует APK выпуска в отдельный каталог и добавляет дайджест CRC32 к каждому имени файла
* `Улучшено` Унифицировать оформление README и управление версиями платформы Gradle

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
