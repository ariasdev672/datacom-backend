package co.com.datacom.domain.usecase.terceros;

import co.com.datacom.domain.models.terceros.TerceroDomain;
import co.com.datacom.domain.models.terceros.gateway.TerceroDomainGateway;

public class GetTerceroByIdUseCase {
    private final TerceroDomainGateway gateway;

    public GetTerceroByIdUseCase(TerceroDomainGateway gateway) {
        this.gateway = gateway;
    }

    public TerceroDomain execute(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("El ID del tercero es requerido");
        }
        TerceroDomain tercero = gateway.findById(id);
        if (tercero == null) {
            throw new IllegalArgumentException("Tercero no encontrado con ID: " + id);
        }
        return tercero;
    }
}
