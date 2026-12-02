package es.upm.dit.fprg.l7;

import module java.base;

/** El mismo recorrido puede utilizar distintas fuentes de datos. */
class CuentaBytesYCaracteres {
    void main() throws Exception {
        pruebaFichero();
        // pruebaRed();
    }

    /** Abre por separado el fichero como bytes y como caracteres. */
    void pruebaFichero() throws Exception {
        Path fichero = Path.of("recursos/saludo.txt");
        InputStream bytes = Files.newInputStream(fichero);
        IO.println("Bytes: " + cuentaBytes(bytes));
        bytes.close();

        Reader caracteres = Files.newBufferedReader(fichero, StandardCharsets.UTF_8);
        // Descomente esta línea después de haber completado cuentaCaracteres.
        // IO.println("Caracteres: " + cuentaCaracteres(caracteres));
        caracteres.close();
    }

    /** Reutiliza el recuento de caracteres con un Reader preparado desde una conexión. */
    void pruebaRed() throws Exception {
        URLConnection conexion = URI.create(
                "https://fprg-etsit.github.io/laboratorio7-2026/recursos/saludo.txt")
                .toURL().openConnection();
        Reader caracteres = new InputStreamReader(
                conexion.getInputStream(), StandardCharsets.UTF_8);
        IO.println("Caracteres: " + cuentaCaracteres(caracteres));
        caracteres.close();
    }

    /** Cuenta los bytes recibidos. El llamante proporciona la entrada. */
    int cuentaBytes(InputStream entrada) throws Exception {
        // TODO: recorra con read() hasta encontrar -1 y devuelva el valor de un contador.
        // Nota: El dato devuelto por read() se guarda en un int, no en un byte.
        throw new Exception("Pendiente de completar cuentaBytes");
    }

    /** Cuenta los caracteres recibidos. El llamante proporciona el Reader. */
    int cuentaCaracteres(Reader entrada) throws Exception {
        // TODO: reutilice el recorrido anterior; no use readLine().
        // No cierre entrada: lo hace el método que la ha abierto.
        throw new Exception("Pendiente de completar cuentaCaracteres");
    }
}
