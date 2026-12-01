#pragma description ZIP del laboratorio 7
#pragma endian little

// Solo para el paquete didactico: ZIP clasico, sin comentario ni ZIP64.
// La cabecera final ocupa los ultimos 22 bytes de ese fichero.
struct FinDirectorio {
    u32 firma;
    u16 disco;
    u16 disco_del_directorio;
    u16 entradas_en_disco;
    u16 numero_de_entradas;
    u32 bytes_del_directorio;
    u32 posicion_del_directorio;
    u16 longitud_del_comentario;
};

struct CabeceraLocal {
    u32 firma;
    u16 version_necesaria;
    u16 indicadores;
    u16 metodo_compresion;
    u16 hora_DOS;
    u16 fecha_DOS;
    u32 crc;
    u32 tamano_comprimido;
    u32 tamano_original;
    u16 longitud_nombre;
    u16 longitud_extra;
    char nombre[longitud_nombre];
    u8 extra[longitud_extra];
    u8 datos_comprimidos[tamano_comprimido];
};

struct EntradaDirectorio {
    u32 firma;
    u16 version_creadora;
    u16 version_necesaria;
    u16 indicadores;
    u16 metodo_compresion;
    u16 hora_DOS;
    u16 fecha_DOS;
    u32 crc;
    u32 tamano_comprimido;
    u32 tamano_original;
    u16 longitud_nombre;
    u16 longitud_extra;
    u16 longitud_comentario;
    u16 disco_inicio;
    u16 atributos_internos;
    u32 atributos_externos;
    u32 posicion_cabecera_local;
    char nombre[longitud_nombre];
    u8 extra[longitud_extra];
    char comentario[longitud_comentario];
};

FinDirectorio fin @ (builtin::std::mem::size() - 22);
EntradaDirectorio directorio[fin.numero_de_entradas]
    @ fin.posicion_del_directorio;
CabeceraLocal ficheros[fin.numero_de_entradas] @ 0;
