package co.com.datacom.dto.colaboradorasignacion;

import lombok.Data;

@Data
public class VisibilidadPermisosRequestDto {

    private String colaboradorId;
    private String usuarioId;

    private boolean visibilidadCrearPlanAbastecimiento;
    private boolean visibilidadSupplyPlanTable;
    private boolean visibilidadCrearRubros;
    private boolean visibilidadBudgetCategoriasList;
    private boolean visibilidadCrearRequisicionFormView;
    private boolean visibilidadRequisicionesListView;
}
