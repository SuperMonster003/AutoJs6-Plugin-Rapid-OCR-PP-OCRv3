Use Rapid OCR to recognize text content in a screenshot:

```js
/* Full form. */

let capt = images.captureScreen();
ocr.rapid.recognizeText(capt);

/* Short form. */

ocr.rapid.recognizeText();

/* Minimal form. */

ocr.rapid();
```

Use Rapid OCR to recognize text content in a local image file (using `test.png` as an example):

```js
/* Full form. */

let img = images.read("test.png");
ocr.rapid.recognizeText(img);

/* Short form. */

ocr.rapid.recognizeText("test.png");

/* Minimal form. */

ocr.rapid("test.png");
```

For more usage examples, refer to the [Optical Character Recognition (OCR)](https://docs.autojs6.com/#/ocr)
section in the AutoJs6 documentation.