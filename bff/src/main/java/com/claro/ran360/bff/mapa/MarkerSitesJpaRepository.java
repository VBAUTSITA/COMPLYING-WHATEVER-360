package com.claro.ran360.bff.mapa;

import com.claro.ran360.bff.mapa.entity.MarkerSitesEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MarkerSitesJpaRepository extends JpaRepository<MarkerSitesEntity, Long> {
}
