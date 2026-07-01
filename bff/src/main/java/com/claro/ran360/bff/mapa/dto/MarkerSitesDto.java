package com.claro.ran360.bff.mapa.dto;

/** Mirrors com.claro.ran360.bff.mapa.entity.MarkerSitesEntity (table PLAN_MAP_CAPA_SITES_WEEK) — plain data carrier returned to the frontend. */
public record MarkerSitesDto(
        Long id,
        String siteNameAdress,
        String siteName,
        String siteAddress,
        Double storedXLocation,
        Double storedYLocation,
        String tecnologias,
        String alturaMts,
        String tx,
        String equipo,
        String gsm,
        String umts,
        String lte,
        String nr,
        String nombdep,
        String nombprov,
        String nombdist,
        String codigoDis,
        String subRegion,
        String jefe) {
}
