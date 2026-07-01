package com.claro.ran360.bff.datafill;

import com.claro.ran360.bff.datafill.dto.BookTarjetaDto;
import com.claro.ran360.bff.datafill.dto.SyncResultDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookRruService {

    private final BookRruRepository repository;

    public BookRruService(BookRruRepository repository) {
        this.repository = repository;
    }

    public SyncResultDto sync(Long idDataField) {
        return repository.syncDatafill4g(idDataField);
    }

    public List<BookTarjetaDto> listTarjetas(Long idBookGeneral) {
        return repository.findTarjetas(idBookGeneral);
    }
}
