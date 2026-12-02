# Explorar PNG y ZIP con ImHex

ImHex muestra los bytes y puede interpretar la estructura de un formato mediante un patrón. Los patrones de esta actividad ya están preparados en `herramientas/patrones`; no debe programarlos ni instalar bibliotecas adicionales.

## Abrir el fichero y cargar el patrón

1. Abra [ImHex en línea](https://web.imhex.werwolv.net/) en el navegador (también puede usar la aplicación instalada). Si aparece la opción **Simplified**, manténgala desactivada para disponer de los paneles de análisis.
2. Pulse **Open File** y elija `recursos/esquema.png`. El fichero de datos es la imagen; el fichero `.hexpat` se cargará después como patrón.
3. Pulse dentro de **Pattern Editor** para activar ese panel. A continuación, abra **File → Open Pattern…**. El menú es contextual: debe estar activo el editor de patrones.
4. Pulse **Browse** y elija `herramientas/patrones/png-l7.hexpat`. Si el patrón ya aparece en la lista, busque `laboratorio`, seleccione **PNG del laboratorio 7** y pulse **Open**.
5. Si no se evalúa automáticamente, pulse el botón triangular **Play**, en la parte inferior de **Pattern Editor**. La consola del panel debe terminar con código de salida 0.

## Explorar la imagen PNG

En **Pattern Data**, use las flechas para desplegar `png`, `bloques`, `[0]` y `cabecera`. El primer bloque es `IHDR`. Localice `ancho`, `alto`, `bits_por_muestra` y `tipo_de_color`; compare estos valores con los obtenidos mediante `identify`.

**Haga doble clic sobre el nombre de una estructura** para seleccionar sus bytes y desplazarse hasta ellos en **Hex Editor**. Un solo clic puede limitarse a seleccionar la fila. Observe las columnas de posición, tamaño, tipo y valor interpretado.

Examine los demás bloques: los tres `tEXt` contienen una `clave` y un `texto`; `IDAT` contiene datos de imagen comprimidos; `IEND`, con longitud de datos 0, marca el final. El campo `crc` guarda información de control de errores; este patrón muestra su valor, pero no lo comprueba.

💭 ¿cuáles de estos campos son metadatos? ¿Dónde están los bytes que representan los píxeles? ¿Puede leer esos bytes directamente como una lista de colores?

Abra también `salida/esquema2.txt`, la copia que ha creado y renombrado en el apartado 6, y aplique el mismo patrón PNG. ¿Ha cambiado el formato al cambiar la extensión?

## Explorar el archivo ZIP

Abra `recursos/paquete.zip`. Active de nuevo **Pattern Editor**, use **File → Open Pattern…** y cargue `herramientas/patrones/zip-l7.hexpat`. Si está en la lista, busque `laboratorio` y seleccione **ZIP del laboratorio 7**. Ejecute **Play** si fuera necesario.

En **Pattern Data** encontrará tres estructuras:

- `ficheros`: cabeceras locales y datos comprimidos de cada fichero.
- `directorio`: entradas del directorio central, con nombres, tamaños y posiciones.
- `fin`: registro que indica cuántas entradas hay y dónde está el directorio central.

Despliegue una entrada de `directorio` y examine `nombre`, `tamano_original`, `tamano_comprimido` y `posicion_cabecera_local`. Haga doble clic en `directorio` y en `fin` para ver qué regiones del archivo ocupan. Compare los tamaños con `unzip -l` y `unzip -v`.

💭 ¿por qué aparece el nombre de cada fichero en más de un lugar? ¿Se ha comprimido siempre hasta ocupar menos bytes? ¿Qué distingue este contenedor de una imagen PNG y de una página HTML que referencia una imagen externa?

El patrón ZIP está preparado para el `paquete.zip` de la actividad. No se debe aplicar como analizador general a cualquier archivo ZIP.
