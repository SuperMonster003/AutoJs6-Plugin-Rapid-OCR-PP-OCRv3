Usa Rapid OCR para reconocer el contenido de texto en una captura de pantalla:

```js
/* Forma completa. */

let capt = images.captureScreen();
ocr.rapid.recognizeText(capt);

/* Forma abreviada. */

ocr.rapid.recognizeText();

/* Forma mínima. */

ocr.rapid();
```

Usa Rapid OCR para reconocer el contenido de texto en un archivo de imagen local (tomando `test.png` como ejemplo):

```js
/* Forma completa. */

let img = images.read("test.png");
ocr.rapid.recognizeText(img);

/* Forma abreviada. */

ocr.rapid.recognizeText("test.png");

/* Forma mínima. */

ocr.rapid("test.png");
```

Para más formas de uso, consulta la sección [Reconocimiento óptico de caracteres (OCR)](https://docs.autojs6.com/#/ocr)
de la documentación de AutoJs6.
