Utilisez Rapid OCR pour reconnaître le contenu texte d'une capture d'écran:

```js
/* Forme complète. */

let capt = images.captureScreen();
ocr.rapid.recognizeText(capt);

/* Forme abrégée. */

ocr.rapid.recognizeText();

/* Forme minimale. */

ocr.rapid();
```

Utilisez Rapid OCR pour reconnaître le contenu texte d'un fichier image local (en prenant `test.png` comme exemple):

```js
/* Forme complète. */

let img = images.read("test.png");
ocr.rapid.recognizeText(img);

/* Forme abrégée. */

ocr.rapid.recognizeText("test.png");

/* Forme minimale. */

ocr.rapid("test.png");
```

Pour plus de modes d'utilisation, consultez la section [Reconnaissance optique de caractères (OCR)](https://docs.autojs6.com/#/ocr)
de la documentation AutoJs6.
