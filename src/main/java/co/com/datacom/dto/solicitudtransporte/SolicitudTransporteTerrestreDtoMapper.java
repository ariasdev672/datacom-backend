package co.com.datacom.dto.solicitudtransporte;

import co.com.datacom.domain.models.solicitudtransporte.PasajeroTerrestre;
import co.com.datacom.domain.models.solicitudtransporte.SolicitudTransporteTerrestre;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

/**
 * Mapper para convertir entre DTOs y modelos de dominio en la capa de aplicación.
 */
@Component
public class SolicitudTransporteTerrestreDtoMapper {

    public SolicitudTransporteTerrestre toDomain(CreateSolicitudTerrestreDto dto) {
        if (dto == null) return null;
        return SolicitudTransporteTerrestre.builder()
                .codigo(dto.getCodigo())
                .fecha(dto.getFecha())
                .proyecto(dto.getProyecto())
                .area(dto.getArea())
                .solicitante(dto.getSolicitante())
                .tipoServicio(dto.getServicio().getTipoServicio())
                .tipoVehiculo(dto.getServicio().getTipoVehiculo())
                .origen(dto.getTransporte().getOrigen())
                .destino(dto.getTransporte().getDestino())
                .fechaHoraSalida(dto.getTransporte().getFechaHoraSalida())
                .fechaHoraRegreso(dto.getTransporte().getFechaHoraRegreso())
                .motivoTraslado(dto.getJustificacion().getMotivoTraslado())
                .relacionProyecto(dto.getJustificacion().getRelacionProyecto())
                .jefeInmediato(dto.getAprobaciones().getJefeInmediato())
                .areaAdministrativa(dto.getAprobaciones().getAreaAdministrativa())
                .pasajeros(dto.getPasajeros().stream().map(this::pToDomain).collect(Collectors.toList()))
                .build();
    }

    public SolicitudTerrestreResponseDto toResponse(SolicitudTransporteTerrestre domain) {
        if (domain == null) return null;
        return SolicitudTerrestreResponseDto.builder()
                .idSolicitud(domain.getIdSolicitud())
                .codigo(domain.getCodigo())
                .fecha(domain.getFecha())
                .proyecto(domain.getProyecto())
                .area(domain.getArea())
                .solicitante(domain.getSolicitante())
                .status(domain.getStatus())
                .numeroDePPersonas(domain.getNumeroDePPersonas())
                .servicio(SolicitudTerrestreResponseDto.ServicioResponseDto.builder()
                        .tipoServicio(domain.getTipoServicio())
                        .tipoVehiculo(domain.getTipoVehiculo())
                        .build())
                .transporte(SolicitudTerrestreResponseDto.TransporteResponseDto.builder()
                        .origen(domain.getOrigen())
                        .destino(domain.getDestino())
                        .fechaHoraSalida(domain.getFechaHoraSalida())
                        .fechaHoraRegreso(domain.getFechaHoraRegreso())
                        .build())
                .pasajeros(domain.getPasajeros().stream().map(this::pToResponse).collect(Collectors.toList()))
                .justificacion(SolicitudTerrestreResponseDto.JustificacionResponseDto.builder()
                        .motivoTraslado(domain.getMotivoTraslado())
                        .relacionProyecto(domain.getRelacionProyecto())
                        .build())
                .aprobaciones(SolicitudTerrestreResponseDto.AprobacionesResponseDto.builder()
                        .jefeInmediato(domain.getJefeInmediato())
                        .areaAdministrativa(domain.getAreaAdministrativa())
                        .build())
                .createdAt(domain.getCreatedAt())
                .updatedAt(domain.getUpdatedAt())
                .build();
    }

    private PasajeroTerrestre pToDomain(CreateSolicitudTerrestreDto.PasajeroDto dto) {
        return PasajeroTerrestre.builder()
                .nombre(dto.getNombre())
                .documento(dto.getDocumento())
                .cargo(dto.getCargo())
                .telefono(dto.getTelefono())
                .build();
    }

    private SolicitudTerrestreResponseDto.PasajeroResponseDto pToResponse(PasajeroTerrestre domain) {
        return SolicitudTerrestreResponseDto.PasajeroResponseDto.builder()
                .idPasajero(domain.getIdPasajero())
                .numeroPasajero(domain.getNumeroPasajero())
                .nombre(domain.getNombre())
                .documento(domain.getDocumento())
                .cargo(domain.getCargo())
                .telefono(domain.getTelefono())
                .build();
    }

    public PasajeroTerrestre pToDomain(SolicitudTerrestreResponseDto.PasajeroResponseDto dto) {
        return PasajeroTerrestre.builder()
                .idPasajero(dto.getIdPasajero())
                .numeroPasajero(dto.getNumeroPasajero())
                .nombre(dto.getNombre())
                .documento(dto.getDocumento())
                .cargo(dto.getCargo())
                .telefono(dto.getTelefono())
                .build();
    }
}
