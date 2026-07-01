package com.claro.ran360.bff.baseline.dto;

/**
 * Row of {@code vw_plani_baseline_dash05}: parameter compliance counts by
 * region and MO class. Mirrors the legacy {@code Baselinegraph05} JPA
 * entity.
 */
public record BaselineGraph05Dto(String region, String clase, String estado, int cantidad) {
}
