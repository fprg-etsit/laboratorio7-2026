package es.upm.dit.fprg.l7;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;
import java.net.URLConnection;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/** conservar bytes o interpretarlos como texto. */
class CopiaFicheros {
    void main() throws Exception {
        Files.createDirectories(RecursosLaboratorio.SALIDA);
        // Deje activa solo la llamada que corresponda al experimento del guion.
        copiaDesdeFichero();
        // copiaDesdeRed();
        // pruebaCopiaComoTexto();
    }

    /** Copia la imagen local conservando los bytes. */
    void copiaDesdeFichero() throws Exception {
        Path original = RecursosLaboratorio.RECURSOS.resolve("esquema.png");
        Path destino = RecursosLaboratorio.SALIDA.resolve("esquema-copia.png");
        try (InputStream entrada = Files.newInputStream(original);
                OutputStream salida = Files.newOutputStream(destino)) {
            copia(entrada, salida);
        }
        IO.println("Copia de bytes: " + destino);
    }

    /** Copia los bytes recibidos desde la conexión de red. */
    void copiaDesdeRed() throws Exception {
        Path destino = RecursosLaboratorio.SALIDA.resolve("esquema-copia.png");
        URLConnection conexion = RecursosLaboratorio.abreConexion("esquema.png");
        try (InputStream entrada = conexion.getInputStream();
                OutputStream salida = Files.newOutputStream(destino)) {
            copia(entrada, salida);
        }
        IO.println("Copia de bytes: " + destino);
    }

    /** Ejecuta por separado la interpretación incorrecta de la imagen como texto. */
    void pruebaCopiaComoTexto() throws Exception {
        Path original = RecursosLaboratorio.RECURSOS.resolve("esquema.png");
        Path destino = RecursosLaboratorio.SALIDA.resolve("esquema-como-texto.png");
        copiaComoTexto(original, destino);
        IO.println("Copia interpretada como texto: " + destino);
    }

    /** Copia todos los bytes. El llamante abre y cierra ambos flujos. */
    void copia(InputStream entrada, OutputStream salida) throws Exception {
        // TODO: read() devuelve int; -1 indica fin y nunca se escribe.
        // No use Reader, Writer, readAllBytes() ni transferTo().
        throw new UnsupportedOperationException("Complete copia");
    }

    /**
     * Experimento deliberadamente incorrecto para ficheros binarios.
     * Intenta interpretar bytes como UTF-8 y vuelve a codificar los caracteres.
     * Se proporciona completo; no debe corregirse.
     */
    void copiaComoTexto(Path origen, Path destino) throws Exception {
        try (Reader entrada = new InputStreamReader(
                Files.newInputStream(origen), StandardCharsets.UTF_8);
                Writer salida = Files.newBufferedWriter(destino, StandardCharsets.UTF_8)) {
            int dato = entrada.read();
            while (dato != -1) {
                salida.write(dato);
                dato = entrada.read();
            }
        }
    }
}
