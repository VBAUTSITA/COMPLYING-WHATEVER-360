package com.claro.ran360.bff.interferencia.dto;

/**
 * Reduced projection of {@link InterferenciaDto} for the legal case listing
 * (the column subset shown by the legacy {@code interferencia_legal.html}).
 */
public record InterferenciaLegalDto(
        String nroCaso,
        String siteCode,
        String nameSite,
        String tipoFuente,
        String bandaAfectada,
        String direccionInterferencia,
        String nivelInterferencia,
        String coordenadasInterferencia,
        String rutaArchivo,
        String departamento,
        String cartaDenuncia) {

    public static InterferenciaLegalDto from(InterferenciaDto dto) {
        return new InterferenciaLegalDto(
                dto.nroCaso(),
                dto.siteCode(),
                dto.nameSite(),
                dto.tipoFuente(),
                dto.bandaAfectada(),
                dto.direccionInterferencia(),
                dto.nivelInterferencia(),
                dto.coordenadasInterferencia(),
                dto.rutaArchivo(),
                dto.departamento(),
                dto.cartaDenuncia());
    }
}
