package co.com.datacom.infrastructure.entryPoint.web.purchaser.mapper;

import co.com.datacom.domain.models.purchaser.Purchaser;
import co.com.datacom.infrastructure.entryPoint.web.purchaser.dto.PurchaserRequest;
import co.com.datacom.infrastructure.entryPoint.web.purchaser.dto.PurchaserResponse;

public class PurchaserDTOMapper {

    public static Purchaser toDomain(PurchaserRequest request) {
        if (request == null) return null;
        return Purchaser.builder()
                .id(request.getId())
                .comprador(request.getComprador())
                .nit(request.getNit())
                .ciudad(request.getCiudad())
                .despacho(request.getDespacho())
                .direccion(request.getDireccion())
                .build();
    }

    public static PurchaserResponse toResponse(Purchaser purchaser) {
        if (purchaser == null) return null;
        return PurchaserResponse.builder()
                .id(purchaser.getId())
                .comprador(purchaser.getComprador())
                .nit(purchaser.getNit())
                .ciudad(purchaser.getCiudad())
                .despacho(purchaser.getDespacho())
                .direccion(purchaser.getDireccion())
                .build();
    }
}
