package es.upm.dit.fprg.l7;

import module java.base;

/** Un mismo recorrido por líneas con distintas fuentes y destinos. */
class CopiaLineas {
    void main() throws Exception {
        Files.createDirectories(Path.of("salida"));
        copiaDesdeFichero();
        // copiaDesdeRed("https://fprg-etsit.github.io/laboratorio7-2026/recursos/saludo.txt");
        // copiaDesdeRed("https://fprg-etsit.github.io/laboratorio7-2026/index.html");
    }

    /** Prepara la lectura del fichero de texto y pregunta dónde escribir las líneas. */
    void copiaDesdeFichero() throws Exception {
        Path fichero = Path.of("recursos/saludo.txt");
        BufferedReader entrada = Files.newBufferedReader(fichero, StandardCharsets.UTF_8);
        copiaADestino(entrada);
    }

    /** Prepara la lectura de la conexión y pregunta dónde escribir las líneas. */
    void copiaDesdeRed(String direccion) throws Exception {
        URLConnection conexion = URI.create(direccion).toURL().openConnection();
        BufferedReader entrada = new BufferedReader(new InputStreamReader(
                conexion.getInputStream(), StandardCharsets.UTF_8));
        copiaADestino(entrada);
    }

    /** Selecciona la salida indicada por el usuario; la entrada ya está abierta. */
    void copiaADestino(BufferedReader entrada) throws Exception {
        String destino = IO.readln("Destino ('-' para la consola o una ruta de fichero): ");
        if (destino.equals("-")) {
            PrintWriter salida = new PrintWriter(System.out);
            copiaLineas(entrada, salida);
            salida.flush();
        } else {
            PrintWriter salida = new PrintWriter(Path.of(destino).toFile());
            copiaLineas(entrada, salida);
            salida.flush();
        }
    }

    /** Copia las líneas. El llamante proporciona los flujos. */
    void copiaLineas(BufferedReader entrada, PrintWriter salida) throws Exception {
        // TODO: recorra con readLine() hasta null y escriba cada línea con salida.println(...).
        throw new Exception("Complete copiaLineas");
    }
}
