package co.com.datacom.dto.colaboradorasignacion;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class VisibilidadPermisosResponseDto {

    private String colaboradorId;
    private String usuarioId;
    private boolean visibilidadCrearPlanAbastecimiento;
    private boolean visibilidadSupplyPlanTable;
    private boolean visibilidadCrearRubros;
    private boolean visibilidadBudgetCategoriasList;
    private boolean visibilidadCrearRequisicionFormView;
    private boolean visibilidadRequisicionesListView;
}
