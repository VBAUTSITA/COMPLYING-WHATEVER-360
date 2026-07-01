package com.claro.ran360.bff.interferencia.dto;

import java.time.LocalDate;

/**
 * One interference case row, sourced from either OPTI_INTERFREQ_SAVED
 * (current) or OPTI_INTERFREQ_SAVED_HIST (historical), mirroring the legacy
 * {@code com.tracker.web.interferencia.model.Interferencia} bean.
 */
public record InterferenciaDto(
        Integer interId,
        Integer interIdHist,
        String nroCaso,
        String siteCode,
        String nameSite,
        String bandaAfectada,
        String rutaArchivo,
        String subRegion,
        String departamento,
        String clusterName,
        String distrito,
        String celdasAfectadas,
        String responsableCaza,
        String crqNumber,
        LocalDate dateCrqEnvio,
        String weekCrqEnvio,
        String prioridCeldas,
        String prioridNivelInterfer,
        LocalDate fechaRecepcionReportOym,
        String weekRecepcionReportOym,
        String tipoFuente,
        String areaNotificacion,
        String dateNotification,
        String visitOym,
        String estatusArea,
        String subestatus,
        String responsableArea,
        String cartaDenuncia,
        String cargoMtc,
        String fechaSolucionMtc,
        String fechaDeCese,
        String detallesInterferencia,
        LocalDate fechaHistorial,
        String usuarioInterferencia,
        String fechaInterferencia,
        String fechaCorrectivoHfc,
        String fechaRptaMtc,
        LocalDate fechaRegistroSite,
        String direccionInterferencia,
        String nivelInterferencia,
        String coordenadasInterferencia,
        String fechaRegistroSiteDate) {
}
