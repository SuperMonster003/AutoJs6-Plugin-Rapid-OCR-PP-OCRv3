Rapid OCR を使って, スクリーンショット内のテキスト内容を認識します:

```js
/* 完全な書き方. */

let capt = images.captureScreen();
ocr.rapid.recognizeText(capt);

/* 簡略形. */

ocr.rapid.recognizeText();

/* 最小形. */

ocr.rapid();
```

Rapid OCR を使って, ローカル画像ファイル内のテキスト内容を認識します (`test.png` を例とします):

```js
/* 完全な書き方. */

let img = images.read("test.png");
ocr.rapid.recognizeText(img);

/* 簡略形. */

ocr.rapid.recognizeText("test.png");

/* 最小形. */

ocr.rapid("test.png");
```

その他の使用方法については, AutoJs6 アプリドキュメントの [光学文字認識 (OCR)](https://docs.autojs6.com/#/ocr)
セクションを参照してください.
