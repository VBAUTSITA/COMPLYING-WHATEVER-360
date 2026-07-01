package com.claro.ran360.bff.mapa;

import com.claro.ran360.bff.mapa.dto.Marker5GDto;
import com.claro.ran360.bff.mapa.dto.MarkerDto;
import com.claro.ran360.bff.mapa.dto.MarkerSitesDto;
import com.claro.ran360.bff.mapa.dto.PlotConstruccionDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * REST equivalent of the legacy {@code com.tracker.web.mapa.controller.MapController}
 * ({@code GET /mapa/sectores}), which rendered {@code coordenadas/mapa_coordenadas.html}
 * with four JSON blobs pre-serialized into the model. Each blob is now its
 * own typed REST endpoint; the map component fetches them independently.
 */
@RestController
@RequestMapping("/api/mapa")
@Tag(name = "Mapa", description = "4G/5G sector markers, site markers and construction plot points")
public class MapaController {

    private final MapaService service;

    public MapaController(MapaService service) {
        this.service = service;
    }

    @GetMapping("/markers")
    @Operation(summary = "List 4G sector markers (PLAN_MAP_SECT_CRIT_4GWEEK)")
    public List<MarkerDto> markers() {
        return service.getMarkers();
    }

    @GetMapping("/sites")
    @Operation(summary = "List site markers (PLAN_MAP_CAPA_SITES_WEEK)")
    public List<MarkerSitesDto> sites() {
        return service.getSites();
    }

    @GetMapping("/markers-5g")
    @Operation(summary = "List 5G sector markers (PLAN_5GWEEK)")
    public List<Marker5GDto> markers5G() {
        return service.getMarkers5G();
    }

    @GetMapping("/plot-construccion")
    @Operation(summary = "List construction tracking plot points (PLANI_PLOT_CONSTRUCCION)")
    public List<PlotConstruccionDto> plotConstruccion() {
        return service.getPlotConstruccion();
    }
}
