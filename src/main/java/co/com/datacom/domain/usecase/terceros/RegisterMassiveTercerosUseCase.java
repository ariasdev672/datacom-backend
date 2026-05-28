package co.com.datacom.domain.usecase.terceros;

import co.com.datacom.domain.models.terceros.TerceroDomain;
import co.com.datacom.domain.models.terceros.gateway.TerceroDomainGateway;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
public class RegisterMassiveTercerosUseCase {
    private final TerceroDomainGateway gateway;

    public List<TerceroDomain> execute(List<TerceroDomain> domainList) {
        for (TerceroDomain domain : domainList) {
            // Validación de existencia por identificación para cada registro
            TerceroDomain existing = gateway.findByIdentificacion(domain.getIdentificacion());
            if (existing != null && (domain.getId() == null || !existing.getId().equals(domain.getId()))) {
                throw new RuntimeException("Ya existe un tercero con identificación: " + domain.getIdentificacion());
            }
            
            if (domain.getId() == null) {
                domain = domain.toBuilder()
                    .id(UUID.randomUUID().toString())
                    .build();
            }
        }
        
        return gateway.saveAll(domainList);
    }
}
