package co.com.datacom.domain.usecase.talentohumano;

import co.com.datacom.domain.models.talentohumano.gateway.ColaboradorRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RequiredArgsConstructor
public class DeleteColaboradorUseCase {
    private static final Logger log = LoggerFactory.getLogger(DeleteColaboradorUseCase.class);
    private final ColaboradorRepository repository;

    public boolean execute(String id) {
        if (id == null || id.trim().isEmpty()) {
            return false;
        }
        boolean exists = repository.existsById(id);
        if (!exists) {
            return false;
        }
        log.info("Eliminando colaborador con id={}", id);
        repository.deleteById(id);
        return true;
    }
}
