package com.claro.ran360.bff.datafill;

import com.claro.ran360.bff.datafill.dto.BookTarjetaDto;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

class BookTarjetaRowMapper implements RowMapper<BookTarjetaDto> {

    @Override
    public BookTarjetaDto mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new BookTarjetaDto(
                rs.getLong("ID_BOOK_TARJETA"),
                rs.getLong("ID_BOOK_GENERAL"),
                rs.getInt("SLOT"),
                rs.getString("BBWS"));
    }
}
