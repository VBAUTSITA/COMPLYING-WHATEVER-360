package com.claro.ran360.bff.mapa.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/** Mirrors the legacy {@code com.tracker.web.mapa.controller.Marker5G} JPA entity 1:1 (same table, same implicit column mapping) — kept as JPA per ARCHITECTURE.md's exception for modules that already use JPA. Internal only; mapped to {@link com.claro.ran360.bff.mapa.dto.Marker5GDto} before leaving the service layer. */
@Entity
@Table(name = "PLAN_5GWEEK")
public class Marker5GEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String sectorName;
    private String description;
    private Double latitude;
    private Double longitude;
    private String horizontalBeam;
    private String radio;
    private String accRealPct;
    private String prbDlPct;
    private String prbUlPct;
    private String avgCqi;
    private String uplinkInterference;
    private String userRrcAvg;
    private String reteRealPct;
    private String thUserDlMbps;
    private String thUserUlMbps;
    private String anchoBanda;
    private String traficoDlGb;
    private String traficoUlGb;
    private String prbDlN78Pct;
    private String prbDlN7Pct;

    public Long getId() {
        return id;
    }

    public String getSectorName() {
        return sectorName;
    }

    public String getDescription() {
        return description;
    }

    public Double getLatitude() {
        return latitude;
    }

    public Double getLongitude() {
        return longitude;
    }

    public String getHorizontalBeam() {
        return horizontalBeam;
    }

    public String getRadio() {
        return radio;
    }

    public String getAccRealPct() {
        return accRealPct;
    }

    public String getPrbDlPct() {
        return prbDlPct;
    }

    public String getPrbUlPct() {
        return prbUlPct;
    }

    public String getAvgCqi() {
        return avgCqi;
    }

    public String getUplinkInterference() {
        return uplinkInterference;
    }

    public String getUserRrcAvg() {
        return userRrcAvg;
    }

    public String getReteRealPct() {
        return reteRealPct;
    }

    public String getThUserDlMbps() {
        return thUserDlMbps;
    }

    public String getThUserUlMbps() {
        return thUserUlMbps;
    }

    public String getAnchoBanda() {
        return anchoBanda;
    }

    public String getTraficoDlGb() {
        return traficoDlGb;
    }

    public String getTraficoUlGb() {
        return traficoUlGb;
    }

    public String getPrbDlN78Pct() {
        return prbDlN78Pct;
    }

    public String getPrbDlN7Pct() {
        return prbDlN7Pct;
    }

}
