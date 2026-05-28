package co.com.datacom.controller.solicitudtransporte;

import co.com.datacom.domain.models.solicitudtransporte.PasajeroTerrestre;
import co.com.datacom.domain.models.solicitudtransporte.SolicitudTransporteTerrestre;
import co.com.datacom.domain.models.solicitudtransporte.enums.SolicitudStatus;
import co.com.datacom.domain.usecase.solicitudtransporte.SolicitudTransporteTerrestreUseCase;
import co.com.datacom.dto.solicitudtransporte.CreateSolicitudTerrestreDto;
import co.com.datacom.dto.solicitudtransporte.SolicitudTerrestreResponseDto;
import co.com.datacom.dto.solicitudtransporte.SolicitudTransporteTerrestreDtoMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Controlador REST para la gestión de Solicitudes de Transporte Terrestre.
 * Rutas: /api/v1/solicitudes-terrestre
 * Ética: Manejo transparente de la información y validación de integridad.
 */
@RestController
@RequestMapping("/api/v1/solicitudes-terrestre")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class SolicitudTransporteTerrestreController {

    private final SolicitudTransporteTerrestreUseCase useCase;
    private final SolicitudTransporteTerrestreDtoMapper mapper;

    @PostMapping
    public ResponseEntity<SolicitudTerrestreResponseDto> create(@Valid @RequestBody CreateSolicitudTerrestreDto dto) {
        SolicitudTransporteTerrestre domainRequest = mapper.toDomain(dto);
        SolicitudTransporteTerrestre saved = useCase.create(domainRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toResponse(saved));
    }

    @GetMapping
    public ResponseEntity<List<SolicitudTerrestreResponseDto>> list(
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String proyecto) {
        List<SolicitudTransporteTerrestre> list = useCase.findAll(status, proyecto);
        return ResponseEntity.ok(list.stream().map(mapper::toResponse).collect(Collectors.toList()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<SolicitudTerrestreResponseDto> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(mapper.toResponse(useCase.findById(id)));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<SolicitudTerrestreResponseDto> update(
            @PathVariable UUID id, 
            @Valid @RequestBody CreateSolicitudTerrestreDto dto) {
        SolicitudTransporteTerrestre updated = useCase.update(id, mapper.toDomain(dto));
        return ResponseEntity.ok(mapper.toResponse(updated));
    }

    @PatchMapping("/{id}/pasajeros")
    public ResponseEntity<SolicitudTerrestreResponseDto> updatePasajeros(
            @PathVariable UUID id,
            @RequestBody List<SolicitudTerrestreResponseDto.PasajeroResponseDto> pasajerosDto) {
        List<PasajeroTerrestre> pasajeros = pasajerosDto.stream()
                .map(mapper::pToDomain)
                .collect(Collectors.toList());
        SolicitudTransporteTerrestre updated = useCase.updatePasajeros(id, pasajeros);
        return ResponseEntity.ok(mapper.toResponse(updated));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<SolicitudTerrestreResponseDto> updateStatus(
            @PathVariable UUID id,
            @RequestParam SolicitudStatus status) {
        SolicitudTransporteTerrestre updated = useCase.updateStatus(id, status);
        return ResponseEntity.ok(mapper.toResponse(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        useCase.delete(id);
        return ResponseEntity.noContent().build();
    }
}
