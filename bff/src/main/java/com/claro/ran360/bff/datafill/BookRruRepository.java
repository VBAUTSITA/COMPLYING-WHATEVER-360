package com.claro.ran360.bff.datafill;

import com.claro.ran360.bff.datafill.dto.BookTarjetaDto;
import com.claro.ran360.bff.datafill.dto.SyncResultDto;
import org.springframework.jdbc.core.SqlOutParameter;
import org.springframework.jdbc.core.SqlParameter;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.Types;
import java.util.List;
import java.util.Map;

/**
 * Data access for the Datafill / Book RRU module. Mirrors the legacy
 * datafillbook.SyncController pattern: a plain {@link SimpleJdbcCall} per
 * stored procedure, no ORM. See ARCHITECTURE.md for the convention every
 * module should follow.
 */
@Repository
public class BookRruRepository {

    private final SimpleJdbcCall syncDatafill4gCall;
    private final SimpleJdbcCall listTarjetasCall;

    public BookRruRepository(DataSource dataSource) {
        this.syncDatafill4gCall = new SimpleJdbcCall(dataSource)
                .withProcedureName("SYNC_DATAFILL_4G")
                .declareParameters(
                        new SqlParameter("P_ID_DATA_FIELD", Types.NUMERIC),
                        new SqlOutParameter("P_RESULTADO", Types.VARCHAR));

        // Illustrative: adapt the procedure name / cursor shape to whatever
        // the real Book RRU listing procedure exposes.
        this.listTarjetasCall = new SimpleJdbcCall(dataSource)
                .withProcedureName("LIST_BOOK_TARJETAS")
                .declareParameters(
                        new SqlParameter("P_ID_BOOK_GENERAL", Types.NUMERIC),
                        new SqlOutParameter("P_TARJETAS", Types.REF_CURSOR, new BookTarjetaRowMapper()));
    }

    public SyncResultDto syncDatafill4g(Long idDataField) {
        Map<String, Object> result = syncDatafill4gCall.execute(
                Map.of("P_ID_DATA_FIELD", idDataField));
        return new SyncResultDto((String) result.get("P_RESULTADO"));
    }

    @SuppressWarnings("unchecked")
    public List<BookTarjetaDto> findTarjetas(Long idBookGeneral) {
        Map<String, Object> result = listTarjetasCall.execute(
                Map.of("P_ID_BOOK_GENERAL", idBookGeneral));
        return (List<BookTarjetaDto>) result.get("P_TARJETAS");
    }
}
