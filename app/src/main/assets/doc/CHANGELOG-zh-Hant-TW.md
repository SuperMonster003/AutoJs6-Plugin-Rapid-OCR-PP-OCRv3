******

### 發行歷史

******

# v1.0.0

###### 2026/09/01

* `新增` Rapid OCR (PP-OCRv3 Mobile) 外掛服務, 外掛 ID 為 `rapid-ocr-pp-ocrv3`, 引擎為 `rapid-ocr`, 變體為 `pp-ocrv3`
* `新增` 支援透過共用 OCR AIDL action `org.autojs.plugin.PADDLE_OCR` 發現並呼叫外掛
* `新增` 支援 `ocr.rapid.recognizeText(image)` 文字辨識和 `ocr.rapid.detect(image)` 文字偵測, 涵蓋截圖, 本機影像檔案和原始 ARGB_8888 影像輸入
* `新增` 文字偵測結果包含辨識文字, 信賴度和邊界框資訊
* `新增` 內建來自 RapidOcrOnnx 1.2.2 的 PP-OCRv3 Mobile ONNX CPU 模型, 基於 ONNX Runtime 1.14.0 和 OpenCV Mobile 4.5.3 執行
* `新增` 外掛資訊, 使用說明, README 與 CHANGELOG 的多語言資源: 西班牙語/法語/俄語/阿拉伯語/日語/韓語/英語/簡體中文/香港繁體/台灣繁體
* `最佳化` 支援按 ABI 建置 APK, 包括 `arm64-v8a`/`armeabi-v7a`/`x86_64` 以及 `universal` 通用包
* `最佳化` 外掛執行階段資訊回報支援的 ABI 清單, 便於宿主識別可用變體
* `最佳化` 發行 APK 檔名包含專案名, 版本號和 ABI 變體
* `最佳化` 提供附加工作, 將發行 APK 複製到獨立目錄並為檔名追加 CRC32 摘要
* `最佳化` 統一 README 版式與 Gradle 平台版本管理方式
