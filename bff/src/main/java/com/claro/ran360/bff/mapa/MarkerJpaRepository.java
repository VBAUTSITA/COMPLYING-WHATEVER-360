package com.claro.ran360.bff.mapa;

import com.claro.ran360.bff.mapa.entity.MarkerEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MarkerJpaRepository extends JpaRepository<MarkerEntity, Long> {
}
