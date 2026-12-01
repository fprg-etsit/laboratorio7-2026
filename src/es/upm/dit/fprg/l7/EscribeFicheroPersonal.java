package es.upm.dit.fprg.l7;

import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.time.LocalDateTime;

/** un identificador local y un contenido propio. */
class EscribeFicheroPersonal {
    public static final Path FICHERO = Path.of("/tmp/fprg-l7.txt");

    void main() throws Exception {
        String nombre = "Escriba aquí su nombre";
        creaFichero(nombre);
        IO.println("Fichero escrito: " + FICHERO);
    }

    /** Escribe dos líneas: el nombre y la fecha y hora de esta ejecución. */
    void creaFichero(String nombre) throws Exception {
        try (PrintWriter salida = new PrintWriter(FICHERO.toFile(), StandardCharsets.UTF_8)) {
            // TODO: escriba el nombre en una línea.

            // TODO: escriba LocalDateTime.now() en otra línea.

            if (salida.checkError()) {
                throw new Exception("No se ha podido escribir el fichero");
            }
        }
    }
}
