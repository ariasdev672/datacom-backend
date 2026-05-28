package co.com.datacom.controller;

import co.com.datacom.entity.PuestoTrabajo;
import co.com.datacom.repository.PuestoTrabajoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/puestos-trabajo")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class PuestoTrabajoController {

    private final PuestoTrabajoRepository repository;

    @GetMapping
    public ResponseEntity<List<PuestoTrabajo>> getAll() {
        return ResponseEntity.ok(repository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PuestoTrabajo> getById(@PathVariable String id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<PuestoTrabajo> create(@RequestBody PuestoTrabajo puestoTrabajo) {
        return new ResponseEntity<>(repository.save(puestoTrabajo), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PuestoTrabajo> update(@PathVariable String id, @RequestBody PuestoTrabajo details) {
        return repository.findById(id)
                .map(puesto -> {
                    puesto.setNombreCargo(details.getNombreCargo());
                    puesto.setCodigoCargo(details.getCodigoCargo());
                    puesto.setDescripcion(details.getDescripcion());
                    puesto.setArea(details.getArea());
                    puesto.setNivelJerarquico(details.getNivelJerarquico());
                    puesto.setTipoContrato(details.getTipoContrato());
                    puesto.setEstado(details.getEstado());
                    return ResponseEntity.ok(repository.save(puesto));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        // Soft delete based on the requirement of using 'estado'
        return repository.findById(id)
                .map(puesto -> {
                    puesto.setEstado("INACTIVO");
                    repository.save(puesto);
                    return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
