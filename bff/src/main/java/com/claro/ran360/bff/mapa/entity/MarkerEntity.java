package com.claro.ran360.bff.mapa.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/** Mirrors the legacy {@code com.tracker.web.mapa.controller.Marker} JPA entity 1:1 (same table). Every column is named explicitly via {@link Column} to match the legacy snake_case columns verbatim — Hibernate's implicit {@code CamelCaseToUnderscoresNamingStrategy} does not reproduce the ~36 digit-suffixed legacy columns (e.g. {@code dl_prb_util_700}, {@code ta_0_234_mts}) from these camelCase field names, so no naming strategy is relied upon. Kept as JPA per ARCHITECTURE.md's exception for modules that already use JPA. Internal only; mapped to {@link com.claro.ran360.bff.mapa.dto.MarkerDto} before leaving the service layer. */
@Entity
@Table(name = "PLAN_MAP_SECT_CRIT_4GWEEK")
public class MarkerEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "name")
    private String name;
    @Column(name = "sector_name")
    private String sectorName;
    @Column(name = "sector_address")
    private String sectorAddress;
    @Column(name = "enodob_name")
    private String enodobName;
    @Column(name = "enodob_address")
    private String enodobAddress;
    @Column(name = "es_starlink")
    private String esStarlink;
    @Column(name = "description")
    private String description;
    @Column(name = "altura")
    private String altura;
    @Column(name = "txrx700")
    private String txrx700;
    @Column(name = "txrx1900")
    private String txrx1900;
    @Column(name = "txrx2600")
    private String txrx2600;
    @Column(name = "txrxb38")
    private String txrxb38;
    @Column(name = "txrx850")
    private String txrx850;
    @Column(name = "th_user_dl")
    private String thUserDl;
    @Column(name = "prb_dl")
    private String prbDl;
    @Column(name = "dl_scheduling_rate")
    private String dlSchedulingRate;
    @Column(name = "prioridad_sector")
    private String prioridadSector;
    @Column(name = "high_load_cellhr")
    private String highLoadCellhr;
    @Column(name = "low_th_dl_cellhr")
    private String lowThDlCellhr;
    @Column(name = "total_high_load")
    private String totalHighLoad;
    @Column(name = "total_low_th")
    private String totalLowTh;
    @Column(name = "total_cellhr")
    private String totalCellhr;
    @Column(name = "mac_volume_num_v2")
    private String macVolumeNumV2;
    @Column(name = "meta_trafico_v2")
    private String metaTraficoV2;
    @Column(name = "ta_0_234_mts")
    private String ta0234Mts;
    @Column(name = "ta_234_546_mts")
    private String ta234546Mts;
    @Column(name = "ta_546_1014_mts")
    private String ta5461014Mts;
    @Column(name = "ta_1014_1950_mts")
    private String ta10141950Mts;
    @Column(name = "ta_1950_3510_mts")
    private String ta19503510Mts;
    @Column(name = "ta_3510_6630_mts")
    private String ta35106630Mts;
    @Column(name = "ta_6630_14430_mts")
    private String ta663014430Mts;
    @Column(name = "ta_mayor_14430_mts")
    private String taMayor14430Mts;
    @Column(name = "dl_prb_util_700")
    private String dlPrbUtil700;
    @Column(name = "dl_prb_util_1900")
    private String dlPrbUtil1900;
    @Column(name = "dl_prb_util_2600")
    private String dlPrbUtil2600;
    @Column(name = "dl_prb_util_2600_b38")
    private String dlPrbUtil2600B38;
    @Column(name = "dl_prb_util_850")
    private String dlPrbUtil850;
    @Column(name = "thr_user_dl_700")
    private String thrUserDl700;
    @Column(name = "thr_user_dl_1900")
    private String thrUserDl1900;
    @Column(name = "thr_user_dl_2600")
    private String thrUserDl2600;
    @Column(name = "thr_user_dl_2600_b38")
    private String thrUserDl2600B38;
    @Column(name = "thr_user_dl_850")
    private String thrUserDl850;
    @Column(name = "usuarios_ifis")
    private String usuariosIfis;
    @Column(name = "usuarios_tdds")
    private String usuariosTdds;
    @Column(name = "electrical_tilt_700")
    private String electricalTilt700;
    @Column(name = "electrical_tilt_1900")
    private String electricalTilt1900;
    @Column(name = "electrical_tilt_2600")
    private String electricalTilt2600;
    @Column(name = "electrica_tilt_b38")
    private String electricaTiltB38;
    @Column(name = "electrical_tilt_850")
    private String electricalTilt850;
    @Column(name = "mechanical_tilt")
    private String mechanicalTilt;
    @Column(name = "antena")
    private String antena;
    @Column(name = "tipo_antena")
    private String tipoAntena;
    @Column(name = "jefatura_radio")
    private String jefaturaRadio;
    @Column(name = "region")
    private String region;
    @Column(name = "sub_region")
    private String subRegion;
    @Column(name = "departamento")
    private String departamento;
    @Column(name = "provincia")
    private String provincia;
    @Column(name = "distrito")
    private String distrito;
    @Column(name = "latitude")
    private Double latitude;
    @Column(name = "longitude")
    private Double longitude;
    @Column(name = "anio")
    private String anio;
    @Column(name = "semana")
    private String semana;
    @Column(name = "horizontal_beam")
    private String horizontalBeam;
    @Column(name = "radio")
    private String radio;
    @Column(name = "region_filter")
    private String regionFilter;
    @Column(name = "tiene_5g")
    private String tiene5g;
    @Column(name = "prb_dl_5g")
    private String prbDl5g;
    @Column(name = "req")
    private Long req;
    @Column(name = "proyecto")
    private String proyecto;
    @Column(name = "sub_proyecto")
    private String subProyecto;
    @Column(name = "estado_req")
    private String estadoReq;
    @Column(name = "f_aprobacion_req")
    private String fAprobacionReq;
    @Column(name = "gerencia_solicitante")
    private String gerenciaSolicitante;
    @Column(name = "nombre_requerimiento")
    private String nombreRequerimiento;
    @Column(name = "ot")
    private Long ot;
    @Column(name = "estado_ot")
    private String estadoOt;
    @Column(name = "tipo_trabajo")
    private String tipoTrabajo;
    @Column(name = "estado_req_trabajo")
    private String estadoReqTrabajo;
    @Column(name = "estado_trabajo")
    private String estadoTrabajo;
    @Column(name = "req_trabajo")
    private Long reqTrabajo;
    @Column(name = "tipo_trabajo_hist")
    private String tipoTrabajoHist;
    @Column(name = "tipo")
    private String tipo;
    @Column(name = "estado_constuccion_ot")
    private String estadoConstuccionOt;
    @Column(name = "alta_existe")
    private String altaExiste;
    @Column(name = "alta_req")
    private Long altaReq;
    @Column(name = "alta_ot")
    private Long altaOt;
    @Column(name = "alta_estado_ot")
    private String altaEstadoOt;
    @Column(name = "alta_proyecto")
    private String altaProyecto;
    @Column(name = "alta_nombre_req")
    private String altaNombreReq;
    @Column(name = "alta_f_aprobacion_req")
    private String altaFAprobacionReq;
    @Column(name = "poblacion")
    private Long poblacion;
    @Column(name = "trafico_terminales_5g")
    private String traficoTerminales5g;
    @Column(name = "tipo_fo")
    private String tipoFo;
    @Column(name = "req_4g")
    private String req4g;
    @Column(name = "ro_nat")
    private String roNat;
    @Column(name = "req_5g")
    private String req5g;
    @Column(name = "posible5g")
    private String posible5g;
    @Column(name = "trafico")
    private String trafico;
    @Column(name = "forecast")
    private String forecast;
    @Column(name = "ranking")
    private Long ranking;
    @Column(name = "site_name")
    private String siteName;
    @Column(name = "b2_b7")
    private String b2B7;
    @Column(name = "trafico_sector")
    private String traficoSector;
    @Column(name = "infraestructura")
    private String infraestructura;
    @Column(name = "con_capex")
    private String conCapex;

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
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

    public String getEsStarlink() {
        return esStarlink;
    }

    public String getDescription() {
        return description;
    }

    public String getAltura() {
        return altura;
    }

    public String getTxrx700() {
        return txrx700;
    }

    public String getTxrx1900() {
        return txrx1900;
    }

    public String getTxrx2600() {
        return txrx2600;
    }

    public String getTxrxb38() {
        return txrxb38;
    }

    public String getTxrx850() {
        return txrx850;
    }

    public String getThUserDl() {
        return thUserDl;
    }

    public String getPrbDl() {
        return prbDl;
    }

    public String getDlSchedulingRate() {
        return dlSchedulingRate;
    }

    public String getPrioridadSector() {
        return prioridadSector;
    }

    public String getHighLoadCellhr() {
        return highLoadCellhr;
    }

    public String getLowThDlCellhr() {
        return lowThDlCellhr;
    }

    public String getTotalHighLoad() {
        return totalHighLoad;
    }

    public String getTotalLowTh() {
        return totalLowTh;
    }

    public String getTotalCellhr() {
        return totalCellhr;
    }

    public String getMacVolumeNumV2() {
        return macVolumeNumV2;
    }

    public String getMetaTraficoV2() {
        return metaTraficoV2;
    }

    public String getTa0234Mts() {
        return ta0234Mts;
    }

    public String getTa234546Mts() {
        return ta234546Mts;
    }

    public String getTa5461014Mts() {
        return ta5461014Mts;
    }

    public String getTa10141950Mts() {
        return ta10141950Mts;
    }

    public String getTa19503510Mts() {
        return ta19503510Mts;
    }

    public String getTa35106630Mts() {
        return ta35106630Mts;
    }

    public String getTa663014430Mts() {
        return ta663014430Mts;
    }

    public String getTaMayor14430Mts() {
        return taMayor14430Mts;
    }

    public String getDlPrbUtil700() {
        return dlPrbUtil700;
    }

    public String getDlPrbUtil1900() {
        return dlPrbUtil1900;
    }

    public String getDlPrbUtil2600() {
        return dlPrbUtil2600;
    }

    public String getDlPrbUtil2600B38() {
        return dlPrbUtil2600B38;
    }

    public String getDlPrbUtil850() {
        return dlPrbUtil850;
    }

    public String getThrUserDl700() {
        return thrUserDl700;
    }

    public String getThrUserDl1900() {
        return thrUserDl1900;
    }

    public String getThrUserDl2600() {
        return thrUserDl2600;
    }

    public String getThrUserDl2600B38() {
        return thrUserDl2600B38;
    }

    public String getThrUserDl850() {
        return thrUserDl850;
    }

    public String getUsuariosIfis() {
        return usuariosIfis;
    }

    public String getUsuariosTdds() {
        return usuariosTdds;
    }

    public String getElectricalTilt700() {
        return electricalTilt700;
    }

    public String getElectricalTilt1900() {
        return electricalTilt1900;
    }

    public String getElectricalTilt2600() {
        return electricalTilt2600;
    }

    public String getElectricaTiltB38() {
        return electricaTiltB38;
    }

    public String getElectricalTilt850() {
        return electricalTilt850;
    }

    public String getMechanicalTilt() {
        return mechanicalTilt;
    }

    public String getAntena() {
        return antena;
    }

    public String getTipoAntena() {
        return tipoAntena;
    }

    public String getJefaturaRadio() {
        return jefaturaRadio;
    }

    public String getRegion() {
        return region;
    }

    public String getSubRegion() {
        return subRegion;
    }

    public String getDepartamento() {
        return departamento;
    }

    public String getProvincia() {
        return provincia;
    }

    public String getDistrito() {
        return distrito;
    }

    public Double getLatitude() {
        return latitude;
    }

    public Double getLongitude() {
        return longitude;
    }

    public String getAnio() {
        return anio;
    }

    public String getSemana() {
        return semana;
    }

    public String getHorizontalBeam() {
        return horizontalBeam;
    }

    public String getRadio() {
        return radio;
    }

    public String getRegionFilter() {
        return regionFilter;
    }

    public String getTiene5g() {
        return tiene5g;
    }

    public String getPrbDl5g() {
        return prbDl5g;
    }

    public Long getReq() {
        return req;
    }

    public String getProyecto() {
        return proyecto;
    }

    public String getSubProyecto() {
        return subProyecto;
    }

    public String getEstadoReq() {
        return estadoReq;
    }

    public String getFAprobacionReq() {
        return fAprobacionReq;
    }

    public String getGerenciaSolicitante() {
        return gerenciaSolicitante;
    }

    public String getNombreRequerimiento() {
        return nombreRequerimiento;
    }

    public Long getOt() {
        return ot;
    }

    public String getEstadoOt() {
        return estadoOt;
    }

    public String getTipoTrabajo() {
        return tipoTrabajo;
    }

    public String getEstadoReqTrabajo() {
        return estadoReqTrabajo;
    }

    public String getEstadoTrabajo() {
        return estadoTrabajo;
    }

    public Long getReqTrabajo() {
        return reqTrabajo;
    }

    public String getTipoTrabajoHist() {
        return tipoTrabajoHist;
    }

    public String getTipo() {
        return tipo;
    }

    public String getEstadoConstuccionOt() {
        return estadoConstuccionOt;
    }

    public String getAltaExiste() {
        return altaExiste;
    }

    public Long getAltaReq() {
        return altaReq;
    }

    public Long getAltaOt() {
        return altaOt;
    }

    public String getAltaEstadoOt() {
        return altaEstadoOt;
    }

    public String getAltaProyecto() {
        return altaProyecto;
    }

    public String getAltaNombreReq() {
        return altaNombreReq;
    }

    public String getAltaFAprobacionReq() {
        return altaFAprobacionReq;
    }

    public Long getPoblacion() {
        return poblacion;
    }

    public String getTraficoTerminales5g() {
        return traficoTerminales5g;
    }

    public String getTipoFo() {
        return tipoFo;
    }

    public String getReq4g() {
        return req4g;
    }

    public String getRoNat() {
        return roNat;
    }

    public String getReq5g() {
        return req5g;
    }

    public String getPosible5g() {
        return posible5g;
    }

    public String getTrafico() {
        return trafico;
    }

    public String getForecast() {
        return forecast;
    }

    public Long getRanking() {
        return ranking;
    }

    public String getSiteName() {
        return siteName;
    }

    public String getB2B7() {
        return b2B7;
    }

    public String getTraficoSector() {
        return traficoSector;
    }

    public String getInfraestructura() {
        return infraestructura;
    }

    public String getConCapex() {
        return conCapex;
    }

}
