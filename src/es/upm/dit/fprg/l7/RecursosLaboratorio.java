package es.upm.dit.fprg.l7;

import java.net.URI;
import java.net.URLConnection;
import java.nio.file.Path;

/** Rutas comunes y apertura de conexiones; esta clase se proporciona completa. */
class RecursosLaboratorio {
    public static final Path RECURSOS = Path.of("recursos");
    public static final Path SALIDA = Path.of("salida");
    public static final String BASE_WEB =
            "https://fprg-etsit.github.io/laboratorio7-2026/";

    /** Abre la conexión, sin leer aún el cuerpo de la respuesta. */
    static URLConnection abreConexion(String archivo) throws Exception {
        URLConnection conexion = URI.create(BASE_WEB + "recursos/" + archivo)
                .toURL().openConnection();
        conexion.setConnectTimeout(10000);
        conexion.setReadTimeout(10000);
        // Solicita que HTTP no comprima adicionalmente el cuerpo de la respuesta.
        conexion.setRequestProperty("Accept-Encoding", "identity");
        return conexion;
    }
}
