package co.com.datacom.controller.solicitudrequerimientoviaje;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import co.com.datacom.domain.usecase.solicitudrequerimientoviaje.SolicitudRequerimientoViajeUseCase;
import co.com.datacom.dto.solicitudrequerimientoviaje.CreateSolicitudRequerimientoViajeDto;
import co.com.datacom.dto.solicitudrequerimientoviaje.SolicitudRequerimientoViajeResponseDto;
import co.com.datacom.dto.solicitudrequerimientoviaje.UpdateEstadoSolicitudRequerimientoViajeDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

/**
 * Gestión de solicitudes / requerimientos de viaje administrativo.
 * Base: {@code /api/v1/solicitudes-requerimiento-viaje}
 */
@RestController
@RequestMapping("/api/v1/solicitudes-requerimiento-viaje")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class SolicitudRequerimientoViajeController {

    private final SolicitudRequerimientoViajeUseCase useCase;

    @PostMapping
    public ResponseEntity<SolicitudRequerimientoViajeResponseDto> create(
            @Valid @RequestBody CreateSolicitudRequerimientoViajeDto dto) {
        SolicitudRequerimientoViajeResponseDto saved = useCase.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping
    public ResponseEntity<List<SolicitudRequerimientoViajeResponseDto>> list() {
        return ResponseEntity.ok(useCase.findAll());
    }

    /**
     * Actualiza únicamente el estado (Aprobación, Revisión, Rechazada).
     */
    @PatchMapping("/{id}/estado")
    public ResponseEntity<SolicitudRequerimientoViajeResponseDto> updateEstado(
            @PathVariable Long id,
            @Valid @RequestBody UpdateEstadoSolicitudRequerimientoViajeDto dto) {
        return ResponseEntity.ok(useCase.updateEstado(id, dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<SolicitudRequerimientoViajeResponseDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(useCase.findById(id));
    }
}
