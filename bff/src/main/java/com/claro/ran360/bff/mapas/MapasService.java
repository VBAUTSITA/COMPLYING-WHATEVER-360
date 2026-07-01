package com.claro.ran360.bff.mapas;

import com.claro.ran360.bff.mapas.dto.ArchivoDto;
import com.claro.ran360.bff.mapas.entity.ArchivoEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;

/**
 * Data + storage logic for the Mapas ("capas") module. Mirrors the legacy
 * {@code com.tracker.web.mapas.controller.MapasController#subirArchivo}: a
 * random 8-char UUID prefix is still prepended to the original filename to
 * avoid collisions, and the upload still lands under a {@code mapas_cargas}
 * subdirectory — only the base directory changed, from the legacy WAR's
 * {@code ServletContext#getRealPath} (meaningless for a BFF running from a
 * jar) to a configurable {@code RAN360_MAPAS_UPLOAD_DIR}.
 */
@Service
public class MapasService {

    private static final Logger log = LoggerFactory.getLogger(MapasService.class);
    private static final DateTimeFormatter FECHA_CARGA_FORMAT =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
    private static final String SUBDIR = "mapas_cargas";

    private final ArchivoJpaRepository archivoRepository;
    private final Path uploadDir;

    public MapasService(
            ArchivoJpaRepository archivoRepository,
            @Value("${ran360.mapas.upload-dir}") String uploadDir) {
        this.archivoRepository = archivoRepository;
        this.uploadDir = Path.of(uploadDir, SUBDIR);
    }

    public List<ArchivoDto> listArchivos() {
        return archivoRepository.findAll().stream().map(MapasService::toDto).toList();
    }

    public ArchivoDto upload(MultipartFile archivo, String descripcionCapa, String usuarioArchivo) {
        String originalFilename = StringUtils.cleanPath(
                java.util.Objects.requireNonNullElse(archivo.getOriginalFilename(), "archivo"));
        String uniqueFilename = UUID.randomUUID().toString().substring(0, 8) + "_" + originalFilename;

        try {
            Files.createDirectories(uploadDir);
            Path destination = uploadDir.resolve(uniqueFilename);
            Files.copy(archivo.getInputStream(), destination, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new UncheckedIOException("Failed to store uploaded layer file " + uniqueFilename, e);
        }

        String rutaRelativa = "/uploads/" + SUBDIR + "/" + uniqueFilename;
        ArchivoEntity entity = new ArchivoEntity(
                originalFilename,
                rutaRelativa,
                descripcionCapa,
                usuarioArchivo,
                LocalDateTime.now().format(FECHA_CARGA_FORMAT));

        ArchivoEntity saved = archivoRepository.save(entity);
        log.info("Stored uploaded layer file {} at {}", originalFilename, uploadDir.resolve(uniqueFilename));
        return toDto(saved);
    }

    private static ArchivoDto toDto(ArchivoEntity entity) {
        return new ArchivoDto(
                entity.getId(),
                entity.getNombreArchivoCapa(),
                entity.getArchivoCapa(),
                entity.getDescripcionCapa(),
                entity.getUsuarioArchivo(),
                entity.getFechaCarga());
    }
}
