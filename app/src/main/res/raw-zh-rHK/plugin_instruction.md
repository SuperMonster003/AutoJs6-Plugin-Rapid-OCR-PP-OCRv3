使用 Rapid OCR 識別屏幕截圖中的文本內容:

```js
/* 完整寫法. */

let capt = images.captureScreen();
ocr.rapid.recognizeText(capt);

/* 簡寫. */

ocr.rapid.recognizeText();

/* 極簡. */

ocr.rapid();
```

使用 Rapid OCR 識別本地圖像文件中的文本內容 (以 `test.png` 為例):

```js
/* 完整寫法. */

let img = images.read("test.png");
ocr.rapid.recognizeText(img);

/* 簡寫. */

ocr.rapid.recognizeText("test.png");

/* 極簡. */

ocr.rapid("test.png");
```

更多使用方式, 可參閱 AutoJs6 應用文檔的 [光學字符識別 (OCR)](https://docs.autojs6.com/#/ocr) 章節.
