<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <p>
    <picture>
      <source srcset="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/app/src/main/res/mipmap-night/ic_launcher.png?raw=true" media="(prefers-color-scheme: dark)" />
      <img src="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/app/src/main/res/mipmap/ic_launcher.png?raw=true" alt="autojs6-plugin-rapid-ocr-pp-ocrv3-ic-launcher" border="0" width="128" />
    </picture>
  </p>

  <p>Plugin Rapid OCR PP-OCRv3 Mobile de reconnaissance de texte pour AutoJs6</p>

  <p>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/releases"><img alt="GitHub release (latest by date)" src="https://img.shields.io/github/v/release/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3?label=Release"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/issues"><img alt="GitHub closed issues" src="https://img.shields.io/github/issues/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3?color=A24232&label=Issues"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/commit/96410a029a429919da9eaaa21b5c900875f32bad"><img alt="Created" src="https://img.shields.io/date/1783059864?color=2e7d32&label=Created"/></a>
    <br>
    <a href="https://developer.android.com/studio/archive"><img alt="Android Studio" src="https://img.shields.io/badge/Android%20Studio-2023.3+-B64FC8"/></a>
    <a href="https://www.jetbrains.com/idea/download/other.html"><img alt="IntelliJ IDEA" src="https://img.shields.io/badge/IntelliJ%20IDEA-2023.3+-EE4677"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/LICENSE"><img alt="GitHub License" src="https://img.shields.io/github/license/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3?color=534BAE&label=License"/></a>
  </p>
</div>

******

### Langues

******

Le README.md actuel prend en charge les langues suivantes:

- [简体中文 [zh-Hans]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-zh-Hans.md)
- [繁體中文 (香港) [zh-Hant-HK]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-zh-Hant-HK.md)
- [繁體中文 (台灣) [zh-Hant-TW]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-zh-Hant-TW.md)
- [English [en]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-en.md)
- Français [fr] # actuel
- [Español [es]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-es.md)
- [日本語 [ja]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-ja.md)
- [한국어 [ko]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-ko.md)
- [Русский [ru]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-ru.md)
- [العربية [ar]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-ar.md)

******

### Introduction

******

Le plugin AutoJs6 Rapid OCR (PP-OCRv3 Mobile) ajoute une reconnaissance optique locale de caractères basée sur Rapid OCR, avec prise en charge des captures d'écran, des fichiers image locaux et des entrées d'image brutes.

******

### Fonctions

******

- Fournit le service de plugin `rapid-ocr-pp-ocrv3`, avec l'ID de plugin `rapid-ocr-pp-ocrv3`.
- Prend en charge `ocr.rapid.recognizeText(image)` et `ocr.rapid.detect(image)` dans AutoJs6.
- Prend en charge les captures d'écran, les fichiers image locaux et les entrées image brutes ARGB_8888.
- Les résultats de détection incluent le texte reconnu, les scores de confiance et les cadres englobants.
- Les informations du plugin, les instructions, le README et le CHANGELOG sont disponibles en espagnol/français/russe/arabe/japonais/coréen/anglais/chinois simplifié/chinois traditionnel de Hong Kong/chinois traditionnel de Taïwan.
- Intègre des modèles ONNX CPU PP-OCRv3 Mobile provenant de RapidOcrOnnx 1.2.2, exécutés avec ONNX Runtime 1.14.0 et OpenCV Mobile 4.5.3.

******

### Utilisation

******

Reconnaître le contenu texte d'une capture d'écran:

```js
let capt = images.captureScreen();
let texts = ocr.rapid.recognizeText(capt);
console.log(texts.join("\n"));
```

Reconnaître le contenu texte d'un fichier image local, avec `test.png` comme exemple:

```js
let img = images.read("test.png");
let results = ocr.rapid.detect(img);
console.log(results);
```

Des formes abrégées sont également disponibles:

```js
ocr.rapid.recognizeText();
ocr.rapid("test.png");
```

******

### Méthodes API

******

Les API OCR courantes incluent:

```text
ocr.rapid.recognizeText(image)
ocr.rapid.detect(image)
ocr.rapid(image)
ocr.rapid.recognizeText()
ocr.rapid()
```

`ocr.rapid()` reconnaît la capture d'écran actuelle par défaut, et `ocr.rapid(path)` reconnaît un fichier image local.

******

### Historique des versions

******

# v1.0.0

###### 2026/07/17

* `Ajout` Service de plugin Rapid OCR (PP-OCRv3 Mobile), avec ID de plugin `rapid-ocr-pp-ocrv3`, moteur `rapid-ocr` et variante `pp-ocrv3`
* `Ajout` Prise en charge de la découverte et de l'appel du plugin via l'action AIDL OCR partagée `org.autojs.plugin.PADDLE_OCR`
* `Ajout` Prise en charge de la reconnaissance de texte `ocr.rapid.recognizeText(image)` et de la détection de texte `ocr.rapid.detect(image)` pour les captures d'écran, les fichiers image locaux et les entrées image brutes ARGB_8888
* `Ajout` Les résultats de détection incluent le texte reconnu, les scores de confiance et les cadres englobants
* `Ajout` Intègre des modèles ONNX CPU PP-OCRv3 Mobile provenant de RapidOcrOnnx 1.2.2, exécutés avec ONNX Runtime 1.14.0 et OpenCV Mobile 4.5.3
* `Ajout` Ressources multilingues pour les informations du plugin, les instructions, README et CHANGELOG: espagnol/français/russe/arabe/japonais/coréen/anglais/chinois simplifié/chinois traditionnel de Hong Kong/chinois traditionnel de Taïwan
* `Amélioration` Prise en charge des builds APK par ABI, y compris `arm64-v8a`/`armeabi-v7a`/`x86_64` et un paquet `universal`
* `Amélioration` Déclaration des variantes ABI prises en charge dans les informations d'exécution du plugin
* `Amélioration` Les noms de fichiers APK de publication incluent le nom du projet, le numéro de version et la variante ABI
* `Amélioration` Ajout d'une tâche qui copie les APK de publication dans un répertoire distinct et ajoute un résumé CRC32 à chaque nom de fichier

##### Pour plus d'historique des versions, voir

* [CHANGELOG.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.changelog/CHANGELOG-fr.md)

******

### Compilation

******

```powershell
.\gradlew.bat :app:assembleDebug
```

Compilation Release:

```powershell
.\gradlew.bat :app:assembleRelease
```

Les paramètres de compilation viennent de `version.properties`, avec le SDK minimum actuel 24 et le SDK cible 36.

******

### Structure des ressources

******

```text
.readme/lang_*.json
.changelog/lang_*.json
.python/generate_markdown.py
app/src/main/assets/doc/CHANGELOG*.md
app/src/main/res/values-*/strings.xml
app/src/main/res/raw-*/plugin_instruction.md
```

`strings.xml` fournit les descriptions localisées du plugin; `plugin_instruction.md` fournit les instructions du plugin affichées par l'hôte. README et CHANGELOG sont générés par `.python/generate_markdown.py` depuis les fichiers source JSON.

******

### Liens

******

- Documentation OCR AutoJs6: https://docs.autojs6.com/#/ocr
- Projet officiel Rapid OCR: https://github.com/RapidAI/RapidOCR
- Projet officiel RapidOcrOnnx: https://github.com/RapidAI/RapidOcrOnnx
- Projet OpenCV Mobile: https://github.com/nihui/opencv-mobile
