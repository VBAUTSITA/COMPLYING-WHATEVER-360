package com.claro.ran360.bff.mapa.dto;

/** Mirrors com.claro.ran360.bff.mapa.entity.MarkerFullEntity (view VW_PLAN_MAP_SITES_MAS_SECTORES) — plain data carrier returned to the frontend for the legacy /api/pointsFull parity endpoint. */
public record MarkerFullDto(
        Long id,
        String nodo,
        String siteNameAddress,
        Double latitudSitio,
        Double longitudSitio,
        String tecnologias,
        String sectorName,
        String sectorAddress,
        String enodobName,
        String enodobAddress,
        String description,
        String altura,
        Double latitudSector,
        Double longitudSector) {
}
