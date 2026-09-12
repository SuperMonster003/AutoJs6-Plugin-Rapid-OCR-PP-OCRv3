<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <p>
    <picture>
      <source srcset="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/app/src/main/res/mipmap-night/ic_launcher.png?raw=true" media="(prefers-color-scheme: dark)" />
      <img src="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/app/src/main/res/mipmap/ic_launcher.png?raw=true" alt="autojs6-plugin-rapid-ocr-pp-ocrv3-ic-launcher" border="0" width="128" />
    </picture>
  </p>

  <p>Complemento Rapid OCR PP-OCRv3 Mobile de reconocimiento de texto para AutoJs6</p>

  <p>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/releases"><img alt="GitHub release (latest by date)" src="https://img.shields.io/github/v/release/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3?label=Release"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/issues"><img alt="GitHub closed issues" src="https://img.shields.io/github/issues/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3?color=A24232&label=Issues"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/LICENSE"><img alt="GitHub License" src="https://img.shields.io/github/license/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3?color=534BAE&label=License"/></a>
  </p>
</div>

******

### Idiomas

******

El README.md actual admite los siguientes idiomas:

- [简体中文 [zh-Hans]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-zh-Hans.md)
- [繁體中文 (香港) [zh-Hant-HK]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-zh-Hant-HK.md)
- [繁體中文 (台灣) [zh-Hant-TW]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-zh-Hant-TW.md)
- [English [en]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-en.md)
- [Français [fr]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-fr.md)
- Español [es] # actual
- [日本語 [ja]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-ja.md)
- [한국어 [ko]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-ko.md)
- [Русский [ru]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-ru.md)
- [العربية [ar]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-ar.md)

******

### Introducción

******

El complemento AutoJs6 Rapid OCR (PP-OCRv3 Mobile) agrega reconocimiento óptico local de caracteres basado en Rapid OCR, con soporte para capturas de pantalla, archivos de imagen locales y entrada de imagen sin procesar.

******

### Funciones

******

- Proporciona el servicio de complemento `rapid-ocr-pp-ocrv3`, con ID de complemento `rapid-ocr-pp-ocrv3`.
- Admite `ocr.rapid.recognizeText(image)` y `ocr.rapid.detect(image)` en AutoJs6.
- Admite capturas de pantalla, archivos de imagen locales y entrada de imagen ARGB_8888 sin procesar.
- Los resultados de detección incluyen texto reconocido, puntuaciones de confianza y cuadros delimitadores.
- La información del complemento, las instrucciones, README y CHANGELOG admiten español/francés/ruso/árabe/japonés/coreano/inglés/chino simplificado/chino tradicional de Hong Kong/chino tradicional de Taiwán.
- Incluye modelos ONNX de CPU PP-OCRv3 Mobile de RapidOcrOnnx 1.2.2, ejecutados con ONNX Runtime 1.14.0 y OpenCV Mobile 4.5.3.

******

### Uso

******

Reconocer el contenido de texto en una captura de pantalla:

```js
let capt = images.captureScreen();
let texts = ocr.rapid.recognizeText(capt);
console.log(texts.join("\n"));
```

Reconocer el contenido de texto en un archivo de imagen local, usando `test.png` como ejemplo:

```js
let img = images.read("test.png");
let results = ocr.rapid.detect(img);
console.log(results);
```

También hay formas abreviadas disponibles:

```js
ocr.rapid.recognizeText();
ocr.rapid("test.png");
```

******

### Métodos API

******

Las API OCR comunes incluyen:

```text
ocr.rapid.recognizeText(image)
ocr.rapid.detect(image)
ocr.rapid(image)
ocr.rapid.recognizeText()
ocr.rapid()
```

`ocr.rapid()` reconoce la captura de pantalla actual de forma predeterminada, y `ocr.rapid(path)` reconoce un archivo de imagen local.

******

### Historial de versiones

******

# v1.0.2

###### 2026/09/12

* `Corrección` Corregida la ausencia de `libc++_shared.so` en las bibliotecas nativas empaquetadas: CMake usa ahora explícitamente la STL `c++_shared`, AGP incluye la libc++ del NDK r28.2 para las 4 ABI y el motor OCR vuelve a cargarse en dispositivos con páginas de 16 KB
* `Corrección` El comando `clean` fallaba cuando no se inicializaba la opción de limpieza de las dependencias nativas de Rapid OCR
* `Mejora` Sincronizada la biblioteca nativa OpenCV 4.8.0 con la reconstrucción NDK r28c (Clang 19.0.1) (donante: AutoJs6-Plugin-OpenCV); `libopencv_java4.so` de las 4 ABI mantiene la alineación `PT_LOAD` de 16 KB e incluye un manifiesto de provenance

# v1.0.1

###### 2026/09/11

* `Corrección` Un cierre inesperado al usar Paddle OCR y Rapid OCR consecutivamente en la misma aplicación empaquetada
* `Mejora` Verificación de compilación de la alineación de páginas de 16 KB en bibliotecas nativas de 64 bits, con controles del contrato manifest e informes JSON
* `Dependencia` Actualizacion de ONNX Runtime (com.microsoft.onnxruntime:onnxruntime-android) version 1.14.0 -> 1.21.1
* `Dependencia` Actualización de versión de OpenCV de 4.5.3 a 4.8.0

# v1.0.0

###### 2026/09/01

* `Nuevo` Servicio de complemento Rapid OCR (PP-OCRv3 Mobile), con ID de complemento `rapid-ocr-pp-ocrv3`, motor `rapid-ocr` y variante `pp-ocrv3`
* `Nuevo` Soporte para descubrir e invocar el complemento mediante la acción AIDL OCR compartida `org.autojs.plugin.PADDLE_OCR`
* `Nuevo` Soporte para reconocimiento de texto `ocr.rapid.recognizeText(image)` y detección de texto `ocr.rapid.detect(image)` en capturas de pantalla, archivos de imagen locales y entrada de imagen ARGB_8888 sin procesar
* `Nuevo` Los resultados de detección incluyen texto reconocido, puntuaciones de confianza y cuadros delimitadores
* `Nuevo` Incluye modelos ONNX de CPU PP-OCRv3 Mobile de RapidOcrOnnx 1.2.2, ejecutados con ONNX Runtime 1.14.0 y OpenCV Mobile 4.5.3
* `Nuevo` Recursos multilingües para información del complemento, instrucciones, README y CHANGELOG: español/francés/ruso/árabe/japonés/coreano/inglés/chino simplificado/chino tradicional de Hong Kong/chino tradicional de Taiwán
* `Mejora` Soporte para compilaciones APK por ABI, incluidos `arm64-v8a`/`armeabi-v7a`/`x86_64` y un paquete `universal`
* `Mejora` Informe de las variantes ABI compatibles en la información de ejecución del complemento
* `Mejora` Los nombres de archivo APK de publicación incluyen nombre del proyecto, número de versión y variante ABI
* `Mejora` Tarea adicional que copia los APK de publicación en un directorio separado y agrega un resumen CRC32 a cada nombre de archivo
* `Mejora` Unificar el diseño del README y la gestión de versiones de la plataforma Gradle

##### Para más historial de versiones, consulta

* [CHANGELOG-es.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/app/src/main/assets/doc/CHANGELOG-es.md)

******

### Compilación

******

```powershell
.\gradlew.bat :app:assembleDebug
```

Compilación Release:

```powershell
.\gradlew.bat :app:assembleRelease
```

Los parámetros de compilación vienen de `version.properties`, con SDK mínimo actual 24 y SDK objetivo 36.

******

### Estructura de recursos

******

```text
.readme/lang_*.json
.changelog/lang_*.json
.python/generate_markdown.py
app/src/main/assets/doc/CHANGELOG*.md
app/src/main/res/values-*/strings.xml
app/src/main/res/raw-*/plugin_instruction.md
```

`strings.xml` proporciona descripciones localizadas del complemento; `plugin_instruction.md` proporciona instrucciones del complemento mostradas por el host. README y CHANGELOG son generados por `.python/generate_markdown.py` desde archivos fuente JSON.

******

### Enlaces

******

- Documentación OCR de AutoJs6: https://docs.autojs6.com/#/ocr
- Proyecto oficial Rapid OCR: https://github.com/RapidAI/RapidOCR
- Proyecto oficial RapidOcrOnnx: https://github.com/RapidAI/RapidOcrOnnx
- Proyecto OpenCV Mobile: https://github.com/nihui/opencv-mobile


[16 KB page alignment and build verification](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/docs/16kb.md)
