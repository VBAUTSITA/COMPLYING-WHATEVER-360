package com.claro.ran360.bff.mapa.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/** Mirrors the legacy {@code com.tracker.web.mapa.controller.Marker5G} JPA entity 1:1 (same table). Every column is named explicitly via {@link Column} to match the legacy snake_case columns verbatim — Hibernate's implicit {@code CamelCaseToUnderscoresNamingStrategy} does not reproduce the digit-suffixed legacy columns (e.g. {@code prb_dl_n78_pct}) from these camelCase field names, so no naming strategy is relied upon. Kept as JPA per ARCHITECTURE.md's exception for modules that already use JPA. Internal only; mapped to {@link com.claro.ran360.bff.mapa.dto.Marker5GDto} before leaving the service layer. */
@Entity
@Table(name = "PLAN_5GWEEK")
public class Marker5GEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "sector_name")
    private String sectorName;
    @Column(name = "description")
    private String description;
    @Column(name = "latitude")
    private Double latitude;
    @Column(name = "longitude")
    private Double longitude;
    @Column(name = "horizontal_beam")
    private String horizontalBeam;
    @Column(name = "radio")
    private String radio;
    @Column(name = "acc_real_pct")
    private String accRealPct;
    @Column(name = "prb_dl_pct")
    private String prbDlPct;
    @Column(name = "prb_ul_pct")
    private String prbUlPct;
    @Column(name = "avg_cqi")
    private String avgCqi;
    @Column(name = "uplink_interference")
    private String uplinkInterference;
    @Column(name = "user_rrc_avg")
    private String userRrcAvg;
    @Column(name = "rete_real_pct")
    private String reteRealPct;
    @Column(name = "th_user_dl_mbps")
    private String thUserDlMbps;
    @Column(name = "th_user_ul_mbps")
    private String thUserUlMbps;
    @Column(name = "ancho_banda")
    private String anchoBanda;
    @Column(name = "trafico_dl_gb")
    private String traficoDlGb;
    @Column(name = "trafico_ul_gb")
    private String traficoUlGb;
    @Column(name = "prb_dl_n78_pct")
    private String prbDlN78Pct;
    @Column(name = "prb_dl_n7_pct")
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
