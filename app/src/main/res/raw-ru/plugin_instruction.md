Используйте Rapid OCR для распознавания текстового содержимого на снимке экрана:

```js
/* Полная форма. */

let capt = images.captureScreen();
ocr.rapid.recognizeText(capt);

/* Краткая форма. */

ocr.rapid.recognizeText();

/* Минимальная форма. */

ocr.rapid();
```

Используйте Rapid OCR для распознавания текстового содержимого в локальном файле изображения (на примере `test.png`):

```js
/* Полная форма. */

let img = images.read("test.png");
ocr.rapid.recognizeText(img);

/* Краткая форма. */

ocr.rapid.recognizeText("test.png");

/* Минимальная форма. */

ocr.rapid("test.png");
```

Другие способы использования см. в разделе [Оптическое распознавание символов (OCR)](https://docs.autojs6.com/#/ocr)
документации AutoJs6.