******

### リリース履歴

******

# v1.0.3

###### 2026/09/12

* `修正` プラグインサービスの再作成やエンジンの繰り返し初期化時に OCR 辞書が重複追加され, 認識文字がずれる問題
* `修正` 再初期化時に古い ONNX セッションが残る問題と, 同一プロセス内の初期化と認識の競合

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
