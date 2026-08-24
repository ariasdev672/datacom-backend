package co.com.datacom.dto.search;

import co.com.datacom.dto.permissions.WorkerSummaryDTO;
import co.com.datacom.dto.permissions.ModuleWithActionsDTO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserSearchResponseDTO {
    private String username;
    private String collaboratorId;

    private List<WorkerSummaryDTO> workers;
    private List<ModuleWithActionsDTO> modules;
    private List<WorkerPermissionDTO> workerPermissions;

    private List<PermisoAsignacionDTO> colaboradorPermisoAsignacion;
    private ColaboradorVisibilidadDTO colaboradorVisibilidad;
    private List<AsignacionAreaDTO> colaboradorAsignacionArea;
    private SistemaAprobadorDTO sistemaAprobador;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class WorkerPermissionDTO {
        private Long workerId;
        private String workerName;
        private Long moduleId;
        private String moduleName;
        private Long actionId;
        private String actionCode;
        private String actionLabel;
        private LocalDateTime grantedAt;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class PermisoAsignacionDTO {
        private Long id;
        private String colaboradorId;
        private Long departamentoId;
        private boolean permisoCompras;
        private boolean permisoAprobaciones;
        private boolean permisoCreacionUsuarios;
        private boolean permisoEliminacionUsuarios;
        private boolean permisoEliminacionCompras;
        private boolean permisoEliminacionSolicitudes;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ColaboradorVisibilidadDTO {
        private String colaboradorId;
        private boolean visibilidadCrearPlanAbastecimiento;
        private boolean visibilidadSupplyPlanTable;
        private boolean visibilidadCrearRubros;
        private boolean visibilidadBudgetCategoriasList;
        private boolean visibilidadCrearRequisicionFormView;
        private boolean visibilidadRequisicionesListView;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AsignacionAreaDTO {
        private Long id;
        private String colaboradorId;
        private Long departamentoId;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SistemaAprobadorDTO {
        private Long id;
        private String collaboratorId;
        private boolean puedeCrear;
        private boolean puedeActualizar;
        private boolean puedeEliminar;
    }
}
