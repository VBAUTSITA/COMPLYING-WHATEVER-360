package com.claro.ran360.bff.mapas.dto;

/** Mirrors com.claro.ran360.bff.mapas.entity.ArchivoEntity — one uploaded map layer file. */
public record ArchivoDto(
        Long id,
        String nombreArchivoCapa,
        String archivoCapa,
        String descripcionCapa,
        String usuarioArchivo,
        String fechaCarga) {
}
