package com.claro.ran360.bff.mapa.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/** Mirrors the legacy {@code com.tracker.web.mapa.controller.MarkerSites} JPA entity 1:1 (same table, same implicit column mapping) — kept as JPA per ARCHITECTURE.md's exception for modules that already use JPA. Internal only; mapped to {@link com.claro.ran360.bff.mapa.dto.MarkerSitesDto} before leaving the service layer. */
@Entity
@Table(name = "PLAN_MAP_CAPA_SITES_WEEK")
public class MarkerSitesEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String siteNameAdress;
    private String siteName;
    private String siteAddress;
    private Double storedXLocation;
    private Double storedYLocation;
    private String tecnologias;
    private String alturaMts;
    private String tx;
    private String equipo;
    private String gsm;
    private String umts;
    private String lte;
    private String nr;
    private String nombdep;
    private String nombprov;
    private String nombdist;
    private String codigoDis;
    private String subRegion;
    private String jefe;

    public Long getId() {
        return id;
    }

    public String getSiteNameAdress() {
        return siteNameAdress;
    }

    public String getSiteName() {
        return siteName;
    }

    public String getSiteAddress() {
        return siteAddress;
    }

    public Double getStoredXLocation() {
        return storedXLocation;
    }

    public Double getStoredYLocation() {
        return storedYLocation;
    }

    public String getTecnologias() {
        return tecnologias;
    }

    public String getAlturaMts() {
        return alturaMts;
    }

    public String getTx() {
        return tx;
    }

    public String getEquipo() {
        return equipo;
    }

    public String getGsm() {
        return gsm;
    }

    public String getUmts() {
        return umts;
    }

    public String getLte() {
        return lte;
    }

    public String getNr() {
        return nr;
    }

    public String getNombdep() {
        return nombdep;
    }

    public String getNombprov() {
        return nombprov;
    }

    public String getNombdist() {
        return nombdist;
    }

    public String getCodigoDis() {
        return codigoDis;
    }

    public String getSubRegion() {
        return subRegion;
    }

    public String getJefe() {
        return jefe;
    }

}
