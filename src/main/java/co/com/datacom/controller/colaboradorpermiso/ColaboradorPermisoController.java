package co.com.datacom.controller.colaboradorpermiso;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import co.com.datacom.domain.usecase.colaboradorpermiso.ColaboradorPermisoUseCase;
import co.com.datacom.dto.colaboradorpermiso.ColaboradorPermisoResponseDto;
import co.com.datacom.dto.colaboradorpermiso.CreateColaboradorPermisoDto;
import co.com.datacom.dto.colaboradorpermiso.SesionColaboradorPermisoResponseDto;
import co.com.datacom.dto.colaboradorpermiso.UpdateSesionColaboradorPermisoDto;
import co.com.datacom.dto.colaboradorpermiso.VisibilidadRequestDto;
import org.springframework.web.server.ResponseStatusException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/colaborador-permisos")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ColaboradorPermisoController {

    private final ColaboradorPermisoUseCase useCase;

    @PostMapping
    public ResponseEntity<ColaboradorPermisoResponseDto> crearOActualizar(
            @Valid @RequestBody CreateColaboradorPermisoDto dto) {
        return ResponseEntity.status(HttpStatus.OK).body(useCase.createOrUpdate(dto));
    }

    @GetMapping
    public ResponseEntity<List<ColaboradorPermisoResponseDto>> listar() {
        return ResponseEntity.ok(useCase.findAll());
    }

    @GetMapping("/sesion")
    public ResponseEntity<SesionColaboradorPermisoResponseDto> obtenerSesion(
            Authentication authentication) {
        return ResponseEntity.ok(useCase.findBySessionUsername(resolveUsername(authentication)));
    }

    @PostMapping("/visibilidad")
    public ResponseEntity<Void> guardarVisibilidad(
            Authentication authentication,
            @Valid @RequestBody VisibilidadRequestDto dto) {
        useCase.saveVisibilidad(resolveUsername(authentication), dto);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/sesion")
    public ResponseEntity<ColaboradorPermisoResponseDto> actualizarSesion(
            Authentication authentication,
            @Valid @RequestBody UpdateSesionColaboradorPermisoDto dto) {
        return ResponseEntity.ok(useCase.createOrUpdateForSession(resolveUsername(authentication), dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ColaboradorPermisoResponseDto> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(useCase.findById(id));
    }

    @GetMapping("/colaborador/{colaboradorId}")
    public ResponseEntity<List<ColaboradorPermisoResponseDto>> listarPorColaborador(
            @PathVariable String colaboradorId) {
        return ResponseEntity.ok(useCase.findByColaboradorId(colaboradorId));
    }

    @GetMapping("/departamento/{departamentoId}")
    public ResponseEntity<List<ColaboradorPermisoResponseDto>> listarPorDepartamento(
            @PathVariable Long departamentoId) {
        return ResponseEntity.ok(useCase.findByDepartamentoId(departamentoId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ColaboradorPermisoResponseDto> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody CreateColaboradorPermisoDto dto) {
        return ResponseEntity.ok(useCase.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        useCase.delete(id);
        return ResponseEntity.noContent().build();
    }

    private String resolveUsername(Authentication authentication) {
        if (authentication == null
                || authentication.getName() == null
                || authentication.getName().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "No hay usuario autenticado en la sesión");
        }
        return authentication.getName().trim();
    }
}
