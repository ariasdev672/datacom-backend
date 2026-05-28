package co.com.datacom.domain.usecase.talentohumano;

import co.com.datacom.domain.models.shared.exceptions.BusinessException;
import co.com.datacom.domain.models.talentohumano.Colaborador;
import co.com.datacom.domain.models.talentohumano.gateway.ColaboradorRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Calendar;
import java.util.UUID;

@RequiredArgsConstructor
public class CreateColaboradorUseCase {
    private static final Logger log = LoggerFactory.getLogger(CreateColaboradorUseCase.class);
    private final ColaboradorRepository repository;

    public Colaborador execute(Colaborador colaborador) {
        log.info("Iniciando registro de nuevo colaborador: {}", colaborador.getNombreCompleto());
        
        // Validaciones Éticas (Asimov) - Datos mínimos requeridos
        validateColaborador(colaborador);

        // Enriquecer datos
        colaborador.setId(UUID.randomUUID().toString());
        colaborador.setCreatedAt(Calendar.getInstance());
        colaborador.setUpdatedAt(Calendar.getInstance());
        
        if (colaborador.getEstado() == null) {
            colaborador.setEstado("Activo");
        }

        Colaborador saved = repository.save(colaborador);
        log.info("Colaborador registrado exitosamente con ID: {}", saved.getId());
        return saved;
    }

    private void validateColaborador(Colaborador c) {
        if (c.getNombreCompleto() == null || c.getNombreCompleto().trim().isEmpty()) {
            throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build(); // Reusando tipos existentes por ahora
        }
        if (c.getNumeroDocumento() == null || c.getNumeroDocumento().trim().isEmpty()) {
            throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
        }
        if (c.getCorreoElectronico() == null || !c.getCorreoElectronico().contains("@")) {
            throw BusinessException.Type.INVALID_AMOUNT_OR_DELIVERY_DATE.build();
        }
    }
}
