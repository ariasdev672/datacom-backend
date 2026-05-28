package co.com.datacom.infrastructure.drivenAdapter.jpa.solicitudviaje;

import co.com.datacom.domain.models.solicitudviaje.*;
import co.com.datacom.infrastructure.drivenAdapter.jpa.solicitudviaje.data.*;

import java.util.stream.Collectors;

public class SolicitudViajeMapper {

    public static SolicitudViaje toDomain(SolicitudViajeData data) {
        if (data == null) return null;

        SolicitudViaje.SolicitudViajeBuilder builder = SolicitudViaje.builder()
                .id(data.getId())
                .codigo(data.getCodigo())
                .fechaSolicitud(data.getFechaSolicitud())
                .proyecto(data.getProyecto())
                .area(data.getArea())
                .solicitanteNombre(data.getSolicitanteNombre())
                .tipoSolicitud(data.getTipoSolicitud())
                .motivoViaje(data.getMotivoViaje())
                .relacionProyecto(data.getRelacionProyecto())
                .status(data.getStatus())
                .createdAt(data.getCreatedAt())
                .updatedAt(data.getUpdatedAt());

        if (data.getTransporte() != null) {
            builder.transporte(TransporteViaje.builder()
                    .origen(data.getTransporte().getOrigen())
                    .destino(data.getTransporte().getDestino())
                    .fechaSalida(data.getTransporte().getFechaSalida())
                    .fechaRegreso(data.getTransporte().getFechaRegreso())
                    .tipoTransporte(data.getTransporte().getTipoTransporte())
                    .numeroPersonas(data.getTransporte().getNumeroPersonas())
                    .build());
        }

        if (data.getHospedaje() != null) {
            builder.hospedaje(HospedajeViaje.builder()
                    .ciudad(data.getHospedaje().getCiudad())
                    .hotel(data.getHospedaje().getHotel())
                    .fechaIngreso(data.getHospedaje().getFechaIngresoHospedaje())
                    .fechaSalida(data.getHospedaje().getFechaSalidaHospedaje())
                    .numeroHabitaciones(data.getHospedaje().getNumeroHabitaciones())
                    .numeroPersonas(data.getHospedaje().getNumeroPersonasHospedaje())
                    .build());
        }

        if (data.getAprobaciones() != null) {
            builder.aprobaciones(AprobacionesViaje.builder()
                    .solicitante(data.getAprobaciones().getSolicitante())
                    .jefeInmediato(data.getAprobaciones().getJefeInmediato())
                    .areaAdministrativa(data.getAprobaciones().getAreaAdministrativa())
                    .build());
        }

        if (data.getPersonas() != null) {
            builder.personas(data.getPersonas().stream().map(p -> 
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

    public static SolicitudViajeData toData(SolicitudViaje domain) {
        if (domain == null) return null;

        SolicitudViajeData data = new SolicitudViajeData();
        data.setId(domain.getId() != null ? domain.getId() : java.util.UUID.randomUUID().toString());
        data.setCodigo(domain.getCodigo());
        data.setFechaSolicitud(domain.getFechaSolicitud());
        data.setProyecto(domain.getProyecto());
        data.setArea(domain.getArea());
        data.setSolicitanteNombre(domain.getSolicitanteNombre());
        data.setTipoSolicitud(domain.getTipoSolicitud());
        data.setMotivoViaje(domain.getMotivoViaje());
        data.setRelacionProyecto(domain.getRelacionProyecto());
        data.setStatus(domain.getStatus());
        data.setCreatedAt(domain.getCreatedAt());
        data.setUpdatedAt(domain.getUpdatedAt());

        if (domain.getTransporte() != null) {
            TransporteViajeData td = new TransporteViajeData();
            td.setOrigen(domain.getTransporte().getOrigen());
            td.setDestino(domain.getTransporte().getDestino());
            td.setFechaSalida(domain.getTransporte().getFechaSalida());
            td.setFechaRegreso(domain.getTransporte().getFechaRegreso());
            td.setTipoTransporte(domain.getTransporte().getTipoTransporte());
            td.setNumeroPersonas(domain.getTransporte().getNumeroPersonas());
            data.setTransporte(td);
        }

        if (domain.getHospedaje() != null) {
            HospedajeViajeData hd = new HospedajeViajeData();
            hd.setCiudad(domain.getHospedaje().getCiudad());
            hd.setHotel(domain.getHospedaje().getHotel());
            hd.setFechaIngresoHospedaje(domain.getHospedaje().getFechaIngreso());
            hd.setFechaSalidaHospedaje(domain.getHospedaje().getFechaSalida());
            hd.setNumeroHabitaciones(domain.getHospedaje().getNumeroHabitaciones());
            hd.setNumeroPersonasHospedaje(domain.getHospedaje().getNumeroPersonas());
            data.setHospedaje(hd);
        }

        if (domain.getAprobaciones() != null) {
            AprobacionesViajeData ad = new AprobacionesViajeData();
            ad.setSolicitante(domain.getAprobaciones().getSolicitante());
            ad.setJefeInmediato(domain.getAprobaciones().getJefeInmediato());
            ad.setAreaAdministrativa(domain.getAprobaciones().getAreaAdministrativa());
            data.setAprobaciones(ad);
        }

        if (domain.getPersonas() != null) {
            data.addPersonas(domain.getPersonas().stream().map(p -> {
                PersonaViajeData pd = new PersonaViajeData();
                pd.setNombre(p.getNombre());
                pd.setDocumento(p.getDocumento());
                pd.setCargo(p.getCargo());
                pd.setTelefono(p.getTelefono());
                return pd;
            }).collect(Collectors.toList()));
        }

        return data;
    }
}
