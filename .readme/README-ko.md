<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <p>
    <picture>
      <source srcset="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/app/src/main/res/mipmap-night/ic_launcher.png?raw=true" media="(prefers-color-scheme: dark)" />
      <img src="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/app/src/main/res/mipmap/ic_launcher.png?raw=true" alt="autojs6-plugin-rapid-ocr-pp-ocrv3-ic-launcher" border="0" width="128" />
    </picture>
  </p>

  <p>AutoJs6용 Rapid OCR PP-OCRv3 Mobile 텍스트 인식 플러그인</p>

  <p>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/releases"><img alt="GitHub release (latest by date)" src="https://img.shields.io/github/v/release/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3?label=Release"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/issues"><img alt="GitHub closed issues" src="https://img.shields.io/github/issues/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3?color=A24232&label=Issues"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/LICENSE"><img alt="GitHub License" src="https://img.shields.io/github/license/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3?color=534BAE&label=License"/></a>
  </p>
</div>

******

### 언어

******

현재 README.md는 다음 언어를 지원합니다:

- [简体中文 [zh-Hans]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-zh-Hans.md)
- [繁體中文 (香港) [zh-Hant-HK]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-zh-Hant-HK.md)
- [繁體中文 (台灣) [zh-Hant-TW]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-zh-Hant-TW.md)
- [English [en]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-en.md)
- [Français [fr]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-fr.md)
- [Español [es]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-es.md)
- [日本語 [ja]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-ja.md)
- 한국어 [ko] # 현재
- [Русский [ru]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-ru.md)
- [العربية [ar]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-ar.md)

******

### 소개

******

AutoJs6 Rapid OCR (PP-OCRv3 Mobile) 플러그인은 Rapid OCR 기반 로컬 광학 문자 인식 기능을 AutoJs6에 추가하며, 화면 캡처, 로컬 이미지 파일, 원시 이미지 입력을 지원합니다.

******

### 기능

******

- `rapid-ocr-pp-ocrv3` 플러그인 서비스를 제공하며, 플러그인 ID는 `rapid-ocr-pp-ocrv3`입니다.
- AutoJs6의 `ocr.rapid.recognizeText(image)`와 `ocr.rapid.detect(image)`를 지원합니다.
- 화면 캡처, 로컬 이미지 파일, 원시 ARGB_8888 이미지 입력을 지원합니다.
- 텍스트 감지 결과에는 인식된 텍스트, 신뢰도 점수, 경계 상자가 포함됩니다.
- 플러그인 정보, 사용 설명, README, CHANGELOG는 스페인어/프랑스어/러시아어/아랍어/일본어/한국어/영어/중국어 간체/홍콩 번체 중국어/대만 번체 중국어를 지원합니다.
- RapidOcrOnnx 1.2.2의 PP-OCRv3 Mobile ONNX CPU 모델을 포함하고, ONNX Runtime 1.14.0 및 OpenCV Mobile 4.5.3으로 실행합니다.

******

### 사용 예

******

화면 캡처의 텍스트 내용을 인식합니다:

```js
let capt = images.captureScreen();
let texts = ocr.rapid.recognizeText(capt);
console.log(texts.join("\n"));
```

로컬 이미지 파일의 텍스트 내용을 인식합니다. `test.png`를 예로 사용합니다:

```js
let img = images.read("test.png");
let results = ocr.rapid.detect(img);
console.log(results);
```

축약 형식도 사용할 수 있습니다:

```js
ocr.rapid.recognizeText();
ocr.rapid("test.png");
```

******

### API 메서드

******

일반적인 OCR API는 다음과 같습니다:

```text
ocr.rapid.recognizeText(image)
ocr.rapid.detect(image)
ocr.rapid(image)
ocr.rapid.recognizeText()
ocr.rapid()
```

`ocr.rapid()`은 기본적으로 현재 화면 캡처를 인식하고, `ocr.rapid(path)`는 로컬 이미지 파일을 인식합니다.

******

### 릴리스 기록

******

# v1.0.2

###### 2026/09/12

* `수정` 패키징된 네이티브 라이브러리에 `libc++_shared.so`가 누락되던 문제 수정: CMake가 `c++_shared` STL을 명시적으로 사용하여 AGP가 4개 ABI 모두에 NDK r28.2 libc++를 함께 패키징하므로 16 KB 페이지 크기 기기에서도 OCR 엔진이 다시 로드됨
* `수정` Rapid OCR 네이티브 종속성 정리 설정이 초기화되지 않으면 `clean` 작업이 실패하는 문제
* `개선` OpenCV 4.8.0 네이티브 라이브러리를 NDK r28c (Clang 19.0.1) 재빌드 버전으로 동기화 (donor: AutoJs6-Plugin-OpenCV); 4개 ABI의 `libopencv_java4.so`는 16 KB `PT_LOAD` 정렬을 유지하며 provenance 매니페스트를 포함

# v1.0.1

###### 2026/09/11

* `수정` 동일한 패키징 앱에서 Paddle OCR과 Rapid OCR을 순서대로 사용할 때 발생할 수 있는 충돌
* `개선` 64비트 네이티브 라이브러리의 16 KB 페이지 정렬을 빌드 시 검증, manifest 계약 검사 및 JSON 보고서 지원
* `의존성` ONNX Runtime (com.microsoft.onnxruntime:onnxruntime-android) 버전 1.14.0 -> 1.21.1 으로 업그레이드
* `의존성` OpenCV 버전 4.5.3 -> 4.8.0 으로 업그레이드

# v1.0.0

###### 2026/09/01

* `추가` Rapid OCR (PP-OCRv3 Mobile) 플러그인 서비스, 플러그인 ID `rapid-ocr-pp-ocrv3`, 엔진 `rapid-ocr`, 변형 `pp-ocrv3`
* `추가` 공유 OCR AIDL action `org.autojs.plugin.PADDLE_OCR`를 통한 플러그인 발견 및 호출 지원
* `추가` 화면 캡처, 로컬 이미지 파일, 원시 ARGB_8888 이미지 입력에 대해 `ocr.rapid.recognizeText(image)` 텍스트 인식과 `ocr.rapid.detect(image)` 텍스트 감지 지원
* `추가` 텍스트 감지 결과에는 인식된 텍스트, 신뢰도 점수, 경계 상자가 포함됨
* `추가` RapidOcrOnnx 1.2.2의 PP-OCRv3 Mobile ONNX CPU 모델을 포함하고, ONNX Runtime 1.14.0 및 OpenCV Mobile 4.5.3으로 실행
* `추가` 플러그인 정보, 사용 설명, README, CHANGELOG의 다국어 리소스: 스페인어/프랑스어/러시아어/아랍어/일본어/한국어/영어/중국어 간체/홍콩 번체 중국어/대만 번체 중국어
* `개선` `arm64-v8a`/`armeabi-v7a`/`x86_64` 및 `universal` 패키지를 포함한 ABI별 APK 빌드 지원
* `개선` 플러그인 런타임 정보에서 지원되는 ABI 목록 보고
* `개선` 릴리스 APK 파일 이름에 프로젝트 이름, 버전 번호, ABI 변형 포함
* `개선` 릴리스 APK를 별도 디렉터리로 복사하고 각 파일 이름에 CRC32 다이제스트를 추가하는 작업 제공
* `개선` README 레이아웃과 Gradle 플랫폼 버전 관리 방식을 통일

##### 더 많은 릴리스 기록은 다음을 참조하세요

* [CHANGELOG-ko.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/app/src/main/assets/doc/CHANGELOG-ko.md)

******

### 빌드

******

```powershell
.\gradlew.bat :app:assembleDebug
```

Release 빌드:

```powershell
.\gradlew.bat :app:assembleRelease
```

빌드 매개변수는 `version.properties`에서 가져오며, 현재 최소 SDK는 24, 대상 SDK는 36입니다.

******

### 리소스 구조

******

```text
.readme/lang_*.json
.changelog/lang_*.json
.python/generate_markdown.py
app/src/main/assets/doc/CHANGELOG*.md
app/src/main/res/values-*/strings.xml
app/src/main/res/raw-*/plugin_instruction.md
```

`strings.xml`은 현지화된 플러그인 설명을 제공합니다; `plugin_instruction.md`는 호스트에 표시되는 플러그인 사용 설명을 제공합니다. README와 CHANGELOG는 `.python/generate_markdown.py`가 JSON 소스 파일에서 생성합니다.

******

### 관련 링크

******

- AutoJs6 OCR 문서: https://docs.autojs6.com/#/ocr
- Rapid OCR 공식 프로젝트: https://github.com/RapidAI/RapidOCR
- RapidOcrOnnx 공식 프로젝트: https://github.com/RapidAI/RapidOcrOnnx
- OpenCV Mobile 프로젝트: https://github.com/nihui/opencv-mobile


[16 KB page alignment and build verification](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/docs/16kb.md)
