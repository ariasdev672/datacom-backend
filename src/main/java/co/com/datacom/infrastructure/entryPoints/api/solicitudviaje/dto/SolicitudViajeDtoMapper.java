package co.com.datacom.infrastructure.entryPoints.api.solicitudviaje.dto;

import co.com.datacom.domain.models.solicitudviaje.*;

import java.util.stream.Collectors;

public class SolicitudViajeDtoMapper {

    public static SolicitudViaje toDomain(SolicitudViajeRequestDto dto) {
        if (dto == null) return null;

        SolicitudViaje.SolicitudViajeBuilder builder = SolicitudViaje.builder()
                .codigo(dto.getCodigo())
                .fechaSolicitud(dto.getFechaSolicitud())
                .proyecto(dto.getProyecto())
                .area(dto.getArea())
                .solicitanteNombre(dto.getSolicitanteNombre())
                .tipoSolicitud(dto.getTipoSolicitud())
                .motivoViaje(dto.getMotivoViaje())
                .relacionProyecto(dto.getRelacionProyecto())
                .status(dto.getStatus());

        if (dto.getTransporte() != null) {
            builder.transporte(TransporteViaje.builder()
                    .origen(dto.getTransporte().getOrigen())
                    .destino(dto.getTransporte().getDestino())
                    .fechaSalida(dto.getTransporte().getFechaSalida())
                    .fechaRegreso(dto.getTransporte().getFechaRegreso())
                    .tipoTransporte(dto.getTransporte().getTipoTransporte())
                    .numeroPersonas(dto.getTransporte().getNumeroPersonas())
                    .build());
        }

        if (dto.getHospedaje() != null) {
            builder.hospedaje(HospedajeViaje.builder()
                    .ciudad(dto.getHospedaje().getCiudad())
                    .hotel(dto.getHospedaje().getHotel())
                    .fechaIngreso(dto.getHospedaje().getFechaIngreso())
                    .fechaSalida(dto.getHospedaje().getFechaSalida())
                    .numeroHabitaciones(dto.getHospedaje().getNumeroHabitaciones())
                    .numeroPersonas(dto.getHospedaje().getNumeroPersonas())
                    .build());
        }

        if (dto.getPersonas() != null) {
            builder.personas(dto.getPersonas().stream().map(p -> 
                PersonaViaje.builder()
                        .nombre(p.getNombre())
                        .documento(p.getDocumento())
                        .cargo(p.getCargo())
                        .telefono(p.getTelefono())
                        .build()
            ).collect(Collectors.toList()));
        }

        return builder.build();
    }

    public static SolicitudViajeResponseDto toDto(SolicitudViaje domain) {
        if (domain == null) return null;

        SolicitudViajeResponseDto dto = new SolicitudViajeResponseDto();
        dto.setId(domain.getId());
        dto.setCodigo(domain.getCodigo());
        dto.setFechaSolicitud(domain.getFechaSolicitud());
        dto.setProyecto(domain.getProyecto());
        dto.setArea(domain.getArea());
        dto.setSolicitanteNombre(domain.getSolicitanteNombre());
        dto.setTipoSolicitud(domain.getTipoSolicitud());
        dto.setMotivoViaje(domain.getMotivoViaje());
        dto.setRelacionProyecto(domain.getRelacionProyecto());
        dto.setStatus(domain.getStatus());
        dto.setCreatedAt(domain.getCreatedAt());
        dto.setUpdatedAt(domain.getUpdatedAt());

        if (domain.getTransporte() != null) {
            SolicitudViajeResponseDto.TransporteDto td = new SolicitudViajeResponseDto.TransporteDto();
            td.setOrigen(domain.getTransporte().getOrigen());
            td.setDestino(domain.getTransporte().getDestino());
            td.setFechaSalida(domain.getTransporte().getFechaSalida());
            td.setFechaRegreso(domain.getTransporte().getFechaRegreso());
            td.setTipoTransporte(domain.getTransporte().getTipoTransporte());
            td.setNumeroPersonas(domain.getTransporte().getNumeroPersonas());
            dto.setTransporte(td);
        }

        if (domain.getHospedaje() != null) {
            SolicitudViajeResponseDto.HospedajeDto hd = new SolicitudViajeResponseDto.HospedajeDto();
            hd.setCiudad(domain.getHospedaje().getCiudad());
            hd.setHotel(domain.getHospedaje().getHotel());
            hd.setFechaIngreso(domain.getHospedaje().getFechaIngreso());
            hd.setFechaSalida(domain.getHospedaje().getFechaSalida());
            hd.setNumeroHabitaciones(domain.getHospedaje().getNumeroHabitaciones());
            hd.setNumeroPersonas(domain.getHospedaje().getNumeroPersonas());
            dto.setHospedaje(hd);
        }

        if (domain.getAprobaciones() != null) {
            SolicitudViajeResponseDto.AprobacionesDto ad = new SolicitudViajeResponseDto.AprobacionesDto();
            ad.setSolicitante(domain.getAprobaciones().getSolicitante());
            ad.setJefeInmediato(domain.getAprobaciones().getJefeInmediato());
            ad.setAreaAdministrativa(domain.getAprobaciones().getAreaAdministrativa());
            dto.setAprobaciones(ad);
        }

        if (domain.getPersonas() != null) {
            dto.setPersonas(domain.getPersonas().stream().map(p -> {
                SolicitudViajeResponseDto.PersonaViajeDto pd = new SolicitudViajeResponseDto.PersonaViajeDto();
                pd.setNombre(p.getNombre());
                pd.setDocumento(p.getDocumento());
                pd.setCargo(p.getCargo());
                pd.setTelefono(p.getTelefono());
                return pd;
            }).collect(Collectors.toList()));
        }

        return dto;
    }
}
