package es.upm.dit.fprg.l7;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.URLConnection;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/** El mismo recorrido puede utilizar distintas fuentes de datos. */
class CuentaBytesYCaracteres {
    void main() throws Exception {
        pruebaFichero();
        // pruebaRed();
    }

    /** Abre por separado el fichero como bytes y como caracteres. */
    void pruebaFichero() throws Exception {
        Path fichero = RecursosLaboratorio.RECURSOS.resolve("saludo.txt");
        try (InputStream bytes = Files.newInputStream(fichero);
                Reader caracteres = Files.newBufferedReader(fichero, StandardCharsets.UTF_8)) {
            IO.println("Bytes: " + cuentaBytes(bytes));
            // Descomente esta línea después de completar cuentaCaracteres.
            // IO.println("Caracteres: " + cuentaCaracteres(caracteres));
        }
    }

    /** Reutiliza el recuento de caracteres con un Reader preparado desde una conexión. */
    void pruebaRed() throws Exception {
        URLConnection conexion = RecursosLaboratorio.abreConexion("saludo.txt");
        try (Reader caracteres = new InputStreamReader(
                conexion.getInputStream(), StandardCharsets.UTF_8)) {
            IO.println("Caracteres: " + cuentaCaracteres(caracteres));
        }
    }

    /** Cuenta los bytes recibidos. El llamante abre y cierra la entrada. */
    long cuentaBytes(InputStream entrada) throws Exception {
        // TODO: recorra con read() hasta -1 y devuelva un contador long.
        // El dato devuelto por read() se guarda en un int, no en un byte.
        // No cierre entrada: lo hace el método que la ha abierto.
        throw new UnsupportedOperationException("Complete cuentaBytes");
    }

    /** Cuenta los caracteres recibidos. El llamante abre y cierra el Reader. */
    long cuentaCaracteres(Reader entrada) throws Exception {
        // TODO: reutilice el recorrido anterior; no use readLine().
        // No cierre entrada: lo hace el método que la ha abierto.
        throw new UnsupportedOperationException("Complete cuentaCaracteres");
    }
}
