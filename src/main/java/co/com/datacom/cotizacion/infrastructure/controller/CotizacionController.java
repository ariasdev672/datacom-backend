package co.com.datacom.cotizacion.infrastructure.controller;

import co.com.datacom.cotizacion.application.dto.*;
import co.com.datacom.cotizacion.application.service.CotizacionService;
import co.com.datacom.cotizacion.domain.model.CotizacionStatus;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/cotizaciones")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class CotizacionController {

    private final CotizacionService service;

    @PostMapping
    public ResponseEntity<CotizacionResponseDto> create(@Valid @RequestBody CreateCotizacionDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(dto));
    }

    @GetMapping
    public List<CotizacionResponseDto> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public CotizacionResponseDto findById(@PathVariable UUID id) {
        return service.findById(id);
    }

    @GetMapping("/{id}/comparativo")
    public ComparativoDto getComparativo(@PathVariable UUID id) {
        return service.getComparativo(id);
    }

    @PatchMapping("/{id}/ganador")
    public ResponseEntity<Void> setGanador(@PathVariable UUID id, @RequestParam UUID proveedorId) {
        service.setGanador(id, proveedorId);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Void> updateStatus(@PathVariable UUID id, @RequestParam CotizacionStatus status) {
        service.updateStatus(id, status);
        return ResponseEntity.noContent().build();
    }
}
