package co.com.datacom.controller.colaboradorasignacion;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import co.com.datacom.domain.usecase.colaboradorasignacion.ColaboradorAsignacionUseCase;
import co.com.datacom.dto.colaboradorasignacion.AsignacionRequestDto;
import co.com.datacom.dto.colaboradorasignacion.AsignacionResponseDto;
import co.com.datacom.dto.colaboradorasignacion.ColaboradorAsignadoDto;
import co.com.datacom.dto.colaboradorasignacion.VisibilidadPermisosRequestDto;
import co.com.datacom.dto.colaboradorasignacion.VisibilidadPermisosResponseDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/colaborador-asignaciones")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ColaboradorAsignacionController {

    private final ColaboradorAsignacionUseCase useCase;

    @PostMapping
    public ResponseEntity<AsignacionResponseDto> asignar(
            @Valid @RequestBody AsignacionRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(useCase.asignar(dto));
    }

    @GetMapping
    public ResponseEntity<List<AsignacionResponseDto>> listarTodas() {
        return ResponseEntity.ok(useCase.listarTodas());
    }

    @GetMapping(params = {"colaboradorId", "usuarioId"})
    public ResponseEntity<List<AsignacionResponseDto>> obtenerPorFiltros(
            @RequestParam(required = false) String colaboradorId,
            @RequestParam(required = false) String usuarioId) {
        return ResponseEntity.ok(useCase.obtenerPorFiltros(colaboradorId, usuarioId));
    }

    @GetMapping("/visibilidad")
    public ResponseEntity<VisibilidadPermisosResponseDto> obtenerVisibilidad(
            @RequestParam(required = false) String colaboradorId,
            @RequestParam(required = false) String usuarioId) {
        return ResponseEntity.ok(useCase.obtenerVisibilidad(colaboradorId, usuarioId));
    }

    @PostMapping("/visibilidad")
    public ResponseEntity<Void> guardarVisibilidad(
            @Valid @RequestBody VisibilidadPermisosRequestDto dto) {
        useCase.guardarVisibilidad(dto);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/departamento/{departamentoId}")
    public ResponseEntity<List<ColaboradorAsignadoDto>> obtenerColaboradoresPorDepartamento(
            @PathVariable Long departamentoId) {
        return ResponseEntity.ok(useCase.obtenerColaboradoresPorDepartamento(departamentoId));
    }
}
