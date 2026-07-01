package com.claro.ran360.bff.mapas.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Mirrors the legacy {@code com.tracker.web.mapas.controller.Archivo} JPA
 * entity 1:1 (same table {@code opti_mapascapas_saved}) — kept as JPA per
 * ARCHITECTURE.md's exception for modules that already use JPA. Internal
 * only; mapped to {@link com.claro.ran360.bff.mapas.dto.ArchivoDto} before
 * leaving the service layer.
 */
@Entity
@Table(name = "opti_mapascapas_saved")
public class ArchivoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombreArchivoCapa;
    private String archivoCapa;
    private String descripcionCapa;
    private String usuarioArchivo;
    private String fechaCarga;

    public ArchivoEntity() {
    }

    public ArchivoEntity(String nombreArchivoCapa, String archivoCapa, String descripcionCapa,
            String usuarioArchivo, String fechaCarga) {
        this.nombreArchivoCapa = nombreArchivoCapa;
        this.archivoCapa = archivoCapa;
        this.descripcionCapa = descripcionCapa;
        this.usuarioArchivo = usuarioArchivo;
        this.fechaCarga = fechaCarga;
    }

    public Long getId() {
        return id;
    }

    public String getNombreArchivoCapa() {
        return nombreArchivoCapa;
    }

    public String getArchivoCapa() {
        return archivoCapa;
    }

    public String getDescripcionCapa() {
        return descripcionCapa;
    }

    public String getUsuarioArchivo() {
        return usuarioArchivo;
    }

    public String getFechaCarga() {
        return fechaCarga;
    }
}
