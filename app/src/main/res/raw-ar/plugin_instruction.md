استخدم Rapid OCR للتعرف على المحتوى النصي في لقطة الشاشة:

```js
/* الصيغة الكاملة. */

let capt = images.captureScreen();
ocr.rapid.recognizeText(capt);

/* الصيغة المختصرة. */

ocr.rapid.recognizeText();

/* الصيغة الأبسط. */

ocr.rapid();
```

استخدم Rapid OCR للتعرف على المحتوى النصي في ملف صورة محلي (باستخدام `test.png` كمثال):

```js
/* الصيغة الكاملة. */

let img = images.read("test.png");
ocr.rapid.recognizeText(img);

/* الصيغة المختصرة. */

ocr.rapid.recognizeText("test.png");

/* الصيغة الأبسط. */

ocr.rapid("test.png");
```

لمزيد من طرق الاستخدام, راجع قسم [التعرف الضوئي على الحروف (OCR)](https://docs.autojs6.com/#/ocr)
في وثائق AutoJs6.
