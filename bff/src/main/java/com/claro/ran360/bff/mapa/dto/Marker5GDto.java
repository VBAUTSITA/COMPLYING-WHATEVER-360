package com.claro.ran360.bff.mapa.dto;

/** Mirrors com.claro.ran360.bff.mapa.entity.Marker5GEntity (table PLAN_5GWEEK) — plain data carrier returned to the frontend. */
public record Marker5GDto(
        Long id,
        String sectorName,
        String description,
        Double latitude,
        Double longitude,
        String horizontalBeam,
        String radio,
        String accRealPct,
        String prbDlPct,
        String prbUlPct,
        String avgCqi,
        String uplinkInterference,
        String userRrcAvg,
        String reteRealPct,
        String thUserDlMbps,
        String thUserUlMbps,
        String anchoBanda,
        String traficoDlGb,
        String traficoUlGb,
        String prbDlN78Pct,
        String prbDlN7Pct) {
}
