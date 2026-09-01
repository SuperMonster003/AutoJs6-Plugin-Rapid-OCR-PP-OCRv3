******

### リリース履歴

******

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
