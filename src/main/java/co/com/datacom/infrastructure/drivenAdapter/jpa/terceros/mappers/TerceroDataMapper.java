package co.com.datacom.infrastructure.drivenAdapter.jpa.terceros.mappers;

import co.com.datacom.domain.models.terceros.TerceroDomain;
import co.com.datacom.infrastructure.drivenAdapter.jpa.terceros.data.TerceroData;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class TerceroDataMapper {

    public static TerceroDomain toDomain(TerceroData data) {
        if (data == null) {
            return null;
        }
        return TerceroDomain.builder()
                .id(data.getId())
                .identificacion(data.getIdentificacion())
                .nombre(data.getNombre())
                .primerApellido(data.getPrimerApellido())
                .segundoApellido(data.getSegundoApellido())
                .direccion(data.getDireccion())
                .telefono(data.getTelefono())
                .email(data.getEmail())
                .build();
    }

    public static TerceroData toData(TerceroDomain domain) {
        if (domain == null) {
            return null;
        }
        return TerceroData.builder()
                .id(domain.getId())
                .identificacion(domain.getIdentificacion())
                .nombre(domain.getNombre())
                .primerApellido(domain.getPrimerApellido())
                .segundoApellido(domain.getSegundoApellido())
                .direccion(domain.getDireccion())
                .telefono(domain.getTelefono())
                .email(domain.getEmail())
                .build();
    }
}

