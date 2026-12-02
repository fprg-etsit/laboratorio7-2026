package es.upm.dit.fprg.l7;

import module java.base;

/** conservar bytes o interpretarlos como texto. */
class CopiaFicheros {
    void main() throws Exception {
        Files.createDirectories(Path.of("salida"));
        // Deje activa solo la llamada que corresponda al experimento del guion.
        copiaDesdeFichero();
        // copiaDesdeRed();
        // pruebaCopiaComoTexto();
    }

    /** Copia la imagen local conservando los bytes. */
    void copiaDesdeFichero() throws Exception {
        Path original = Path.of("recursos/esquema.png");
        Path destino = Path.of("salida/esquema-copia.png");
        InputStream entrada = Files.newInputStream(original);
        OutputStream salida = Files.newOutputStream(destino);
        copia(entrada, salida);
        salida.close();
        entrada.close();
        IO.println("Copia de bytes: " + destino);
    }

    /** Copia los bytes recibidos desde la conexión de red. */
    void copiaDesdeRed() throws Exception {
        Path destino = Path.of("salida/esquema-copia.png");
        URLConnection conexion = URI.create(
                "https://fprg-etsit.github.io/laboratorio7-2026/recursos/esquema.png")
                .toURL().openConnection();
        InputStream entrada = conexion.getInputStream();
        OutputStream salida = Files.newOutputStream(destino);
        copia(entrada, salida);
        salida.close();
        entrada.close();
        IO.println("Copia de bytes: " + destino);
    }

    /** Ejecuta por separado la interpretación incorrecta de la imagen como texto. */
    void pruebaCopiaComoTexto() throws Exception {
        Path original = Path.of("recursos/esquema.png");
        Path destino = Path.of("salida/esquema-como-texto.png");
        copiaComoTexto(original, destino);
        IO.println("Copia interpretada como texto: " + destino);
    }

    /** Copia todos los bytes. */
    void copia(InputStream entrada, OutputStream salida) throws Exception {
        // TODO: read() devuelve int; -1 indica fin y nunca se escribe.
        // No use Reader, Writer, readAllBytes() ni transferTo().
        throw new Exception("Complete el método copia");
    }

    /**
     * Experimento deliberadamente incorrecto para ficheros binarios.
     * Intenta interpretar bytes como UTF-8 y vuelve a codificar los caracteres.
     * Se proporciona completo; no debe corregirse.
     */
    void copiaComoTexto(Path origen, Path destino) throws Exception {
        BufferedReader entrada = new BufferedReader(new InputStreamReader(
                Files.newInputStream(origen), StandardCharsets.UTF_8));
        PrintWriter salida = new PrintWriter(destino.toFile());
        new CopiaLineas().copiaLineas(entrada, salida);
        salida.close();
        entrada.close();
    }
}
