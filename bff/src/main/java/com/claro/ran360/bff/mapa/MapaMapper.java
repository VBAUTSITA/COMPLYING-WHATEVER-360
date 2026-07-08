package com.claro.ran360.bff.mapa;

import com.claro.ran360.bff.mapa.dto.Marker5GDto;
import com.claro.ran360.bff.mapa.dto.MarkerDto;
import com.claro.ran360.bff.mapa.dto.MarkerFullDto;
import com.claro.ran360.bff.mapa.dto.MarkerSitesDto;
import com.claro.ran360.bff.mapa.dto.PlotConstruccionDto;
import com.claro.ran360.bff.mapa.entity.Marker5GEntity;
import com.claro.ran360.bff.mapa.entity.MarkerEntity;
import com.claro.ran360.bff.mapa.entity.MarkerFullEntity;
import com.claro.ran360.bff.mapa.entity.MarkerSitesEntity;
import com.claro.ran360.bff.mapa.entity.PlotConstruccionEntity;

/** Field-by-field entity-to-DTO mapping so no JPA entity ever leaves the service layer. */
final class MapaMapper {

    private MapaMapper() {
    }

    static MarkerDto toDto(MarkerEntity entity) {
        return new MarkerDto(
        entity.getId(),
        entity.getName(),
        entity.getSectorName(),
        entity.getSectorAddress(),
        entity.getEnodobName(),
        entity.getEnodobAddress(),
        entity.getEsStarlink(),
        entity.getDescription(),
        entity.getAltura(),
        entity.getTxrx700(),
        entity.getTxrx1900(),
        entity.getTxrx2600(),
        entity.getTxrxb38(),
        entity.getTxrx850(),
        entity.getThUserDl(),
        entity.getPrbDl(),
        entity.getDlSchedulingRate(),
        entity.getPrioridadSector(),
        entity.getHighLoadCellhr(),
        entity.getLowThDlCellhr(),
        entity.getTotalHighLoad(),
        entity.getTotalLowTh(),
        entity.getTotalCellhr(),
        entity.getMacVolumeNumV2(),
        entity.getMetaTraficoV2(),
        entity.getTa0234Mts(),
        entity.getTa234546Mts(),
        entity.getTa5461014Mts(),
        entity.getTa10141950Mts(),
        entity.getTa19503510Mts(),
        entity.getTa35106630Mts(),
        entity.getTa663014430Mts(),
        entity.getTaMayor14430Mts(),
        entity.getDlPrbUtil700(),
        entity.getDlPrbUtil1900(),
        entity.getDlPrbUtil2600(),
        entity.getDlPrbUtil2600B38(),
        entity.getDlPrbUtil850(),
        entity.getThrUserDl700(),
        entity.getThrUserDl1900(),
        entity.getThrUserDl2600(),
        entity.getThrUserDl2600B38(),
        entity.getThrUserDl850(),
        entity.getUsuariosIfis(),
        entity.getUsuariosTdds(),
        entity.getElectricalTilt700(),
        entity.getElectricalTilt1900(),
        entity.getElectricalTilt2600(),
        entity.getElectricaTiltB38(),
        entity.getElectricalTilt850(),
        entity.getMechanicalTilt(),
        entity.getAntena(),
        entity.getTipoAntena(),
        entity.getJefaturaRadio(),
        entity.getRegion(),
        entity.getSubRegion(),
        entity.getDepartamento(),
        entity.getProvincia(),
        entity.getDistrito(),
        entity.getLatitude(),
        entity.getLongitude(),
        entity.getAnio(),
        entity.getSemana(),
        entity.getHorizontalBeam(),
        entity.getRadio(),
        entity.getRegionFilter(),
        entity.getTiene5g(),
        entity.getPrbDl5g(),
        entity.getReq(),
        entity.getProyecto(),
        entity.getSubProyecto(),
        entity.getEstadoReq(),
        entity.getFAprobacionReq(),
        entity.getGerenciaSolicitante(),
        entity.getNombreRequerimiento(),
        entity.getOt(),
        entity.getEstadoOt(),
        entity.getTipoTrabajo(),
        entity.getEstadoReqTrabajo(),
        entity.getEstadoTrabajo(),
        entity.getReqTrabajo(),
        entity.getTipoTrabajoHist(),
        entity.getTipo(),
        entity.getEstadoConstuccionOt(),
        entity.getAltaExiste(),
        entity.getAltaReq(),
        entity.getAltaOt(),
        entity.getAltaEstadoOt(),
        entity.getAltaProyecto(),
        entity.getAltaNombreReq(),
        entity.getAltaFAprobacionReq(),
        entity.getPoblacion(),
        entity.getTraficoTerminales5g(),
        entity.getTipoFo(),
        entity.getReq4g(),
        entity.getRoNat(),
        entity.getReq5g(),
        entity.getPosible5g(),
        entity.getTrafico(),
        entity.getForecast(),
        entity.getRanking(),
        entity.getSiteName(),
        entity.getB2B7(),
        entity.getTraficoSector(),
        entity.getInfraestructura(),
        entity.getConCapex());
    }

    static MarkerSitesDto toDto(MarkerSitesEntity entity) {
        return new MarkerSitesDto(
        entity.getId(),
        entity.getSiteNameAdress(),
        entity.getSiteName(),
        entity.getSiteAddress(),
        entity.getStoredXLocation(),
        entity.getStoredYLocation(),
        entity.getTecnologias(),
        entity.getAlturaMts(),
        entity.getTx(),
        entity.getEquipo(),
        entity.getGsm(),
        entity.getUmts(),
        entity.getLte(),
        entity.getNr(),
        entity.getNombdep(),
        entity.getNombprov(),
        entity.getNombdist(),
        entity.getCodigoDis(),
        entity.getSubRegion(),
        entity.getJefe());
    }

    static Marker5GDto toDto(Marker5GEntity entity) {
        return new Marker5GDto(
        entity.getId(),
        entity.getSectorName(),
        entity.getDescription(),
        entity.getLatitude(),
        entity.getLongitude(),
        entity.getHorizontalBeam(),
        entity.getRadio(),
        entity.getAccRealPct(),
        entity.getPrbDlPct(),
        entity.getPrbUlPct(),
        entity.getAvgCqi(),
        entity.getUplinkInterference(),
        entity.getUserRrcAvg(),
        entity.getReteRealPct(),
        entity.getThUserDlMbps(),
        entity.getThUserUlMbps(),
        entity.getAnchoBanda(),
        entity.getTraficoDlGb(),
        entity.getTraficoUlGb(),
        entity.getPrbDlN78Pct(),
        entity.getPrbDlN7Pct());
    }

    static MarkerFullDto toDto(MarkerFullEntity entity) {
        return new MarkerFullDto(
        entity.getId(),
        entity.getNodo(),
        entity.getSiteNameAddress(),
        entity.getLatitudSitio(),
        entity.getLongitudSitio(),
        entity.getTecnologias(),
        entity.getSectorName(),
        entity.getSectorAddress(),
        entity.getEnodobName(),
        entity.getEnodobAddress(),
        entity.getDescription(),
        entity.getAltura(),
        entity.getLatitudSector(),
        entity.getLongitudSector());
    }

    static PlotConstruccionDto toDto(PlotConstruccionEntity entity) {
        return new PlotConstruccionDto(
        entity.getId(),
        entity.getTipoSeguimiento(),
        entity.getOt(),
        entity.getCodigosite(),
        entity.getNombresite(),
        entity.getEstadoSitio(),
        entity.getTipoEstacion(),
        entity.getStatusOt(),
        entity.getLatitud(),
        entity.getLongitud());
    }
}
