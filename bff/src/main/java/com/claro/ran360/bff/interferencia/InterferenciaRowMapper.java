package com.claro.ran360.bff.interferencia;

import com.claro.ran360.bff.interferencia.dto.InterferenciaDto;
import org.springframework.jdbc.core.RowMapper;

import java.sql.Date;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.time.LocalDate;

/**
 * Maps OPTI_INTERFREQ_SAVED(_HIST) rows to {@link InterferenciaDto}, mirroring
 * the legacy {@code InterferenciaRowMapper}. Some queries (e.g. the single
 * historical record lookup) omit the computed {@code fecha_registro_site_date}
 * / {@code fecha_interferencia} columns, so those are read defensively.
 */
class InterferenciaRowMapper implements RowMapper<InterferenciaDto> {

    @Override
    public InterferenciaDto mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new InterferenciaDto(
                getInteger(rs, "inter_id"),
                getInteger(rs, "inter_id_hist"),
                rs.getString("nro_caso"),
                rs.getString("site_code"),
                rs.getString("name_site"),
                rs.getString("banda_afectada"),
                rs.getString("ruta_archivo"),
                rs.getString("sub_region"),
                rs.getString("departamento"),
                rs.getString("cluster_name"),
                rs.getString("distrito"),
                rs.getString("celdas_afectadas"),
                rs.getString("responsable_caza"),
                rs.getString("crq_number"),
                toLocalDate(rs.getDate("date_crq_envio")),
                rs.getString("week_crq_envio"),
                rs.getString("priorid_celdas"),
                rs.getString("priorid_nivel_interfer"),
                toLocalDate(rs.getDate("fecha_recepcion_report_oym")),
                rs.getString("week_recepcion_report_oym"),
                rs.getString("tipo_fuente"),
                rs.getString("area_notificacion"),
                rs.getString("date_notification"),
                rs.getString("visit_oym"),
                rs.getString("estatus_area"),
                rs.getString("subestatus"),
                rs.getString("responsable_area"),
                rs.getString("carta_denuncia"),
                rs.getString("cargo_mtc"),
                rs.getString("fecha_solucion_mtc"),
                rs.getString("fecha_de_cese"),
                rs.getString("detalles_interferencia"),
                toLocalDate(rs.getDate("fecha_historial")),
                rs.getString("usuario_interferencia"),
                getOptionalString(rs, "fecha_interferencia"),
                rs.getString("fecha_correctivo_hfc"),
                rs.getString("fecha_rpta_mtc"),
                toLocalDate(rs.getDate("fecha_registro_site")),
                rs.getString("direccion_interferencia"),
                rs.getString("nivel_interferencia"),
                rs.getString("coordenadas_interferencia"),
                getOptionalString(rs, "fecha_registro_site_date"));
    }

    private static LocalDate toLocalDate(Date date) {
        return date == null ? null : date.toLocalDate();
    }

    private static Integer getInteger(ResultSet rs, String column) throws SQLException {
        int value = rs.getInt(column);
        return rs.wasNull() ? null : value;
    }

    private static String getOptionalString(ResultSet rs, String column) throws SQLException {
        return hasColumn(rs, column) ? rs.getString(column) : null;
    }

    private static boolean hasColumn(ResultSet rs, String column) throws SQLException {
        ResultSetMetaData metaData = rs.getMetaData();
        for (int i = 1; i <= metaData.getColumnCount(); i++) {
            if (metaData.getColumnLabel(i).equalsIgnoreCase(column)) {
                return true;
            }
        }
        return false;
    }
}
