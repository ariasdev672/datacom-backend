package co.com.datacom.domain.usecase.terceros;

import co.com.datacom.domain.models.terceros.TerceroDomain;
import co.com.datacom.domain.models.terceros.gateway.TerceroDomainGateway;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class RegisterTerceroUseCase {
    private final TerceroDomainGateway gateway;

    public TerceroDomain execute(TerceroDomain domain) {
        // Validación de existencia por identificación
        TerceroDomain existing = gateway.findByIdentificacion(domain.getIdentificacion());
        if (existing != null && (domain.getId() == null || !existing.getId().equals(domain.getId()))) {
            throw new RuntimeException("Ya existe un tercero con esta identificación: " + domain.getIdentificacion());
        }

        // El ID se genera en el adaptador si es nulo (UUID)
        return gateway.save(domain);
    }
}
