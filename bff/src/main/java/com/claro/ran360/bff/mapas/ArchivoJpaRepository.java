package com.claro.ran360.bff.mapas;

import com.claro.ran360.bff.mapas.entity.ArchivoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ArchivoJpaRepository extends JpaRepository<ArchivoEntity, Long> {
}
