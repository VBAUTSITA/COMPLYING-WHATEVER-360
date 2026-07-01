package com.claro.ran360.bff.baseline;

import com.claro.ran360.bff.baseline.dto.BaselineGraph01Dto;
import com.claro.ran360.bff.baseline.dto.BaselineGraph02Dto;
import com.claro.ran360.bff.baseline.dto.BaselineGraph03Dto;
import com.claro.ran360.bff.baseline.dto.BaselineGraph04Dto;
import com.claro.ran360.bff.baseline.dto.BaselineGraph05Dto;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Data access for the Baseline dashboard. The legacy module reads these
 * five datasets with plain {@code JpaRepository.findAll()} calls over
 * read-only views (no stored procedures involved), so here we mirror that
 * with a straight {@link JdbcTemplate} select per view rather than forcing
 * the SimpleJdbcCall pattern — see ARCHITECTURE.md.
 */
@Repository
public class BaselineRepository {

    private final JdbcTemplate jdbcTemplate;

    public BaselineRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<BaselineGraph01Dto> findGraph01() {
        return jdbcTemplate.query(
                "SELECT clase, estado, cantidad FROM vw_plani_baseline_dash01",
                (rs, rowNum) -> new BaselineGraph01Dto(
                        rs.getString("clase"), rs.getString("estado"), rs.getInt("cantidad")));
    }

    public List<BaselineGraph02Dto> findGraph02() {
        return jdbcTemplate.query(
                "SELECT parametro, estado, cantidad FROM vw_plani_baseline_dash02",
                (rs, rowNum) -> new BaselineGraph02Dto(
                        rs.getString("parametro"), rs.getString("estado"), rs.getInt("cantidad")));
    }

    public List<BaselineGraph03Dto> findGraph03() {
        return jdbcTemplate.query(
                "SELECT estado, cantidad FROM vw_plani_baseline_dash03",
                (rs, rowNum) -> new BaselineGraph03Dto(rs.getString("estado"), rs.getInt("cantidad")));
    }

    public List<BaselineGraph04Dto> findGraph04() {
        return jdbcTemplate.query(
                "SELECT cantidad_mbts, cantidad_parametros FROM vw_plani_baseline_dash04",
                (rs, rowNum) -> new BaselineGraph04Dto(
                        rs.getInt("cantidad_mbts"), rs.getInt("cantidad_parametros")));
    }

    public List<BaselineGraph05Dto> findGraph05() {
        return jdbcTemplate.query(
                "SELECT region, clase, estado, cantidad FROM vw_plani_baseline_dash05",
                (rs, rowNum) -> new BaselineGraph05Dto(
                        rs.getString("region"), rs.getString("clase"),
                        rs.getString("estado"), rs.getInt("cantidad")));
    }
}
