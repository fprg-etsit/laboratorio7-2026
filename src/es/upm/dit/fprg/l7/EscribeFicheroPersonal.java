package es.upm.dit.fprg.l7;

import module java.base;

/** un identificador local y un contenido propio. */
class EscribeFicheroPersonal {
    public static final Path RUTAFICHERO = Path.of("/tmp/fprg-l7.txt");

    void main() throws Exception {
        String nombre = ""; // <-- Escriba aquí su nombre de usuario
        creaFichero(nombre);
        IO.println("Fichero escrito: " + RUTAFICHERO);
    }

    /** Escribe dos líneas: el nombre y la fecha y hora de esta ejecución. */
    void creaFichero(String nombre) throws Exception {
        PrintWriter salida = new PrintWriter(RUTAFICHERO.toFile());
        // TODO: escriba una línea del fichero con su nombre.

        // TODO: escriba otra línea del fichero con la fecha/hora actuales
        // (con LocalDateTime.now() ).

        salida.close();

        // Si ve que no funciona, incluya estas líneas a continuación,
        // para buscar la causa del error
        // if (salida.checkError()) {
        //     throw new Exception("No se ha podido escribir el fichero");
        // }
    }
}
