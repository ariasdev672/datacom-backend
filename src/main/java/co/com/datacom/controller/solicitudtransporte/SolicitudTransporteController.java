package co.com.datacom.controller.solicitudtransporte;

import co.com.datacom.domain.models.solicitudtransporte.Pasajero;
import co.com.datacom.domain.models.solicitudtransporte.SolicitudTransporteAereo;
import co.com.datacom.domain.models.solicitudtransporte.enums.SolicitudStatus;
import co.com.datacom.domain.usecase.solicitudtransporte.SolicitudTransporteUseCase;
import co.com.datacom.dto.solicitudtransporte.CreateSolicitudDto;
import co.com.datacom.dto.solicitudtransporte.SolicitudResponseDto;
import co.com.datacom.dto.solicitudtransporte.SolicitudTransporteDtoMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/solicitudes-transporte")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class SolicitudTransporteController {

    private final SolicitudTransporteUseCase useCase;
    private final SolicitudTransporteDtoMapper mapper;

    @PostMapping
    public ResponseEntity<SolicitudResponseDto> create(@Valid @RequestBody CreateSolicitudDto dto) {
        SolicitudTransporteAereo domain = mapper.toDomain(dto);
        SolicitudTransporteAereo created = useCase.create(domain);
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toResponse(created));
    }

    @GetMapping
    public ResponseEntity<List<SolicitudResponseDto>> findAll(
            @RequestParam(required = false) SolicitudStatus status,
            @RequestParam(required = false) String proyecto) {
        List<SolicitudResponseDto> list = useCase.findAll(status, proyecto).stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SolicitudResponseDto> findById(@PathVariable UUID id) {
        return ResponseEntity.ok(mapper.toResponse(useCase.findById(id)));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<SolicitudResponseDto> update(
            @PathVariable UUID id, 
            @Valid @RequestBody CreateSolicitudDto dto) {
        SolicitudTransporteAereo domain = mapper.toDomain(dto);
        return ResponseEntity.ok(mapper.toResponse(useCase.update(id, domain)));
    }

    @PatchMapping("/{id}/pasajeros")
    public ResponseEntity<SolicitudResponseDto> updatePasajeros(
            @PathVariable UUID id, 
            @Valid @RequestBody List<SolicitudResponseDto.PasajeroResponseDto> pasajerosDto) {
        List<Pasajero> pasajeros = pasajerosDto.stream()
                .map(mapper::pToDomain)
                .collect(Collectors.toList());
        return ResponseEntity.ok(mapper.toResponse(useCase.updatePasajeros(id, pasajeros)));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<SolicitudResponseDto> updateStatus(
            @PathVariable UUID id, 
            @RequestBody Map<String, String> payload) {
        SolicitudStatus status = SolicitudStatus.valueOf(payload.get("status"));
        return ResponseEntity.ok(mapper.toResponse(useCase.updateStatus(id, status)));
    }
}
