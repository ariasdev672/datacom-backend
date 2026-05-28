package co.com.datacom.controller;

import co.com.datacom.domain.models.requisicion.Requisicion;
import co.com.datacom.domain.models.requisicion.RequisicionStatus;
import co.com.datacom.domain.usecase.requisicion.*;
import co.com.datacom.dto.requisicion.CreateRequisicionDto;
import co.com.datacom.dto.requisicion.CreateRequisicionItemDto;
import co.com.datacom.dto.requisicion.RequisicionItemResponseDto;
import co.com.datacom.dto.requisicion.RequisicionResponseDto;
import co.com.datacom.dto.requisicion.UpdateRequisicionStatusDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/requisiciones")
@RequiredArgsConstructor
public class RequisicionController {

    private final CreateRequisicionUseCase createRequisicionUseCase;
    private final GetAllRequisicionesUseCase getAllRequisicionesUseCase;
    private final GetRequisicionByIdUseCase getRequisicionByIdUseCase;
    private final UpdateRequisicionUseCase updateRequisicionUseCase;
    private final UpdateRequisicionItemsUseCase updateRequisicionItemsUseCase;
    private final UpdateRequisicionStatusUseCase updateRequisicionStatusUseCase;
    private final DeleteRequisicionUseCase deleteRequisicionUseCase;

    @PostMapping
    public ResponseEntity<RequisicionResponseDto> create(
            @Valid @RequestBody CreateRequisicionDto dto) {
        Requisicion created = createRequisicionUseCase.execute(toDomain(dto));
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponseDto(created));
    }

    @GetMapping
    public ResponseEntity<List<RequisicionResponseDto>> getAll(
            @RequestParam(required = false) RequisicionStatus status) {
        List<Requisicion> all = getAllRequisicionesUseCase.execute(status);
        List<RequisicionResponseDto> response = all.stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RequisicionResponseDto> getById(
            @PathVariable String id) {
        Requisicion found = getRequisicionByIdUseCase.execute(id);
        return ResponseEntity.ok(toResponseDto(found));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<RequisicionResponseDto> update(
            @PathVariable String id,
            @Valid @RequestBody CreateRequisicionDto dto) {
        Requisicion updated = updateRequisicionUseCase.execute(id, toDomain(dto));
        return ResponseEntity.ok(toResponseDto(updated));
    }

    @PatchMapping("/{id}/items")
    public ResponseEntity<RequisicionResponseDto> replaceItems(
            @PathVariable String id,
            @Valid @RequestBody List<CreateRequisicionItemDto> dtos) {
        List<co.com.datacom.domain.models.requisicion.RequisicionItem> domainItems = dtos.stream()
                .map(this::toDomainItem)
                .collect(Collectors.toList());
        Requisicion updated = updateRequisicionItemsUseCase.execute(id, domainItems);
        return ResponseEntity.ok(toResponseDto(updated));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<RequisicionResponseDto> updateStatus(
            @PathVariable String id,
            @Valid @RequestBody UpdateRequisicionStatusDto dto) {
        Requisicion updated = updateRequisicionStatusUseCase.execute(id, dto.getStatus());
        return ResponseEntity.ok(toResponseDto(updated));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String id) {
        deleteRequisicionUseCase.execute(id);
    }

    // --- Helpers MapStruct equivalents ---
    
    private Requisicion toDomain(CreateRequisicionDto dto) {
        return Requisicion.builder()
                .proyecto(dto.getProyecto())
                .lineaAccion(dto.getLineaAccion())
                .mandato(dto.getMandato())
                .municipio(dto.getMunicipio())
                .fechaSolicitud(dto.getFechaSolicitud())
                .lugarEntrega(dto.getLugarEntrega())
                .fechaEntrega(dto.getFechaEntrega())
                .solicitante(dto.getSolicitante())
                .justificacion(dto.getJustificacion())
                .recomendaciones(dto.getRecomendaciones())
                .items(dto.getItems() != null ? dto.getItems().stream().map(this::toDomainItem).collect(Collectors.toList()) : null)
                .build();
    }

    private co.com.datacom.domain.models.requisicion.RequisicionItem toDomainItem(CreateRequisicionItemDto dto) {
        return co.com.datacom.domain.models.requisicion.RequisicionItem.builder()
                .detalle(dto.getDetalle())
                .unidad(dto.getUnidad())
                .cantidad(dto.getCantidad())
                .precioUnitario(dto.getPrecioUnitario())
                .build();
    }

    private RequisicionResponseDto toResponseDto(Requisicion domain) {
        return RequisicionResponseDto.builder()
                .idRequisicion(domain.getId())
                .proyecto(domain.getProyecto())
                .lineaAccion(domain.getLineaAccion())
                .mandato(domain.getMandato())
                .municipio(domain.getMunicipio())
                .fechaSolicitud(domain.getFechaSolicitud())
                .lugarEntrega(domain.getLugarEntrega())
                .fechaEntrega(domain.getFechaEntrega())
                .solicitante(domain.getSolicitante())
                .justificacion(domain.getJustificacion())
                .recomendaciones(domain.getRecomendaciones())
                .status(domain.getStatus())
                .createdAt(domain.getCreatedAt())
                .updatedAt(domain.getUpdatedAt())
                .items(domain.getItems() != null ? domain.getItems().stream().map(this::toResponseItemDto).collect(Collectors.toList()) : null)
                .build();
    }

    private RequisicionItemResponseDto toResponseItemDto(co.com.datacom.domain.models.requisicion.RequisicionItem item) {
        return RequisicionItemResponseDto.builder()
                .idItem(item.getId())
                .numeroItem(item.getNumeroItem())
                .detalle(item.getDetalle())
                .unidad(item.getUnidad())
                .cantidad(item.getCantidad())
                .precioUnitario(item.getPrecioUnitario())
                .totalItem(item.getTotalItem())
                .build();
    }
}
