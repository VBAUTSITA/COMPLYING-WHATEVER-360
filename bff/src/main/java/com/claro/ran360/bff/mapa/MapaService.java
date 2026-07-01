package com.claro.ran360.bff.mapa;

import com.claro.ran360.bff.mapa.dto.Marker5GDto;
import com.claro.ran360.bff.mapa.dto.MarkerDto;
import com.claro.ran360.bff.mapa.dto.MarkerSitesDto;
import com.claro.ran360.bff.mapa.dto.PlotConstruccionDto;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Thin orchestration over the four Spring Data JPA repositories that back
 * the legacy {@code com.tracker.web.mapa.controller.MapController}. The
 * legacy controller pushed all four lists into the view model as raw JSON
 * strings (via {@code ObjectMapper}) for the Thymeleaf template to inline;
 * here they are returned directly as typed DTO lists over REST.
 */
@Service
public class MapaService {

    private final MarkerJpaRepository markerRepository;
    private final MarkerSitesJpaRepository markerSitesRepository;
    private final Marker5GJpaRepository marker5GRepository;
    private final PlotConstruccionJpaRepository plotConstruccionRepository;

    public MapaService(
            MarkerJpaRepository markerRepository,
            MarkerSitesJpaRepository markerSitesRepository,
            Marker5GJpaRepository marker5GRepository,
            PlotConstruccionJpaRepository plotConstruccionRepository) {
        this.markerRepository = markerRepository;
        this.markerSitesRepository = markerSitesRepository;
        this.marker5GRepository = marker5GRepository;
        this.plotConstruccionRepository = plotConstruccionRepository;
    }

    public List<MarkerDto> getMarkers() {
        return markerRepository.findAll().stream().map(MapaMapper::toDto).toList();
    }

    public List<MarkerSitesDto> getSites() {
        return markerSitesRepository.findAll().stream().map(MapaMapper::toDto).toList();
    }

    public List<Marker5GDto> getMarkers5G() {
        return marker5GRepository.findAll().stream().map(MapaMapper::toDto).toList();
    }

    public List<PlotConstruccionDto> getPlotConstruccion() {
        return plotConstruccionRepository.findAll().stream().map(MapaMapper::toDto).toList();
    }
}
