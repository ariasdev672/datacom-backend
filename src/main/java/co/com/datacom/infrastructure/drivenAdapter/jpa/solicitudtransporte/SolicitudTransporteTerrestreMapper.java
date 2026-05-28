package co.com.datacom.infrastructure.drivenAdapter.jpa.solicitudtransporte;

import co.com.datacom.domain.models.solicitudtransporte.PasajeroTerrestre;
import co.com.datacom.domain.models.solicitudtransporte.SolicitudTransporteTerrestre;
import co.com.datacom.infrastructure.drivenAdapter.jpa.solicitudtransporte.data.PasajeroTerrestreData;
import co.com.datacom.infrastructure.drivenAdapter.jpa.solicitudtransporte.data.SolicitudTransporteTerrestreData;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

/**
 * Mapper manual para convertir entre modelos de dominio y entidades JPA.
 */
@Component
public class SolicitudTransporteTerrestreMapper {

    public SolicitudTransporteTerrestre toDomain(SolicitudTransporteTerrestreData data) {
        if (data == null) return null;
        return SolicitudTransporteTerrestre.builder()
                .idSolicitud(data.getIdSolicitud())
                .codigo(data.getCodigo())
                .fecha(data.getFecha())
                .proyecto(data.getProyecto())
                .area(data.getArea())
                .solicitante(data.getSolicitante())
                .status(data.getStatus())
                .tipoServicio(data.getTipoServicio())
                .tipoVehiculo(data.getTipoVehiculo())
                .origen(data.getOrigen())
                .destino(data.getDestino())
                .fechaHoraSalida(data.getFechaHoraSalida())
                .fechaHoraRegreso(data.getFechaHoraRegreso())
                .motivoTraslado(data.getMotivoTraslado())
                .relacionProyecto(data.getRelacionProyecto())
                .jefeInmediato(data.getJefeInmediato())
                .areaAdministrativa(data.getAreaAdministrativa())
                .pasajeros(data.getPasajeros() != null ? 
                        data.getPasajeros().stream().map(this::toPasajeroDomain).collect(Collectors.toList()) : null)
                .createdAt(data.getCreatedAt())
                .updatedAt(data.getUpdatedAt())
                .build();
    }

    public SolicitudTransporteTerrestreData toData(SolicitudTransporteTerrestre domain) {
        if (domain == null) return null;
        SolicitudTransporteTerrestreData data = SolicitudTransporteTerrestreData.builder()
                .idSolicitud(domain.getIdSolicitud())
                .codigo(domain.getCodigo())
                .fecha(domain.getFecha())
                .proyecto(domain.getProyecto())
                .area(domain.getArea())
                .solicitante(domain.getSolicitante())
                .status(domain.getStatus())
                .tipoServicio(domain.getTipoServicio())
                .tipoVehiculo(domain.getTipoVehiculo())
                .origen(domain.getOrigen())
                .destino(domain.getDestino())
                .fechaHoraSalida(domain.getFechaHoraSalida())
                .fechaHoraRegreso(domain.getFechaHoraRegreso())
                .motivoTraslado(domain.getMotivoTraslado())
                .relacionProyecto(domain.getRelacionProyecto())
                .jefeInmediato(domain.getJefeInmediato())
                .areaAdministrativa(domain.getAreaAdministrativa())
                .createdAt(domain.getCreatedAt())
                .updatedAt(domain.getUpdatedAt())
                .build();
        
        if (domain.getPasajeros() != null) {
            data.setPasajeros(domain.getPasajeros().stream().map(p -> {
                PasajeroTerrestreData pd = toPasajeroData(p);
                pd.setSolicitud(data);
                return pd;
            }).collect(Collectors.toList()));
        }

        return data;
    }

    private PasajeroTerrestre toPasajeroDomain(PasajeroTerrestreData data) {
        return PasajeroTerrestre.builder()
                .idPasajero(data.getIdPasajero())
                .numeroPasajero(data.getNumeroPasajero())
                .nombre(data.getNombre())
                .documento(data.getDocumento())
                .cargo(data.getCargo())
                .telefono(data.getTelefono())
                .build();
    }

    private PasajeroTerrestreData toPasajeroData(PasajeroTerrestre domain) {
        return PasajeroTerrestreData.builder()
                .idPasajero(domain.getIdPasajero())
                .numeroPasajero(domain.getNumeroPasajero())
                .nombre(domain.getNombre())
                .documento(domain.getDocumento())
                .cargo(domain.getCargo())
                .telefono(domain.getTelefono())
                .build();
    }
}
