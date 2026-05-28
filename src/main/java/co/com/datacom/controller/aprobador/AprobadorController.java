package co.com.datacom.controller.aprobador;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import co.com.datacom.domain.usecase.aprobador.AprobadorSistemaUseCase;
import co.com.datacom.dto.aprobador.AprobadorResponseDto;
import co.com.datacom.dto.aprobador.CreateAprobadorDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

/**
 * Aprobadores del sistema (colaboradores con permiso de aprobar crear / actualizar / eliminar).
 * Base: {@code /api/v1/aprobadores}
 */
@RestController
@RequestMapping("/api/v1/aprobadores")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AprobadorController {

    private final AprobadorSistemaUseCase useCase;

    @PostMapping
    public ResponseEntity<AprobadorResponseDto> crearOActualizar(
            @Valid @RequestBody CreateAprobadorDto dto) {
        AprobadorResponseDto saved = useCase.createOrUpdate(dto);
        return ResponseEntity.status(HttpStatus.OK).body(saved);
    }

    @GetMapping
    public ResponseEntity<List<AprobadorResponseDto>> listar() {
        return ResponseEntity.ok(useCase.findAll());
    }
}
