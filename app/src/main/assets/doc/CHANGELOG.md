******

### 发行历史

******

# v1.0.5

###### 2026/09/19

* `修复` AGP 9.1 构建时的 SDK XML v4 解析警告及 JVM 单元测试组装任务误触发 APK 原生库对齐检查的问题 (共享构建插件 1.8.3)
* `优化` 将 compileSdk 与 targetSdk 提升到 37 (Android 17), 插件行为不受新目标版本影响

# v1.0.4

###### 2026/09/13

* `修复` 识别结果包含大量文本块时, JNI 局部引用持续累积, 可能导致 Android 7.x 引用表溢出的问题 _[`issue #575`](http://issues.autojs6.com/575)_
* `修复` 初始化字符串转换遗留原生缓冲区和 JNI 临时引用, 以及空字符串处理异常的问题 _[`issue #575`](http://issues.autojs6.com/575)_
* `修复` 插件中心显示的版本与 ABI 信息匹配实际安装的 APK
* `修复` 编码图像最大为 64 MiB, 支持文件描述符和管道传输
* `修复` 版本日期保持统一的英文格式
* `优化` 发布下载文件生成前校验 APK 版本, 签名与完整变体集合
* `优化` 图像最多包含 16777216 个像素, 原始图像缓冲区上限为 64 MiB
* `优化` 扩展原生 ABI 打包与插件元数据至 arm64-v8a, armeabi-v7a, x86 和 x86_64, 同步通用 APK 与各 ABI 独立 APK

# v1.0.3

###### 2026/09/12

* `修复` 插件服务重建或重复初始化引擎时, 字典重复追加导致识别文字偏移的问题
* `修复` 重新初始化时遗留旧 ONNX Session 的问题, 并串行处理同一进程内的初始化与识别以避免状态竞争

# v1.0.2

###### 2026/09/12

* `修复` 修复原生库未打包 `libc++_shared.so` 的问题: CMake 现在显式使用 `c++_shared` STL, 由 AGP 随 4 个 ABI 一并打包 NDK r28.2 的 libc++, 16 KB 页大小设备上不再因缺少依赖而无法加载 OCR 引擎
* `修复` Rapid OCR 原生依赖清理开关未初始化时 `clean` 任务执行失败
* `优化` 同步 OpenCV 4.8.0 原生库至 NDK r28c (Clang 19.0.1) 重编版本 (donor: AutoJs6-Plugin-OpenCV), 4 个 ABI 的 `libopencv_java4.so` 保持 16 KB `PT_LOAD` 对齐并附带 provenance 清单

# v1.0.1

###### 2026/09/11

* `修复` 在同一个打包应用中依次使用 Paddle OCR 和 Rapid OCR 时可能崩溃的问题
* `优化` 构建阶段校验 64 位原生库的 16 KB 页大小对齐, 检查 manifest 契约并输出 JSON 报告
* `依赖` 升级 ONNX Runtime (com.microsoft.onnxruntime:onnxruntime-android) 版本 1.14.0 -> 1.21.1
* `依赖` 升级 OpenCV 版本 4.5.3 -> 4.8.0

# v1.0.0

###### 2026/09/01

* `新增` Rapid OCR (PP-OCRv3 Mobile) 插件服务, 插件 ID 为 `rapid-ocr-pp-ocrv3`, 引擎为 `rapid-ocr`, 变体为 `pp-ocrv3`
* `新增` 支持通过共享 OCR AIDL action `org.autojs.plugin.PADDLE_OCR` 发现并调用插件
* `新增` 支持 `ocr.rapid.recognizeText(image)` 文本识别和 `ocr.rapid.detect(image)` 文本检测, 覆盖截图, 本地图像文件和原始 ARGB_8888 图像输入
* `新增` 文本检测结果包含识别文本, 置信度和边界框信息
* `新增` 内置来自 RapidOcrOnnx 1.2.2 的 PP-OCRv3 Mobile ONNX CPU 模型, 基于 ONNX Runtime 1.14.0 和 OpenCV Mobile 4.5.3 运行
* `新增` 插件信息, 使用说明, README 与 CHANGELOG 的多语言资源: 西班牙语/法语/俄语/阿拉伯语/日语/韩语/英语/简体中文/香港繁体/台湾繁体
* `优化` 支持按 ABI 构建 APK, 包括 `arm64-v8a`/`armeabi-v7a`/`x86_64` 以及 `universal` 通用包
* `优化` 插件运行时信息上报支持的 ABI 列表, 便于宿主识别可用变体
* `优化` 发布 APK 文件名包含项目名, 版本号和 ABI 变体
* `优化` 提供附加任务, 将发布 APK 复制到独立目录并为文件名追加 CRC32 摘要
* `优化` 统一 README 版式与 Gradle 平台版本管理方式
