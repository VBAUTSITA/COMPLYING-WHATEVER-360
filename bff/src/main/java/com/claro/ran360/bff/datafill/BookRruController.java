package com.claro.ran360.bff.datafill;

import com.claro.ran360.bff.datafill.dto.BookTarjetaDto;
import com.claro.ran360.bff.datafill.dto.SyncResultDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * REST equivalent of the legacy datafillbook.SyncController /
 * BookRruController pair. Reference implementation of the DTO +
 * SimpleJdbcCall pattern — see ARCHITECTURE.md.
 */
@RestController
@RequestMapping("/api/datafill")
@Tag(name = "Datafill", description = "Book RRU / datafill operations")
public class BookRruController {

    private final BookRruService service;

    public BookRruController(BookRruService service) {
        this.service = service;
    }

    @PostMapping("/{idDataField}/sync")
    @Operation(summary = "Run the SYNC_DATAFILL_4G stored procedure for a data field")
    public SyncResultDto sync(@PathVariable Long idDataField) {
        return service.sync(idDataField);
    }

    @GetMapping("/book-general/{idBookGeneral}/tarjetas")
    @Operation(summary = "List the baseband cards configured for a Book General")
    public List<BookTarjetaDto> listTarjetas(@PathVariable Long idBookGeneral) {
        return service.listTarjetas(idBookGeneral);
    }
}
