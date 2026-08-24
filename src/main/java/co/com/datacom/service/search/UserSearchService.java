package co.com.datacom.service.search;

import co.com.datacom.dto.permissions.ActionDTO;
import co.com.datacom.dto.permissions.ModuleWithActionsDTO;
import co.com.datacom.dto.permissions.WorkerSummaryDTO;
import co.com.datacom.dto.search.UserSearchResponseDTO;
import co.com.datacom.entity.permissions.ModuleAction;
import co.com.datacom.entity.permissions.Worker;
import co.com.datacom.infrastructure.drivenAdapter.jpa.access.JPAUserAccessRepository;
import co.com.datacom.infrastructure.drivenAdapter.jpa.access.data.UserAccessData;
import co.com.datacom.infrastructure.drivenAdapter.jpa.aprobador.SistemaAprobadorJpaRepository;
import co.com.datacom.infrastructure.drivenAdapter.jpa.aprobador.data.SistemaAprobadorData;
import co.com.datacom.infrastructure.drivenAdapter.jpa.colaboradorasignacion.ColaboradorAsignacionJpaRepository;
import co.com.datacom.infrastructure.drivenAdapter.jpa.colaboradorasignacion.data.ColaboradorAsignacionData;
import co.com.datacom.infrastructure.drivenAdapter.jpa.colaboradorpermiso.ColaboradorPermisoJpaRepository;
import co.com.datacom.infrastructure.drivenAdapter.jpa.colaboradorpermiso.ColaboradorVisibilidadJpaRepository;
import co.com.datacom.infrastructure.drivenAdapter.jpa.colaboradorpermiso.data.ColaboradorPermisoAsignacionData;
import co.com.datacom.infrastructure.drivenAdapter.jpa.colaboradorpermiso.data.ColaboradorVisibilidadData;
import co.com.datacom.repository.permissions.ModuleActionRepository;
import co.com.datacom.repository.permissions.ModuleRepository;
import co.com.datacom.repository.permissions.WorkerPermissionRepository;
import co.com.datacom.repository.permissions.WorkerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserSearchService {

    private final JPAUserAccessRepository userAccessRepository;
    private final WorkerRepository workerRepository;
    private final ModuleRepository moduleRepository;
    private final ModuleActionRepository moduleActionRepository;
    private final WorkerPermissionRepository workerPermissionRepository;
    private final ColaboradorPermisoJpaRepository permisoJpaRepository;
    private final ColaboradorVisibilidadJpaRepository visibilidadJpaRepository;
    private final ColaboradorAsignacionJpaRepository asignacionJpaRepository;
    private final SistemaAprobadorJpaRepository aprobadorJpaRepository;

    @Transactional(readOnly = true)
    public UserSearchResponseDTO searchByUsername(String username) {
        if (username == null || username.isBlank()) {
            return UserSearchResponseDTO.builder()
                    .username(username)
                    .workers(Collections.emptyList())
                    .modules(getAllModules())
                    .workerPermissions(Collections.emptyList())
                    .colaboradorPermisoAsignacion(Collections.emptyList())
                    .colaboradorAsignacionArea(Collections.emptyList())
                    .build();
        }

        String trimmed = username.trim();

        Optional<UserAccessData> accessOpt = userAccessRepository.findByUsername(trimmed);
        String collaboratorId = accessOpt.map(UserAccessData::getCollaboratorId).orElse(null);

        List<Worker> workers = workerRepository.searchByNameOrCode(trimmed);
        List<WorkerSummaryDTO> workerDTOs = workers.stream()
                .map(this::toWorkerSummary)
                .collect(Collectors.toList());

        List<UserSearchResponseDTO.WorkerPermissionDTO> permissions = Collections.emptyList();
        if (!workers.isEmpty()) {
            permissions = workers.stream()
                    .map(Worker::getId)
                    .map(this::getPermissionsForWorker)
                    .flatMap(List::stream)
                    .collect(Collectors.toList());
        }

        List<UserSearchResponseDTO.PermisoAsignacionDTO> asignaciones = Collections.emptyList();
        UserSearchResponseDTO.ColaboradorVisibilidadDTO visibilidad = null;
        List<UserSearchResponseDTO.AsignacionAreaDTO> areas = Collections.emptyList();
        UserSearchResponseDTO.SistemaAprobadorDTO aprobador = null;

        if (collaboratorId != null) {
            asignaciones = findPermisoAsignacion(collaboratorId);
            visibilidad = findVisibilidad(collaboratorId);
            areas = findAsignacionArea(collaboratorId);
            aprobador = findSistemaAprobador(collaboratorId);
        }

        return UserSearchResponseDTO.builder()
                .username(trimmed)
                .collaboratorId(collaboratorId)
                .workers(workerDTOs)
                .modules(getAllModules())
                .workerPermissions(permissions)
                .colaboradorPermisoAsignacion(asignaciones)
                .colaboradorVisibilidad(visibilidad)
                .colaboradorAsignacionArea(areas)
                .sistemaAprobador(aprobador)
                .build();
    }

    private List<UserSearchResponseDTO.WorkerPermissionDTO> getPermissionsForWorker(Long workerId) {
        Optional<Worker> workerOpt = workerRepository.findById(workerId);
        if (workerOpt.isEmpty()) return Collections.emptyList();
        Worker worker = workerOpt.get();
        List<Long> grantedActionIds = workerPermissionRepository.findGrantedActionIdsByWorkerId(workerId);
        if (grantedActionIds == null || grantedActionIds.isEmpty()) return Collections.emptyList();

        List<ModuleAction> actions = moduleActionRepository.findAllByIdIn(grantedActionIds);
        return actions.stream()
                .map(action -> UserSearchResponseDTO.WorkerPermissionDTO.builder()
                        .workerId(worker.getId())
                        .workerName(worker.getFullName())
                        .moduleId(action.getModule().getId())
                        .moduleName(action.getModule().getName())
                        .actionId(action.getId())
                        .actionCode(action.getCode())
                        .actionLabel(action.getLabel())
                        .build())
                .collect(Collectors.toList());
    }

    private List<ModuleWithActionsDTO> getAllModules() {
        List<co.com.datacom.entity.permissions.Module> modules = moduleRepository.findAllByActiveTrueOrderByDisplayOrderAsc();
        return modules.stream()
                .map(this::toModuleWithActions)
                .collect(Collectors.toList());
    }

    private List<UserSearchResponseDTO.PermisoAsignacionDTO> findPermisoAsignacion(String collaboratorId) {
        return permisoJpaRepository.findByColaboradorId(collaboratorId).stream()
                .map(this::toPermisoAsignacion)
                .collect(Collectors.toList());
    }

    private UserSearchResponseDTO.ColaboradorVisibilidadDTO findVisibilidad(String collaboratorId) {
        return visibilidadJpaRepository.findByColaboradorId(collaboratorId)
                .map(this::toVisibilidad)
                .orElse(null);
    }

    private List<UserSearchResponseDTO.AsignacionAreaDTO> findAsignacionArea(String collaboratorId) {
        return asignacionJpaRepository.findByColaboradorId(collaboratorId).stream()
                .map(this::toAsignacionArea)
                .collect(Collectors.toList());
    }

    private UserSearchResponseDTO.SistemaAprobadorDTO findSistemaAprobador(String collaboratorId) {
        return aprobadorJpaRepository.findByCollaboratorId(collaboratorId)
                .map(this::toSistemaAprobador)
                .orElse(null);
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

    private ModuleWithActionsDTO toModuleWithActions(co.com.datacom.entity.permissions.Module m) {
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

    private UserSearchResponseDTO.PermisoAsignacionDTO toPermisoAsignacion(ColaboradorPermisoAsignacionData d) {
        return UserSearchResponseDTO.PermisoAsignacionDTO.builder()
                .id(d.getId())
                .colaboradorId(d.getColaboradorId())
                .departamentoId(d.getDepartamentoId())
                .permisoCompras(d.isPermisoCompras())
                .permisoAprobaciones(d.isPermisoAprobaciones())
                .permisoCreacionUsuarios(d.isPermisoCreacionUsuarios())
                .permisoEliminacionUsuarios(d.isPermisoEliminacionUsuarios())
                .permisoEliminacionCompras(d.isPermisoEliminacionCompras())
                .permisoEliminacionSolicitudes(d.isPermisoEliminacionSolicitudes())
                .build();
    }

    private UserSearchResponseDTO.ColaboradorVisibilidadDTO toVisibilidad(ColaboradorVisibilidadData d) {
        return UserSearchResponseDTO.ColaboradorVisibilidadDTO.builder()
                .colaboradorId(d.getColaboradorId())
                .visibilidadCrearPlanAbastecimiento(d.isVisibilidadCrearPlanAbastecimiento())
                .visibilidadSupplyPlanTable(d.isVisibilidadSupplyPlanTable())
                .visibilidadCrearRubros(d.isVisibilidadCrearRubros())
                .visibilidadBudgetCategoriasList(d.isVisibilidadBudgetCategoriasList())
                .visibilidadCrearRequisicionFormView(d.isVisibilidadCrearRequisicionFormView())
                .visibilidadRequisicionesListView(d.isVisibilidadRequisicionesListView())
                .build();
    }

    private UserSearchResponseDTO.AsignacionAreaDTO toAsignacionArea(ColaboradorAsignacionData d) {
        return UserSearchResponseDTO.AsignacionAreaDTO.builder()
                .id(d.getId())
                .colaboradorId(d.getColaboradorId())
                .departamentoId(d.getDepartamentoId())
                .build();
    }

    private UserSearchResponseDTO.SistemaAprobadorDTO toSistemaAprobador(SistemaAprobadorData d) {
        return UserSearchResponseDTO.SistemaAprobadorDTO.builder()
                .id(d.getId())
                .collaboratorId(d.getCollaboratorId())
                .puedeCrear(d.isPuedeCrear())
                .puedeActualizar(d.isPuedeActualizar())
                .puedeEliminar(d.isPuedeEliminar())
                .build();
    }
}
