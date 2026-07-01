package com.claro.ran360.bff.mapa.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/** Mirrors the legacy {@code com.tracker.web.mapa.controller.PlotConstruccion} JPA entity 1:1 (same table, same implicit column mapping) — kept as JPA per ARCHITECTURE.md's exception for modules that already use JPA. Internal only; mapped to {@link com.claro.ran360.bff.mapa.dto.PlotConstruccionDto} before leaving the service layer. */
@Entity
@Table(name = "PLANI_PLOT_CONSTRUCCION")
public class PlotConstruccionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String tipoSeguimiento;
    private String ot;
    private String codigosite;
    private String nombresite;
    private String estadoSitio;
    private String tipoEstacion;
    private String statusOt;
    private Double latitud;
    private Double longitud;

    public Long getId() {
        return id;
    }

    public String getTipoSeguimiento() {
        return tipoSeguimiento;
    }

    public String getOt() {
        return ot;
    }

    public String getCodigosite() {
        return codigosite;
    }

    public String getNombresite() {
        return nombresite;
    }

    public String getEstadoSitio() {
        return estadoSitio;
    }

    public String getTipoEstacion() {
        return tipoEstacion;
    }

    public String getStatusOt() {
        return statusOt;
    }

    public Double getLatitud() {
        return latitud;
    }

    public Double getLongitud() {
        return longitud;
    }

}
