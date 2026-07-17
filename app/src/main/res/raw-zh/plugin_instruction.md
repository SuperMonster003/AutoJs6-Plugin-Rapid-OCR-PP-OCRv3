使用 Rapid OCR 识别屏幕截图中的文本内容:

```js
/* 完整写法. */

let capt = images.captureScreen();
ocr.rapid.recognizeText(capt);

/* 简写. */

ocr.rapid.recognizeText();

/* 极简. */

ocr.rapid();
```

使用 Rapid OCR 识别本地图像文件中的文本内容 (以 `test.png` 为例):

```js
/* 完整写法. */

let img = images.read("test.png");
ocr.rapid.recognizeText(img);

/* 简写. */

ocr.rapid.recognizeText("test.png");

/* 极简. */

ocr.rapid("test.png");
```

更多使用方式, 可参阅 AutoJs6 应用文档的 [光学字符识别 (OCR)](https://docs.autojs6.com/#/ocr) 章节.