package com.claro.ran360.bff.baseline.dto;

/**
 * Row of {@code vw_plani_baseline_dash04}: baseline totals used for the
 * dashboard KPI cards. Mirrors the legacy {@code Baselinegraph04} JPA
 * entity ({@code cantidad_mbts} / {@code cantidad_parametros}), renamed to
 * camelCase here to match BFF DTO conventions.
 */
public record BaselineGraph04Dto(int cantidadMbts, int cantidadParametros) {
}
