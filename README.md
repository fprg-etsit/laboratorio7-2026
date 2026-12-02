# Laboratorio 7 — Entrada y salida con Java

Fundamentos de Programación · Grado en Ingeniería Biomédica · ETSI de Telecomunicación, UPM · Curso 2026–2027.

## Material del alumnado

El guion del laboratorio en Word y PDF se publicará en Moodle.

- [Descargar el repositorio como ZIP](https://github.com/fprg-etsit/laboratorio7-2026/archive/refs/heads/main.zip)
- [Código del proyecto](src)
- [Web del laboratorio](https://fprg-etsit.github.io/laboratorio7-2026/)

Descargue este repositorio con **Code → Download ZIP**. En Eclipse, importe ese ZIP mediante **File → Import → General → Existing Projects into Workspace → Select archive file**. Seleccione el proyecto **FPRG26-Lab7-EntradaSalida** y termine la importación. Los archivos `.project`, `.classpath` y `.settings`, y las carpetas `src`, `recursos`, `herramientas` y `salida` están en la raíz: no es necesario reorganizar la descarga.

Use **Java 25**, guarde con **Ctrl+S** y ejecute las clases desde Eclipse con **Run As → Java Application**. El guion explica qué métodos completar y qué llamadas activar en cada apartado.

El proyecto permite contar bytes y caracteres, copiar líneas a la consola o a un fichero, descargar recursos mediante `URLConnection`, comparar formatos y trabajar con compresión. Los datos de las medidas son ficticios. El proyecto inicial contiene tareas pendientes para el alumnado.

## Recursos y herramientas

`docs/recursos` contiene las mismas copias que `recursos`: texto UTF-8, medidas, GZIP, PNG, PDF y ZIP. No modifique esos originales; use para los resultados las rutas indicadas en el guion, normalmente dentro de `salida`. La carpeta `docs` corresponde a la web de recursos del laboratorio; Eclipse compila el código de `src` y escribe los resultados de compilación en `bin`.

Los apartados 1 a 7 corresponden al trabajo de la sesión. La parte opcional comienza con la exploración de PNG y ZIP mediante ImHex o el visor local (apartado 8) y continúa con los flujos comprimidos GZIP (apartado 9). `docs/herramientas` contiene la guía y los patrones de ImHex, además del visor HTML local. El alumnado copia y renombra la imagen durante la práctica; esa copia no se proporciona hecha.
