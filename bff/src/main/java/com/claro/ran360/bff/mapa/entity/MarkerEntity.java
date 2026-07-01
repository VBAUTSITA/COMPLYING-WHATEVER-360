package com.claro.ran360.bff.mapa.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/** Mirrors the legacy {@code com.tracker.web.mapa.controller.Marker} JPA entity 1:1 (same table, same implicit column mapping) — kept as JPA per ARCHITECTURE.md's exception for modules that already use JPA. Internal only; mapped to {@link com.claro.ran360.bff.mapa.dto.MarkerDto} before leaving the service layer. */
@Entity
@Table(name = "PLAN_MAP_SECT_CRIT_4GWEEK")
public class MarkerEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String sectorName;
    private String sectorAddress;
    private String enodobName;
    private String enodobAddress;
    private String esStarlink;
    private String description;
    private String altura;
    private String txrx700;
    private String txrx1900;
    private String txrx2600;
    private String txrxb38;
    private String txrx850;
    private String thUserDl;
    private String prbDl;
    private String dlSchedulingRate;
    private String prioridadSector;
    private String highLoadCellhr;
    private String lowThDlCellhr;
    private String totalHighLoad;
    private String totalLowTh;
    private String totalCellhr;
    private String macVolumeNumV2;
    private String metaTraficoV2;
    private String ta0234Mts;
    private String ta234546Mts;
    private String ta5461014Mts;
    private String ta10141950Mts;
    private String ta19503510Mts;
    private String ta35106630Mts;
    private String ta663014430Mts;
    private String taMayor14430Mts;
    private String dlPrbUtil700;
    private String dlPrbUtil1900;
    private String dlPrbUtil2600;
    private String dlPrbUtil2600B38;
    private String dlPrbUtil850;
    private String thrUserDl700;
    private String thrUserDl1900;
    private String thrUserDl2600;
    private String thrUserDl2600B38;
    private String thrUserDl850;
    private String usuariosIfis;
    private String usuariosTdds;
    private String electricalTilt700;
    private String electricalTilt1900;
    private String electricalTilt2600;
    private String electricaTiltB38;
    private String electricalTilt850;
    private String mechanicalTilt;
    private String antena;
    private String tipoAntena;
    private String jefaturaRadio;
    private String region;
    private String subRegion;
    private String departamento;
    private String provincia;
    private String distrito;
    private Double latitude;
    private Double longitude;
    private String anio;
    private String semana;
    private String horizontalBeam;
    private String radio;
    private String regionFilter;
    private String tiene5g;
    private String prbDl5g;
    private Long req;
    private String proyecto;
    private String subProyecto;
    private String estadoReq;
    private String fAprobacionReq;
    private String gerenciaSolicitante;
    private String nombreRequerimiento;
    private Long ot;
    private String estadoOt;
    private String tipoTrabajo;
    private String estadoReqTrabajo;
    private String estadoTrabajo;
    private Long reqTrabajo;
    private String tipoTrabajoHist;
    private String tipo;
    private String estadoConstuccionOt;
    private String altaExiste;
    private Long altaReq;
    private Long altaOt;
    private String altaEstadoOt;
    private String altaProyecto;
    private String altaNombreReq;
    private String altaFAprobacionReq;
    private Long poblacion;
    private String traficoTerminales5g;
    private String tipoFo;
    private String req4g;
    private String roNat;
    private String req5g;
    private String posible5g;
    private String trafico;
    private String forecast;
    private Long ranking;
    private String siteName;
    private String b2B7;
    private String traficoSector;
    private String infraestructura;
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
