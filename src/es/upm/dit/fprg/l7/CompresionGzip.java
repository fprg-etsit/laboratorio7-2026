package es.upm.dit.fprg.l7;

import module java.base;

/** Ampliación: colocar la compresión en la capa adecuada. */
class CompresionGzip {
    void main() throws Exception {
        Files.createDirectories(Path.of("salida"));
        Path texto = Path.of("recursos/medidas.txt");
        Path comprimido = Path.of("recursos/medidas.txt.gz");
        Path interpretado = Path.of("salida/medidas-sin-descomprimir.txt");
        Path nuevoComprimido = Path.of("salida/medidas.txt.gz");
        Path recuperado = Path.of("salida/medidas-recuperadas.txt");

        // Deje activa solo la llamada que corresponda al experimento del guion.
        interpretaSinDescomprimir(comprimido, interpretado);
        // muestraComprimido(comprimido);
        // comprime(texto, nuevoComprimido);
        // descomprime(nuevoComprimido, recuperado);
    }

    /** Demuestra qué sucede al interpretar el GZIP como texto sin descomprimirlo. */
    void interpretaSinDescomprimir(Path origen, Path destino) throws Exception {
        new CopiaFicheros().copiaComoTexto(origen, destino);
        IO.println("Interpretación incorrecta guardada en: " + destino);
    }

    /** Descomprime, decodifica UTF-8 y reutiliza copiaLineas. */
    void muestraComprimido(Path fichero) throws Exception {
        // TODO: fuente -> GZIPInputStream -> InputStreamReader -> BufferedReader.
        // Use new CopiaLineas().copiaLineas(entrada, salida).
        // Prepare salida como PrintWriter de System.out y vacíela con flush().
        // Cierre entrada; no cierre la consola.
        throw new Exception("Complete muestraComprimido");
    }

    /** Comprime los bytes de origen en un fichero GZIP. */
    void comprime(Path origen, Path destino) throws Exception {
        // TODO: GZIPOutputStream envuelve la salida al fichero.
        // Reutilice new CopiaFicheros().copia(entrada, salida) y cierre ambos flujos.
        throw new Exception("Complete comprime");
    }

    /** Recupera los bytes originales de un fichero GZIP. */
    void descomprime(Path origen, Path destino) throws Exception {
        // TODO: GZIPInputStream envuelve la entrada del fichero.
        // Reutilice copia(entrada, salida); no es necesario interpretar caracteres.
        // Cierre ambos flujos al terminar.
        throw new Exception("Complete descomprime");
    }
}
