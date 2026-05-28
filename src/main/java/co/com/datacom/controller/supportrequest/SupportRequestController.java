package co.com.datacom.controller.supportrequest;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import co.com.datacom.domain.models.supportrequest.SupportRequest;
import co.com.datacom.domain.models.supportrequest.enums.EstadoTicket;
import co.com.datacom.domain.usecase.supportrequest.SupportRequestUseCase;
import co.com.datacom.dto.supportrequest.CreateSupportRequestDto;
import co.com.datacom.dto.supportrequest.SupportRequestDtoMapper;
import co.com.datacom.dto.supportrequest.SupportRequestResponseDto;
import co.com.datacom.dto.supportrequest.UpdateStatusDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

/**
 * Controlador REST para el módulo de solicitudes de soporte.
 * Expone endpoints para crear solicitudes, subir adjuntos,
 * consultar historial y actualizar estados de ticket.
 */
@RestController
@RequestMapping("/api/v1/support")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class SupportRequestController {

    private final SupportRequestUseCase useCase;
    private final SupportRequestDtoMapper mapper;

    /**
     * Crea una nueva solicitud de soporte (sin adjuntos).
     * Los archivos se suben en un segundo paso vía POST /{id}/attachments.
     */
    @PostMapping
    public ResponseEntity<SupportRequestResponseDto> create(
            @Valid @RequestBody CreateSupportRequestDto dto) {
        SupportRequest domain = mapper.toDomain(dto);
        SupportRequest created = useCase.create(domain);
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toResponse(created));
    }

    /**
     * Sube archivos adjuntos a una solicitud existente.
     * Valida tipo de archivo, tamaño y cantidad máxima.
     */
    @PostMapping(value = "/{id}/attachments", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<SupportRequestResponseDto> uploadAttachments(
            @PathVariable Long id,
            @RequestParam("files") MultipartFile[] files) {
        useCase.uploadAttachments(id, files);
        SupportRequest updated = useCase.findById(id);
        return ResponseEntity.ok(mapper.toResponse(updated));
    }

    /**
     * Lista solicitudes de soporte con filtros opcionales por estado y email.
     */
    @GetMapping
    public ResponseEntity<List<SupportRequestResponseDto>> findAll(
            @RequestParam(required = false) EstadoTicket status,
            @RequestParam(required = false) String email) {
        List<SupportRequestResponseDto> list = useCase.findAll(status, email).stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }

    /**
     * Obtiene una solicitud por ID con sus archivos adjuntos.
     */
    @GetMapping("/{id}")
    public ResponseEntity<SupportRequestResponseDto> findById(@PathVariable Long id) {
        return ResponseEntity.ok(mapper.toResponse(useCase.findById(id)));
    }

    /**
     * Actualiza el estado de un ticket de soporte.
     */
    @PatchMapping("/{id}/status")
    public ResponseEntity<SupportRequestResponseDto> updateStatus(
            @PathVariable Long id,
            @Valid @RequestBody UpdateStatusDto dto) {
        SupportRequest updated = useCase.updateStatus(id, dto.getStatus());
        return ResponseEntity.ok(mapper.toResponse(updated));
    }
}
