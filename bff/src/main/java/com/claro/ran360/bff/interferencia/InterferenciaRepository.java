package com.claro.ran360.bff.interferencia;

import com.claro.ran360.bff.interferencia.dto.InterferenciaDto;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Data access for the Interferencia module. The legacy DAO
 * ({@code InterferenciaDaoImpl}) queries OPTI_INTERFREQ_SAVED(_HIST) with
 * plain SQL rather than stored procedures, so this repository keeps the same
 * {@link JdbcTemplate} + hand-written SQL approach instead of introducing
 * {@code SimpleJdbcCall} (see ARCHITECTURE.md: SimpleJdbcCall is for
 * stored-procedure calls, not a mandate for every module).
 */
@Repository
public class InterferenciaRepository {

    private static final String SELECT_SAVED = """
            SELECT * FROM (
                SELECT to_char(a.fecha_registro_site, 'YYYY/MM/DD HH24:MI:SS') fecha_registro_site_date,
                       to_char(a.fecha_historial, 'YYYY/MM/DD HH24:MI:SS') fecha_interferencia,
                       a.*
                FROM opti_interfreq_saved a
                ORDER BY a.fecha_historial DESC
            )""";

    private static final String SELECT_SAVED_HIST = """
            SELECT * FROM (
                SELECT to_char(a.fecha_registro_site, 'YYYY/MM/DD HH24:MI:SS') fecha_registro_site_date,
                       to_char(a.fecha_historial, 'YYYY/MM/DD HH24:MI:SS') fecha_interferencia,
                       a.*
                FROM opti_interfreq_saved_hist a
                ORDER BY a.fecha_historial DESC
            )""";

    private static final String SELECT_SAVED_HIST_BY_INTER_ID = """
            SELECT * FROM (
                SELECT to_char(a.fecha_registro_site, 'YYYY/MM/DD HH24:MI:SS') fecha_registro_site_date,
                       to_char(a.fecha_historial, 'YYYY/MM/DD HH24:MI:SS') fecha_interferencia,
                       a.*
                FROM opti_interfreq_saved_hist a
                WHERE a.inter_id = ?
                ORDER BY a.fecha_historial DESC
            )""";

    private static final String SELECT_SAVED_HIST_BY_INTER_ID_HIST = """
            SELECT * FROM (
                SELECT * FROM opti_interfreq_saved_hist
                WHERE inter_id_hist = ?
                ORDER BY fecha_historial DESC
            )""";

    private final JdbcTemplate jdbcTemplate;
    private final RowMapper<InterferenciaDto> rowMapper = new InterferenciaRowMapper();

    public InterferenciaRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<InterferenciaDto> findAll() {
        return jdbcTemplate.query(SELECT_SAVED, rowMapper);
    }

    public List<InterferenciaDto> findAllHistorico() {
        return jdbcTemplate.query(SELECT_SAVED_HIST, rowMapper);
    }

    public List<InterferenciaDto> findHistoricoByInterId(int interId) {
        return jdbcTemplate.query(SELECT_SAVED_HIST_BY_INTER_ID, rowMapper, interId);
    }

    public Optional<InterferenciaDto> findByInterIdHist(int interIdHist) {
        return jdbcTemplate.query(SELECT_SAVED_HIST_BY_INTER_ID_HIST, rowMapper, interIdHist)
                .stream()
                .findFirst();
    }
}
