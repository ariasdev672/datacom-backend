package co.com.datacom.domain.usecase.solicitudrequerimientoviaje;

import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import co.com.datacom.domain.models.solicitudrequerimientoviaje.EstadoSolicitudRequerimientoViaje;
import co.com.datacom.dto.solicitudrequerimientoviaje.CreateSolicitudRequerimientoViajeDto;
import co.com.datacom.dto.solicitudrequerimientoviaje.SolicitudRequerimientoViajeResponseDto;
import co.com.datacom.dto.solicitudrequerimientoviaje.UpdateEstadoSolicitudRequerimientoViajeDto;
import co.com.datacom.exceptions.InvalidRequestServiceException;
import co.com.datacom.exceptions.NotFoundException;
import co.com.datacom.infrastructure.drivenAdapter.jpa.solicitudrequerimientoviaje.SolicitudRequerimientoViajeJpaRepository;
import co.com.datacom.infrastructure.drivenAdapter.jpa.solicitudrequerimientoviaje.data.SolicitudRequerimientoViajeData;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SolicitudRequerimientoViajeUseCase {

    private final SolicitudRequerimientoViajeJpaRepository repository;

    @Transactional
    public SolicitudRequerimientoViajeResponseDto create(CreateSolicitudRequerimientoViajeDto dto) {
        validateBusinessRules(dto);
        SolicitudRequerimientoViajeData entity = SolicitudRequerimientoViajeData.builder()
                .codigo(null)
                .fechaSolicitud(dto.getFechaSolicitud())
                .nombreEmpleado(dto.getNombreEmpleado().trim())
                .cedula(dto.getCedula().trim())
                .correoElectronico(dto.getCorreoElectronico().trim())
                .celular(dto.getCelular().trim())
                .motivoViaje(dto.getMotivoViaje().trim())
                .fechaViajeIda(dto.getFechaViajeIda())
                .fechaRegreso(dto.getFechaRegreso())
                .lugarRecogida(dto.getLugarRecogida().trim())
                .horarioSugeridoIda(dto.getHorarioSugeridoIda().trim())
                .rutaIda(dto.getRutaIda().trim())
                .rutaRegreso(dto.getRutaRegreso().trim())
                .rutaVuelta(dto.getRutaVuelta().trim())
                .pernoctan(dto.isPernoctan())
                .tipoTransporte(dto.getTipoTransporte())
                .lugarRecogidaRegreso(dto.getLugarRecogidaRegreso().trim())
                .horarioSugeridoRegreso(dto.getHorarioSugeridoRegreso().trim())
                .proyectoCentroCosto(dto.getProyectoCentroCosto().trim())
                .observaciones(dto.getObservaciones() != null ? dto.getObservaciones().trim() : null)
                .estado(EstadoSolicitudRequerimientoViaje.REVISION)
                .build();
        entity = repository.save(entity);
        return toResponse(entity);
    }

    private void validateBusinessRules(CreateSolicitudRequerimientoViajeDto dto) {
        if (dto.getFechaRegreso().isBefore(dto.getFechaViajeIda())) {
            throw new InvalidRequestServiceException("La fecha de regreso no puede ser anterior a la fecha de viaje de ida.");
        }
    }

    @Transactional
    public SolicitudRequerimientoViajeResponseDto updateEstado(Long id, UpdateEstadoSolicitudRequerimientoViajeDto dto) {
        SolicitudRequerimientoViajeData entity = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Solicitud no encontrada: " + id));
        entity.setEstado(dto.getEstado());
        entity = repository.save(entity);
        return toResponse(entity);
    }

    public java.util.List<SolicitudRequerimientoViajeResponseDto> findAll() {
        return repository.findAllByOrderByCreatedAtDesc().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public SolicitudRequerimientoViajeResponseDto findById(Long id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NotFoundException("Solicitud no encontrada: " + id));
    }

    private SolicitudRequerimientoViajeResponseDto toResponse(SolicitudRequerimientoViajeData e) {
        return SolicitudRequerimientoViajeResponseDto.builder()
                .id(e.getId())
                .codigo(e.getCodigo())
                .estado(e.getEstado() != null ? e.getEstado().name() : EstadoSolicitudRequerimientoViaje.REVISION.name())
                .fechaSolicitud(e.getFechaSolicitud())
                .nombreEmpleado(e.getNombreEmpleado())
                .cedula(e.getCedula())
                .correoElectronico(e.getCorreoElectronico())
                .celular(e.getCelular())
                .motivoViaje(e.getMotivoViaje())
                .fechaViajeIda(e.getFechaViajeIda())
                .fechaRegreso(e.getFechaRegreso())
                .lugarRecogida(e.getLugarRecogida())
                .horarioSugeridoIda(e.getHorarioSugeridoIda())
                .rutaIda(e.getRutaIda())
                .rutaRegreso(e.getRutaRegreso())
                .rutaVuelta(e.getRutaVuelta())
                .pernoctan(e.isPernoctan())
                .tipoTransporte(e.getTipoTransporte())
                .lugarRecogidaRegreso(e.getLugarRecogidaRegreso())
                .horarioSugeridoRegreso(e.getHorarioSugeridoRegreso())
                .proyectoCentroCosto(e.getProyectoCentroCosto())
                .observaciones(e.getObservaciones())
                .createdAt(e.getCreatedAt())
                .build();
    }
}
