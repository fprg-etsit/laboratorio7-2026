#pragma description PNG del laboratorio 7
#pragma endian big

// Patron didactico autocontenido. No descodifica los pixeles.
struct IHDR {
    u32 ancho;
    u32 alto;
    u8 bits_por_muestra;
    u8 tipo_de_color;
    u8 compresion;
    u8 filtro;
    u8 entrelazado;
};

struct Bloque {
    u32 longitud;
    char tipo[4];
    if (tipo == "IHDR") {
        IHDR cabecera;
    } else if (tipo == "tEXt") {
        char clave[];
        char texto[longitud - sizeof(clave)];
    } else {
        u8 datos[longitud];
    }
    u32 crc;
};

struct PNG {
    u8 firma[8];
    Bloque bloques[while($ < builtin::std::mem::size())];
};

PNG png @ 0;
