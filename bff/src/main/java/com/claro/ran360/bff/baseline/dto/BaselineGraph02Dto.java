package com.claro.ran360.bff.baseline.dto;

/**
 * Row of {@code vw_plani_baseline_dash02}: parameter compliance counts by
 * state. Mirrors the legacy {@code Baselinegraph02} JPA entity.
 */
public record BaselineGraph02Dto(String parametro, String estado, int cantidad) {
}
