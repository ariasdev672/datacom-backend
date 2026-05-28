package co.com.datacom.infrastructure.entryPoints.api.solicitudviaje;

import co.com.datacom.domain.models.solicitudviaje.SolicitudViaje;
import co.com.datacom.domain.usecase.solicitudviaje.SolicitudViajeUseCase;
import co.com.datacom.infrastructure.entryPoints.api.solicitudviaje.dto.SolicitudViajeDtoMapper;
import co.com.datacom.infrastructure.entryPoints.api.solicitudviaje.dto.SolicitudViajeRequestDto;
import co.com.datacom.infrastructure.entryPoints.api.solicitudviaje.dto.SolicitudViajeResponseDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/solicitudes-viaje")
@RequiredArgsConstructor
public class SolicitudViajeController {

    private final SolicitudViajeUseCase useCase;

    @PostMapping
    public ResponseEntity<SolicitudViajeResponseDto> create(@Valid @RequestBody SolicitudViajeRequestDto dto) {
        SolicitudViaje domain = SolicitudViajeDtoMapper.toDomain(dto);
        SolicitudViaje created = useCase.create(domain);
        return ResponseEntity.status(HttpStatus.CREATED).body(SolicitudViajeDtoMapper.toDto(created));
    }

    @GetMapping
    public ResponseEntity<List<SolicitudViajeResponseDto>> getAll() {
        List<SolicitudViaje> list = useCase.getAll();
        List<SolicitudViajeResponseDto> dtos = list.stream()
                .map(SolicitudViajeDtoMapper::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SolicitudViajeResponseDto> getById(@PathVariable String id) {
        SolicitudViaje found = useCase.getById(id);
        return ResponseEntity.ok(SolicitudViajeDtoMapper.toDto(found));
    }
}
