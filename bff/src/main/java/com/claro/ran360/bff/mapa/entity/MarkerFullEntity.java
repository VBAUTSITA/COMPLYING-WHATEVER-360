package com.claro.ran360.bff.mapa.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/** Mirrors the legacy {@code com.tracker.web.mapa.controller.MarkerFull} JPA entity 1:1 — backs the legacy {@code GET /api/pointsFull} endpoint over the {@code VW_PLAN_MAP_SITES_MAS_SECTORES} view. Every column is named explicitly via {@link Column}, traced verbatim to the legacy entity. Kept as JPA per ARCHITECTURE.md's exception for modules that already use JPA. Internal only; mapped to {@link com.claro.ran360.bff.mapa.dto.MarkerFullDto} before leaving the service layer. */
@Entity
@Table(name = "VW_PLAN_MAP_SITES_MAS_SECTORES")
public class MarkerFullEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "nodo")
    private String nodo;
    @Column(name = "site_name_address")
    private String siteNameAddress;
    @Column(name = "latitud_sitio")
    private Double latitudSitio;
    @Column(name = "longitud_sitio")
    private Double longitudSitio;
    @Column(name = "tecnologias")
    private String tecnologias;
    @Column(name = "sector_name")
    private String sectorName;
    @Column(name = "sector_address")
    private String sectorAddress;
    @Column(name = "enodob_name")
    private String enodobName;
    @Column(name = "enodob_address")
    private String enodobAddress;
    @Column(name = "description")
    private String description;
    @Column(name = "altura")
    private String altura;
    @Column(name = "latitud_sector")
    private Double latitudSector;
    @Column(name = "longitud_sector")
    private Double longitudSector;

    public Long getId() {
        return id;
    }

    public String getNodo() {
        return nodo;
    }

    public String getSiteNameAddress() {
        return siteNameAddress;
    }

    public Double getLatitudSitio() {
        return latitudSitio;
    }

    public Double getLongitudSitio() {
        return longitudSitio;
    }

    public String getTecnologias() {
        return tecnologias;
    }

    public String getSectorName() {
        return sectorName;
    }

    public String getSectorAddress() {
        return sectorAddress;
    }

    public String getEnodobName() {
        return enodobName;
    }

    public String getEnodobAddress() {
        return enodobAddress;
    }

    public String getDescription() {
        return description;
    }

    public String getAltura() {
        return altura;
    }

    public Double getLatitudSector() {
        return latitudSector;
    }

    public Double getLongitudSector() {
        return longitudSector;
    }

}
