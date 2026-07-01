package com.claro.ran360.bff.baseline.dto;

/**
 * Row of {@code vw_plani_baseline_dash01}: MO class compliance counts by
 * state. Mirrors the legacy {@code Baselinegraph01} JPA entity.
 */
public record BaselineGraph01Dto(String clase, String estado, int cantidad) {
}
