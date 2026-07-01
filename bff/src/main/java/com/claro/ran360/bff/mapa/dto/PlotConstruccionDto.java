package com.claro.ran360.bff.mapa.dto;

/** Mirrors com.claro.ran360.bff.mapa.entity.PlotConstruccionEntity (table PLANI_PLOT_CONSTRUCCION) — plain data carrier returned to the frontend. */
public record PlotConstruccionDto(
        Long id,
        String tipoSeguimiento,
        String ot,
        String codigosite,
        String nombresite,
        String estadoSitio,
        String tipoEstacion,
        String statusOt,
        Double latitud,
        Double longitud) {
}
