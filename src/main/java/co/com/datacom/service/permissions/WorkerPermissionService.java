package co.com.datacom.service.permissions;

import co.com.datacom.dto.permissions.ActionDTO;
import co.com.datacom.dto.permissions.ModuleWithActionsDTO;
import co.com.datacom.dto.permissions.SavePermissionsRequestDTO;
import co.com.datacom.dto.permissions.WorkerPermissionsDTO;
import co.com.datacom.dto.permissions.WorkerSummaryDTO;
import co.com.datacom.entity.permissions.Module;
import co.com.datacom.entity.permissions.ModuleAction;
import co.com.datacom.entity.permissions.Worker;
import co.com.datacom.entity.permissions.WorkerPermission;
import co.com.datacom.repository.permissions.ModuleActionRepository;
import co.com.datacom.repository.permissions.ModuleRepository;
import co.com.datacom.repository.permissions.WorkerPermissionRepository;
import co.com.datacom.repository.permissions.WorkerRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class WorkerPermissionService {

    private final WorkerRepository workerRepository;
    private final ModuleRepository moduleRepository;
    private final ModuleActionRepository moduleActionRepository;
    private final WorkerPermissionRepository workerPermissionRepository;

    @Transactional(readOnly = true)
    public List<WorkerSummaryDTO> searchWorkers(String term) {
        List<Worker> workers;
        if (term == null || term.trim().isEmpty()) {
            workers = workerRepository.findByFullNameContainingIgnoreCaseAndActiveTrue("");
        } else {
            workers = workerRepository.searchByNameOrCode(term.trim());
        }
        return workers.stream()
                .map(this::toWorkerSummary)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<ModuleWithActionsDTO> getAllModulesWithActions() {
        List<Module> modules = moduleRepository.findAllByActiveTrueOrderByDisplayOrderAsc();
        return modules.stream()
                .map(this::toModuleWithActions)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public WorkerPermissionsDTO getWorkerPermissions(Long workerId) {
        Worker worker = workerRepository.findById(workerId)
                .orElseThrow(() -> new EntityNotFoundException("Trabajador no encontrado"));

        List<Long> grantedActionIds = workerPermissionRepository.findGrantedActionIdsByWorkerId(workerId);

        return WorkerPermissionsDTO.builder()
                .workerId(worker.getId())
                .workerName(worker.getFullName())
                .grantedActionIds(grantedActionIds != null ? grantedActionIds : Collections.emptyList())
                .build();
    }

    @Transactional
    public int savePermissions(Long workerId, SavePermissionsRequestDTO request, Long grantedById) {
        Worker worker = workerRepository.findById(workerId)
                .orElseThrow(() -> new EntityNotFoundException("Trabajador no encontrado"));

        Worker grantedBy = null;
        if (grantedById != null) {
            grantedBy = workerRepository.findById(grantedById).orElse(null);
        }

        // a) Eliminar todos los permisos actuales del trabajador
        workerPermissionRepository.deleteAllByWorkerId(workerId);
        workerPermissionRepository.flush();

        List<Long> actionIds = request.getActionIds() != null
                ? request.getActionIds()
                : Collections.emptyList();

        if (actionIds.isEmpty()) {
            return 0;
        }

        // b) Cargar las acciones solicitadas y validar que existan
        List<ModuleAction> actions = moduleActionRepository.findAllByIdIn(actionIds);
        if (actions.size() != actionIds.size()) {
            throw new IllegalArgumentException("Una o más acciones solicitadas no existen");
        }

        // c) Construir e insertar los nuevos permisos
        List<WorkerPermission> permissions = new ArrayList<>();
        for (ModuleAction action : actions) {
            permissions.add(WorkerPermission.builder()
                    .worker(worker)
                    .module(action.getModule())
                    .action(action)
                    .grantedBy(grantedBy)
                    .build());
        }
        workerPermissionRepository.saveAll(permissions);
        return permissions.size();
    }

    @Transactional
    public void revokeAllPermissions(Long workerId) {
        if (!workerRepository.existsById(workerId)) {
            throw new EntityNotFoundException("Trabajador no encontrado");
        }
        workerPermissionRepository.deleteAllByWorkerId(workerId);
    }

    private WorkerSummaryDTO toWorkerSummary(Worker w) {
        return WorkerSummaryDTO.builder()
                .id(w.getId())
                .code(w.getCode())
                .fullName(w.getFullName())
                .email(w.getEmail())
                .position(w.getPosition())
                .department(w.getDepartment())
                .active(w.getActive())
                .build();
    }

    private ModuleWithActionsDTO toModuleWithActions(Module m) {
        List<ModuleAction> actions = moduleActionRepository
                .findAllByModule_IdOrderByDisplayOrderAsc(m.getId());

        List<ActionDTO> actionDtos = actions.stream()
                .map(a -> ActionDTO.builder()
                        .id(a.getId())
                        .code(a.getCode())
                        .label(a.getLabel())
                        .build())
                .collect(Collectors.toList());

        return ModuleWithActionsDTO.builder()
                .id(m.getId())
                .code(m.getCode())
                .name(m.getName())
                .description(m.getDescription())
                .icon(m.getIcon())
                .displayOrder(m.getDisplayOrder())
                .actions(actionDtos)
                .build();
    }
}
