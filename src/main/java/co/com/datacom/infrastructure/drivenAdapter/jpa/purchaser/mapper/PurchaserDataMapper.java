package co.com.datacom.infrastructure.drivenAdapter.jpa.purchaser.mapper;

import co.com.datacom.domain.models.purchaser.Purchaser;
import co.com.datacom.infrastructure.drivenAdapter.jpa.purchaser.data.PurchaseData;

public class PurchaserDataMapper {

    public static PurchaseData toData(Purchaser purchaser) {
        if (purchaser == null) return null;
        return PurchaseData.builder()
                .id(purchaser.getId())
                .comprador(purchaser.getComprador())
                .nit(purchaser.getNit())
                .ciudad(purchaser.getCiudad())
                .despacho(purchaser.getDespacho())
                .direccion(purchaser.getDireccion())
                .build();
    }

    public static Purchaser toDomain(PurchaseData data) {
        if (data == null) return null;
        return Purchaser.builder()
                .id(data.getId())
                .comprador(data.getComprador())
                .nit(data.getNit())
                .ciudad(data.getCiudad())
                .despacho(data.getDespacho())
                .direccion(data.getDireccion())
                .build();
    }
}
