package com.claro.ran360.bff.mapas;

import com.claro.ran360.bff.mapas.dto.ArchivoDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * REST equivalent of the legacy {@code com.tracker.web.mapas.controller.MapasController}'s
 * listing views ({@code /mapas/listar}, {@code /mapas/listar-admin}) and its
 * {@code POST /mapas/subir} upload flow. Download/delete are out of scope
 * for this REST migration — only listing and upload were requested.
 */
@RestController
@RequestMapping("/api/mapas")
@Tag(name = "Mapas", description = "Uploaded map layer files (capas)")
public class MapasController {

    private final MapasService service;

    public MapasController(MapasService service) {
        this.service = service;
    }

    @GetMapping("/archivos")
    @Operation(summary = "List every uploaded map layer file")
    public List<ArchivoDto> listArchivos() {
        return service.listArchivos();
    }

    @PostMapping(value = "/archivos", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @Operation(
            summary = "Upload a new map layer file",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    content = @Content(mediaType = MediaType.MULTIPART_FORM_DATA_VALUE)))
    public ResponseEntity<ArchivoDto> upload(
            @Parameter(description = "Layer file, max 50MB") @RequestParam("archivo") MultipartFile archivo,
            @Parameter(schema = @Schema(type = "string")) @RequestParam("descripcionCapa") String descripcionCapa,
            @Parameter(schema = @Schema(type = "string")) @RequestParam("usuarioArchivo") String usuarioArchivo) {
        ArchivoDto saved = service.upload(archivo, descripcionCapa, usuarioArchivo);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
}
