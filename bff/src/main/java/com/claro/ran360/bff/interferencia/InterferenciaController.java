package com.claro.ran360.bff.interferencia;

import com.claro.ran360.bff.interferencia.dto.InterferenciaDto;
import com.claro.ran360.bff.interferencia.dto.InterferenciaLegalDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * REST equivalent of the legacy {@code interferencia.controller.InterferenciaController}.
 * Only the read endpoints backing the migrated views are exposed; the legacy
 * add/update/delete form flows are out of scope for this module job.
 */
@RestController
@RequestMapping("/api/interferencia")
@Tag(name = "Interferencia", description = "RF interference case tracking")
public class InterferenciaController {

    private final InterferenciaService service;

    public InterferenciaController(InterferenciaService service) {
        this.service = service;
    }

    @GetMapping("/list")
    @Operation(summary = "List all current interference cases")
    public List<InterferenciaDto> list() {
        return service.getAll();
    }

    @GetMapping("/list/hist")
    @Operation(summary = "List every historical interference record")
    public List<InterferenciaDto> listHistorico() {
        return service.getAllHistorico();
    }

    @GetMapping("/hist/{id}")
    @Operation(summary = "List the historical record trail for one interference case")
    public List<InterferenciaDto> historicoByInterId(@PathVariable int id) {
        return service.getHistoricoByInterId(id);
    }

    @GetMapping("/hist/id/{id}")
    @Operation(summary = "Get a single historical interference record by its history id")
    public InterferenciaDto detailByHistId(@PathVariable int id) {
        return service.getByInterIdHist(id);
    }

    @GetMapping("/legal")
    @Operation(summary = "List interference cases with the legal/regulatory column set")
    public List<InterferenciaLegalDto> legal() {
        return service.getAllLegal();
    }
}
