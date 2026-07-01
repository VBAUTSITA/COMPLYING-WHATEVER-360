package com.claro.ran360.bff.interferencia;

import com.claro.ran360.bff.common.error.NotFoundException;
import com.claro.ran360.bff.interferencia.dto.InterferenciaDto;
import com.claro.ran360.bff.interferencia.dto.InterferenciaLegalDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InterferenciaService {

    private final InterferenciaRepository repository;

    public InterferenciaService(InterferenciaRepository repository) {
        this.repository = repository;
    }

    public List<InterferenciaDto> getAll() {
        return repository.findAll();
    }

    public List<InterferenciaDto> getAllHistorico() {
        return repository.findAllHistorico();
    }

    public List<InterferenciaDto> getHistoricoByInterId(int interId) {
        return repository.findHistoricoByInterId(interId);
    }

    public InterferenciaDto getByInterIdHist(int interIdHist) {
        return repository.findByInterIdHist(interIdHist)
                .orElseThrow(() -> new NotFoundException(
                        "Interferencia histórico with id " + interIdHist + " not found"));
    }

    public List<InterferenciaLegalDto> getAllLegal() {
        // Mirrors the legacy service, which (legal-view bug/feature aside)
        // queries the same OPTI_INTERFREQ_SAVED set as getAll() and the view
        // simply renders a narrower column set.
        return repository.findAll().stream()
                .map(InterferenciaLegalDto::from)
                .toList();
    }
}
