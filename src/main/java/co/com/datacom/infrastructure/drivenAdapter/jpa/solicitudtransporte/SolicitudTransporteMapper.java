package co.com.datacom.infrastructure.drivenAdapter.jpa.solicitudtransporte;

import co.com.datacom.domain.models.solicitudtransporte.Pasajero;
import co.com.datacom.domain.models.solicitudtransporte.SolicitudTransporteAereo;
import co.com.datacom.infrastructure.drivenAdapter.jpa.solicitudtransporte.data.PasajeroData;
import co.com.datacom.infrastructure.drivenAdapter.jpa.solicitudtransporte.data.SolicitudTransporteAereoData;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class SolicitudTransporteMapper {

    public SolicitudTransporteAereo toDomain(SolicitudTransporteAereoData data) {
        if (data == null) return null;
        return SolicitudTransporteAereo.builder()
                .idSolicitud(data.getIdSolicitud())
                .codigo(data.getCodigo())
                .fecha(data.getFecha())
                .proyecto(data.getProyecto())
                .area(data.getArea())
                .solicitante(data.getSolicitante())
                .status(data.getStatus())
                .ciudadOrigen(data.getCiudadOrigen())
                .ciudadDestino(data.getCiudadDestino())
                .fechaSalida(data.getFechaSalida())
                .fechaRegreso(data.getFechaRegreso())
                .tipoViaje(data.getTipoViaje())
                .aerolineaPreferida(data.getAerolineaPreferida())
                .horariosPreferidos(data.getHorariosPreferidos())
                .claseVuelo(data.getClaseVuelo())
                .motivoViaje(data.getMotivoViaje())
                .relacionProyecto(data.getRelacionProyecto())
                .jefeInmediato(data.getJefeInmediato())
                .areaAdministrativa(data.getAreaAdministrativa())
                .pasajeros(data.getPasajeros().stream().map(this::toPasajeroDomain).collect(Collectors.toList()))
                .createdAt(data.getCreatedAt())
                .updatedAt(data.getUpdatedAt())
                .build();
    }

    public SolicitudTransporteAereoData toData(SolicitudTransporteAereo domain) {
        if (domain == null) return null;
        SolicitudTransporteAereoData data = SolicitudTransporteAereoData.builder()
                .idSolicitud(domain.getIdSolicitud())
                .codigo(domain.getCodigo())
                .fecha(domain.getFecha())
                .proyecto(domain.getProyecto())
                .area(domain.getArea())
                .solicitante(domain.getSolicitante())
                .status(domain.getStatus())
                .ciudadOrigen(domain.getCiudadOrigen())
                .ciudadDestino(domain.getCiudadDestino())
                .fechaSalida(domain.getFechaSalida())
                .fechaRegreso(domain.getFechaRegreso())
                .tipoViaje(domain.getTipoViaje())
                .aerolineaPreferida(domain.getAerolineaPreferida())
                .horariosPreferidos(domain.getHorariosPreferidos())
                .claseVuelo(domain.getClaseVuelo())
                .motivoViaje(domain.getMotivoViaje())
                .relacionProyecto(domain.getRelacionProyecto())
                .jefeInmediato(domain.getJefeInmediato())
                .areaAdministrativa(domain.getAreaAdministrativa())
                .createdAt(domain.getCreatedAt())
                .updatedAt(domain.getUpdatedAt())
                .build();
        
        if (domain.getPasajeros() != null) {
            data.setPasajeros(domain.getPasajeros().stream().map(p -> {
                PasajeroData pd = toPasajeroData(p);
                pd.setSolicitud(data);
                return pd;
            }).collect(Collectors.toList()));
        }

        return data;
    }

    private Pasajero toPasajeroDomain(PasajeroData data) {
        return Pasajero.builder()
                .idPasajero(data.getIdPasajero())
                .numeroPasajero(data.getNumeroPasajero())
                .nombre(data.getNombre())
                .documento(data.getDocumento())
                .fechaNacimiento(data.getFechaNacimiento())
                .cargo(data.getCargo())
                .contacto(data.getContacto())
                .build();
    }

    private PasajeroData toPasajeroData(Pasajero domain) {
        return PasajeroData.builder()
                .idPasajero(domain.getIdPasajero())
                .numeroPasajero(domain.getNumeroPasajero())
                .nombre(domain.getNombre())
                .documento(domain.getDocumento())
                .fechaNacimiento(domain.getFechaNacimiento())
                .cargo(domain.getCargo())
                .contacto(domain.getContacto())
                .build();
    }
}
