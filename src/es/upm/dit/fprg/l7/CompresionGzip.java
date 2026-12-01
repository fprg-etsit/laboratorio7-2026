package es.upm.dit.fprg.l7;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/** Ampliación: colocar la compresión en la capa adecuada. */
class CompresionGzip {
    void main() throws Exception {
        Files.createDirectories(RecursosLaboratorio.SALIDA);
        Path texto = RecursosLaboratorio.RECURSOS.resolve("medidas.txt");
        Path comprimido = RecursosLaboratorio.RECURSOS.resolve("medidas.txt.gz");
        Path interpretado = RecursosLaboratorio.SALIDA.resolve("medidas-sin-descomprimir.txt");
        Path nuevoComprimido = RecursosLaboratorio.SALIDA.resolve("medidas.txt.gz");
        Path recuperado = RecursosLaboratorio.SALIDA.resolve("medidas-recuperadas.txt");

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
        // Prepare salida como PrintWriter de System.out; haga flush y compruebe checkError.
        // Cierre la entrada con try; no cierre la consola.
        throw new UnsupportedOperationException("Complete muestraComprimido");
    }

    /** Comprime los bytes de origen en un fichero GZIP. */
    void comprime(Path origen, Path destino) throws Exception {
        // TODO: GZIPOutputStream envuelve la salida al fichero.
        // Reutilice new CopiaFicheros().copia(entrada, salida).
        throw new UnsupportedOperationException("Complete comprime");
    }

    /** Recupera los bytes originales de un fichero GZIP. */
    void descomprime(Path origen, Path destino) throws Exception {
        // TODO: GZIPInputStream envuelve la entrada del fichero.
        // Reutilice copia(entrada, salida); no es necesario interpretar caracteres.
        throw new UnsupportedOperationException("Complete descomprime");
    }
}
