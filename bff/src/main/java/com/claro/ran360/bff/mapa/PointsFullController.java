package com.claro.ran360.bff.mapa;

import com.claro.ran360.bff.mapa.dto.MarkerFullDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * REST equivalent of the legacy {@code com.tracker.web.mapa.controller.DataController}'s
 * {@code GET /api/pointsFull} endpoint (entity {@code MarkerFull}, view
 * {@code VW_PLAN_MAP_SITES_MAS_SECTORES}). Kept at its legacy path — unlike
 * {@code /api/points} and {@code /api/pointsCapas}, which are already
 * covered by {@link MapaController}'s {@code /api/mapa/markers} and
 * {@code /api/mapa/sites} — {@code pointsFull} had no migrated equivalent
 * until now.
 */
@RestController
@RequestMapping("/api")
@Tag(name = "Mapa", description = "4G/5G sector markers, site markers and construction plot points")
public class PointsFullController {

    private final MapaService service;

    public PointsFullController(MapaService service) {
        this.service = service;
    }

    @GetMapping("/pointsFull")
    @Operation(summary = "List full site+sector markers (VW_PLAN_MAP_SITES_MAS_SECTORES)")
    public List<MarkerFullDto> pointsFull() {
        return service.getPointsFull();
    }
}
