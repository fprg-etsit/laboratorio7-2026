package es.upm.dit.fprg.l7;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.URLConnection;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/** Un mismo recorrido por líneas con distintas fuentes y destinos. */
class CopiaLineas {
    void main() throws Exception {
        Files.createDirectories(RecursosLaboratorio.SALIDA);
        copiaDesdeFichero();
        // copiaDesdeRed();
    }

    /** Prepara la lectura del fichero de texto y pregunta dónde escribir las líneas. */
    void copiaDesdeFichero() throws Exception {
        try (BufferedReader entrada = Files.newBufferedReader(
                RecursosLaboratorio.RECURSOS.resolve("saludo.txt"), StandardCharsets.UTF_8)) {
            copiaADestino(entrada);
        }
    }

    /** Prepara la lectura de la conexión y pregunta dónde escribir las líneas. */
    void copiaDesdeRed() throws Exception {
        URLConnection conexion = RecursosLaboratorio.abreConexion("saludo.txt");
        try (BufferedReader entrada = new BufferedReader(new InputStreamReader(
                conexion.getInputStream(), StandardCharsets.UTF_8))) {
            copiaADestino(entrada);
        }
    }

    /** Selecciona la salida indicada por el usuario; la entrada ya está abierta. */
    void copiaADestino(BufferedReader entrada) throws Exception {
        String destino = IO.readln("Destino ('-' para la consola o una ruta de fichero): ");
        if (destino.equals("-")) {
            PrintWriter salida = new PrintWriter(System.out, false, StandardCharsets.UTF_8);
            copiaLineas(entrada, salida);
            salida.flush();
            if (salida.checkError()) {
                throw new Exception("No se ha podido escribir en la consola");
            }
            // No cierre este escritor: también cerraría System.out.
        } else {
            try (PrintWriter salida = new PrintWriter(Path.of(destino).toFile(), StandardCharsets.UTF_8)) {
                copiaLineas(entrada, salida);
                salida.flush();
                if (salida.checkError()) {
                    throw new Exception("No se ha podido escribir el fichero");
                }
            }
        }
    }

    /** Copia las líneas. El llamante prepara y cierra los flujos cuando corresponde. */
    void copiaLineas(BufferedReader entrada, PrintWriter salida) throws Exception {
        // TODO: recorra con readLine() hasta null y escriba cada línea con salida.println(...).
        // No cierre aquí ni entrada ni salida.
        throw new UnsupportedOperationException("Complete copiaLineas");
    }
}
