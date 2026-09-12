<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <p>
    <picture>
      <source srcset="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/app/src/main/res/mipmap-night/ic_launcher.png?raw=true" media="(prefers-color-scheme: dark)" />
      <img src="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/app/src/main/res/mipmap/ic_launcher.png?raw=true" alt="autojs6-plugin-rapid-ocr-pp-ocrv3-ic-launcher" border="0" width="128" />
    </picture>
  </p>

  <p>AutoJs6 用 Rapid OCR PP-OCRv3 Mobile テキスト認識プラグイン</p>

  <p>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/releases"><img alt="GitHub release (latest by date)" src="https://img.shields.io/github/v/release/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3?label=Release"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/issues"><img alt="GitHub closed issues" src="https://img.shields.io/github/issues/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3?color=A24232&label=Issues"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/LICENSE"><img alt="GitHub License" src="https://img.shields.io/github/license/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3?color=534BAE&label=License"/></a>
  </p>
</div>

******

### 言語

******

現在の README.md は次の言語をサポートします:

- [简体中文 [zh-Hans]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-zh-Hans.md)
- [繁體中文 (香港) [zh-Hant-HK]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-zh-Hant-HK.md)
- [繁體中文 (台灣) [zh-Hant-TW]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-zh-Hant-TW.md)
- [English [en]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-en.md)
- [Français [fr]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-fr.md)
- [Español [es]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-es.md)
- 日本語 [ja] # 現在
- [한국어 [ko]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-ko.md)
- [Русский [ru]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-ru.md)
- [العربية [ar]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-ar.md)

******

### 概要

******

AutoJs6 Rapid OCR (PP-OCRv3 Mobile) プラグインは Rapid OCR を利用したローカル光学文字認識を AutoJs6 に追加し, スクリーンショット, ローカル画像ファイル, RAW 画像入力をサポートします.

******

### 機能

******

- `rapid-ocr-pp-ocrv3` プラグインサービスを提供し, プラグイン ID は `rapid-ocr-pp-ocrv3` です.
- AutoJs6 の `ocr.rapid.recognizeText(image)` と `ocr.rapid.detect(image)` をサポートします.
- スクリーンショット, ローカル画像ファイル, RAW ARGB_8888 画像入力をサポートします.
- テキスト検出結果には認識テキスト, 信頼度スコア, 境界ボックスが含まれます.
- プラグイン情報, 使用手順, README, CHANGELOG はスペイン語/フランス語/ロシア語/アラビア語/日本語/韓国語/英語/簡体中国語/香港繁体中国語/台湾繁体中国語をサポートします.
- RapidOcrOnnx 1.2.2 の PP-OCRv3 Mobile ONNX CPU モデルを同梱し, ONNX Runtime 1.14.0 と OpenCV Mobile 4.5.3 で実行します.

******

### 使用例

******

スクリーンショット内のテキスト内容を認識します:

```js
let capt = images.captureScreen();
let texts = ocr.rapid.recognizeText(capt);
console.log(texts.join("\n"));
```

ローカル画像ファイル内のテキスト内容を認識します. `test.png` を例にします:

```js
let img = images.read("test.png");
let results = ocr.rapid.detect(img);
console.log(results);
```

ショートカット形式も使用できます:

```js
ocr.rapid.recognizeText();
ocr.rapid("test.png");
```

******

### API メソッド

******

よく使う OCR API は次のとおりです:

```text
ocr.rapid.recognizeText(image)
ocr.rapid.detect(image)
ocr.rapid(image)
ocr.rapid.recognizeText()
ocr.rapid()
```

`ocr.rapid()` はデフォルトで現在のスクリーンショットを認識し, `ocr.rapid(path)` はローカル画像ファイルを認識します.

******

### リリース履歴

******

# v1.0.2

###### 2026/09/12

* `修正` パッケージ済みネイティブライブラリに `libc++_shared.so` が含まれていなかった問題を修正: CMake が `c++_shared` STL を明示的に使用し, AGP が 4 つの ABI すべてに NDK r28.2 の libc++ を同梱するため, 16 KB ページサイズ端末でも OCR エンジンを読み込めるように
* `修正` Rapid OCR のネイティブ依存関係のクリーンアップ設定が初期化されていない場合に `clean` タスクが失敗する問題
* `改善` OpenCV 4.8.0 ネイティブライブラリを NDK r28c (Clang 19.0.1) 再ビルド版に同期 (donor: AutoJs6-Plugin-OpenCV); 4 つの ABI の `libopencv_java4.so` は 16 KB `PT_LOAD` アラインメントを維持し provenance マニフェストを同梱

# v1.0.1

###### 2026/09/11

* `修正` 同じパッケージ化アプリで Paddle OCR と Rapid OCR を順番に使用するとクラッシュする問題
* `改善` 64 ビットのネイティブライブラリの 16 KB ページアラインメントをビルド時に検証, manifest 契約の検査と JSON レポートに対応
* `依存関係` ONNX Runtime (com.microsoft.onnxruntime:onnxruntime-android) バージョン 1.14.0 -> 1.21.1 に更新
* `依存関係` OpenCV バージョンのアップグレード 4.5.3 -> 4.8.0

# v1.0.0

###### 2026/09/01

* `追加` Rapid OCR (PP-OCRv3 Mobile) プラグインサービス, プラグイン ID `rapid-ocr-pp-ocrv3`, エンジン `rapid-ocr`, バリアント `pp-ocrv3`
* `追加` 共有 OCR AIDL action `org.autojs.plugin.PADDLE_OCR` によるプラグインの検出と呼び出しをサポート
* `追加` スクリーンショット, ローカル画像ファイル, RAW ARGB_8888 画像入力に対する `ocr.rapid.recognizeText(image)` テキスト認識と `ocr.rapid.detect(image)` テキスト検出をサポート
* `追加` テキスト検出結果には認識テキスト, 信頼度スコア, 境界ボックスが含まれる
* `追加` RapidOcrOnnx 1.2.2 の PP-OCRv3 Mobile ONNX CPU モデルを同梱し, ONNX Runtime 1.14.0 と OpenCV Mobile 4.5.3 で実行
* `追加` プラグイン情報, 使用手順, README, CHANGELOG の多言語リソース: スペイン語/フランス語/ロシア語/アラビア語/日本語/韓国語/英語/簡体中国語/香港繁体中国語/台湾繁体中国語
* `改善` `arm64-v8a`/`armeabi-v7a`/`x86_64` と `universal` パッケージを含む ABI 別 APK ビルドをサポート
* `改善` プラグイン実行時情報でサポートされる ABI リストを報告
* `改善` リリース APK ファイル名にプロジェクト名, バージョン番号, ABI バリアントを含める
* `改善` リリース APK を別のディレクトリへコピーし, 各ファイル名に CRC32 ダイジェストを追加するタスクを提供
* `改善` README のレイアウトと Gradle プラットフォームのバージョン管理方式を統一

##### その他のリリース履歴は次を参照してください

* [CHANGELOG-ja.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/app/src/main/assets/doc/CHANGELOG-ja.md)

******

### ビルド

******

```powershell
.\gradlew.bat :app:assembleDebug
```

Release ビルド:

```powershell
.\gradlew.bat :app:assembleRelease
```

ビルドパラメータは `version.properties` から取得され, 現在の最小 SDK は 24, ターゲット SDK は 36 です.

******

### リソース構成

******

```text
.readme/lang_*.json
.changelog/lang_*.json
.python/generate_markdown.py
app/src/main/assets/doc/CHANGELOG*.md
app/src/main/res/values-*/strings.xml
app/src/main/res/raw-*/plugin_instruction.md
```

`strings.xml` はローカライズされたプラグイン説明を提供します; `plugin_instruction.md` はホスト側に表示されるプラグイン使用手順を提供します. README と CHANGELOG は `.python/generate_markdown.py` により JSON ソースファイルから生成されます.

******

### 関連リンク

******

- AutoJs6 OCR ドキュメント: https://docs.autojs6.com/#/ocr
- Rapid OCR 公式プロジェクト: https://github.com/RapidAI/RapidOCR
- RapidOcrOnnx 公式プロジェクト: https://github.com/RapidAI/RapidOcrOnnx
- OpenCV Mobile プロジェクト: https://github.com/nihui/opencv-mobile


[16 KB page alignment and build verification](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/docs/16kb.md)
