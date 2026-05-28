package co.com.datacom.dto.solicitudtransporte;

import co.com.datacom.domain.models.solicitudtransporte.Pasajero;
import co.com.datacom.domain.models.solicitudtransporte.SolicitudTransporteAereo;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class SolicitudTransporteDtoMapper {

    public SolicitudTransporteAereo toDomain(CreateSolicitudDto dto) {
        if (dto == null) return null;
        return SolicitudTransporteAereo.builder()
                .codigo(dto.getCodigo())
                .fecha(dto.getFecha())
                .proyecto(dto.getProyecto())
                .area(dto.getArea())
                .solicitante(dto.getSolicitante())
                .ciudadOrigen(dto.getViaje().getCiudadOrigen())
                .ciudadDestino(dto.getViaje().getCiudadDestino())
                .fechaSalida(dto.getViaje().getFechaSalida())
                .fechaRegreso(dto.getViaje().getFechaRegreso())
                .tipoViaje(dto.getViaje().getTipoViaje())
                .aerolineaPreferida(dto.getPreferencias() != null ? dto.getPreferencias().getAerolineaPreferida() : null)
                .horariosPreferidos(dto.getPreferencias() != null ? dto.getPreferencias().getHorariosPreferidos() : null)
                .claseVuelo(dto.getPreferencias() != null ? dto.getPreferencias().getClaseVuelo() : null)
                .motivoViaje(dto.getJustificacion().getMotivoViaje())
                .relacionProyecto(dto.getJustificacion().getRelacionProyecto())
                .jefeInmediato(dto.getAprobaciones().getJefeInmediato())
                .areaAdministrativa(dto.getAprobaciones().getAreaAdministrativa())
                .pasajeros(dto.getPasajeros().stream().map(this::pToDomain).collect(Collectors.toList()))
                .build();
    }

    public SolicitudResponseDto toResponse(SolicitudTransporteAereo domain) {
        if (domain == null) return null;
        return SolicitudResponseDto.builder()
                .idSolicitud(domain.getIdSolicitud())
                .codigo(domain.getCodigo())
                .fecha(domain.getFecha())
                .proyecto(domain.getProyecto())
                .area(domain.getArea())
                .solicitante(domain.getSolicitante())
                .status(domain.getStatus())
                .viaje(SolicitudResponseDto.ViajeDto.builder()
                        .ciudadOrigen(domain.getCiudadOrigen())
                        .ciudadDestino(domain.getCiudadDestino())
                        .fechaSalida(domain.getFechaSalida())
                        .fechaRegreso(domain.getFechaRegreso())
                        .tipoViaje(domain.getTipoViaje())
                        .build())
                .pasajeros(domain.getPasajeros().stream().map(this::pToResponse).collect(Collectors.toList()))
                .preferencias(SolicitudResponseDto.PreferenciasDto.builder()
                        .aerolineaPreferida(domain.getAerolineaPreferida())
                        .horariosPreferidos(domain.getHorariosPreferidos())
                        .claseVuelo(domain.getClaseVuelo())
                        .build())
                .justificacion(SolicitudResponseDto.JustificacionDto.builder()
                        .motivoViaje(domain.getMotivoViaje())
                        .relacionProyecto(domain.getRelacionProyecto())
                        .build())
                .aprobaciones(SolicitudResponseDto.AprobacionesDto.builder()
                        .jefeInmediato(domain.getJefeInmediato())
                        .areaAdministrativa(domain.getAreaAdministrativa())
                        .build())
                .createdAt(domain.getCreatedAt())
                .updatedAt(domain.getUpdatedAt())
                .build();
    }

    private Pasajero pToDomain(CreateSolicitudDto.PasajeroInputDto dto) {
        return Pasajero.builder()
                .nombre(dto.getNombre())
                .documento(dto.getDocumento())
                .fechaNacimiento(dto.getFechaNacimiento())
                .cargo(dto.getCargo())
                .contacto(dto.getContacto())
                .build();
    }

    public Pasajero pToDomain(SolicitudResponseDto.PasajeroResponseDto dto) {
        return Pasajero.builder()
                .nombre(dto.getNombre())
                .documento(dto.getDocumento())
                .fechaNacimiento(dto.getFechaNacimiento())
                .cargo(dto.getCargo())
                .contacto(dto.getContacto())
                .build();
    }

    private SolicitudResponseDto.PasajeroResponseDto pToResponse(Pasajero domain) {
        return SolicitudResponseDto.PasajeroResponseDto.builder()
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
