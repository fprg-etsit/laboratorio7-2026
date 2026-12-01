# Visor de formatos del laboratorio 7

Esta herramienta se utiliza en la ampliación opcional del apartado 8.

Abra `visor-formatos.html` con Firefox. No requiere instalación, conexión, servidor local ni WebGL. Use **Fichero que desea explorar** para elegir un fichero de `recursos`.

1. Con `esquema.png`, pulse **Firma PNG**, **Bloque IHDR**, **Ancho**, **Alto**, un campo de un bloque **tEXt** y **Datos de imagen comprimidos**. Cada selección localiza y destaca sus bytes.
2. Abra `salida/esquema2.txt`, la copia que ha creado y renombrado en el apartado 6: los mismos bytes se siguen reconociendo como PNG pese a la extensión.
3. Con `paquete.zip`, compare las cabeceras locales, el directorio central y su registro final. Las entradas incluyen nombres, método de compresión, tamaños, fecha y posición de la cabecera local.
4. Con `saludo.txt` o el `index.html` de los recursos, compare texto UTF-8 y bytes. El HTML se muestra como código fuente y no se ejecuta.

El visor no modifica ni envía los ficheros. Muestra 256 bytes por página, con botones **Anterior**, **Siguiente** y **Ir al byte** (posición decimal o hexadecimal, por ejemplo `16` o `0x10`). Las posiciones empiezan en 0. Un punto en la columna ASCII representa un byte que no es un carácter ASCII imprimible.

Los CRC se leen y muestran, pero no se verifican. No se descomprimen imágenes ni se extraen archivos. El análisis ZIP admite el formato clásico; rechaza ZIP64, entradas cifradas y archivos multidisco. Los campos se comprueban antes de leerlos para evitar accesos fuera del fichero. Este es un visor docente, no un validador completo de los formatos.

## Comprobación técnica

`node test-parser.cjs` ejecuta 18 pruebas contra los recursos reales y `manifest.json`: dimensiones y bloques PNG, metadatos de texto, posiciones de bytes, entradas ZIP, tamaños, CRC almacenados, fechas DOS, datos truncados, longitudes incoherentes, ZIP64/cifrado/multidisco, ZIP vacío, texto UTF-8 y fuente HTML. El script de pruebas queda para el profesorado; no hace falta distribuirlo al alumnado.

El HTML expone `FormatParser` y evita acceder al DOM si se ejecuta sin navegador; las pruebas evalúan el mismo código que usa la interfaz.
