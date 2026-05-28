package co.com.datacom.controller.permissions;

import co.com.datacom.dto.permissions.ModuleWithActionsDTO;
import co.com.datacom.dto.permissions.SavePermissionsRequestDTO;
import co.com.datacom.dto.permissions.WorkerPermissionsDTO;
import co.com.datacom.dto.permissions.WorkerSummaryDTO;
import co.com.datacom.service.permissions.WorkerPermissionService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class WorkerPermissionController {

    private final WorkerPermissionService permissionService;

    @GetMapping("/workers")
    public ResponseEntity<List<WorkerSummaryDTO>> searchWorkers(
            @RequestParam(name = "search", required = false) String search,
            @RequestParam(name = "active", required = false) Boolean active) {
        return ResponseEntity.ok(permissionService.searchWorkers(search));
    }

    @GetMapping("/modules")
    public ResponseEntity<List<ModuleWithActionsDTO>> getAllModules() {
        return ResponseEntity.ok(permissionService.getAllModulesWithActions());
    }

    @GetMapping("/workers/{workerId}/permissions")
    public ResponseEntity<WorkerPermissionsDTO> getWorkerPermissions(
            @PathVariable Long workerId) {
        return ResponseEntity.ok(permissionService.getWorkerPermissions(workerId));
    }

    @PutMapping("/workers/{workerId}/permissions")
    public ResponseEntity<Map<String, Object>> savePermissions(
            @PathVariable Long workerId,
            @Valid @RequestBody SavePermissionsRequestDTO request) {

        int total = permissionService.savePermissions(workerId, request, null);

        Map<String, Object> body = new HashMap<>();
        body.put("message", "Permisos guardados correctamente");
        body.put("totalGranted", total);
        return ResponseEntity.ok(body);
    }

    @DeleteMapping("/workers/{workerId}/permissions")
    public ResponseEntity<Map<String, Object>> revokeAllPermissions(
            @PathVariable Long workerId) {

        permissionService.revokeAllPermissions(workerId);

        Map<String, Object> body = new HashMap<>();
        body.put("message", "Todos los permisos han sido revocados");
        return ResponseEntity.ok(body);
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleNotFound(EntityNotFoundException ex) {
        Map<String, String> body = new HashMap<>();
        body.put("error", ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, Object>> handleBadRequest(IllegalArgumentException ex) {
        Map<String, Object> body = new HashMap<>();
        Map<String, String> errors = new HashMap<>();
        errors.put("actionIds", ex.getMessage());
        body.put("errors", errors);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }
}
