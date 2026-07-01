package com.claro.ran360.bff.datafill.dto;

/** One baseband card (BBU slot) row from DF4G_BOOK_TARJETA. */
public record BookTarjetaDto(Long idBookTarjeta, Long idBookGeneral, Integer slot, String bbws) {
}
