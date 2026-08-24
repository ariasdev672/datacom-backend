package co.com.datacom.dto.colaboradorpermiso;

import lombok.Data;

@Data
public class VisibilidadRequestDto {

    private boolean visibilidadCrearPlanAbastecimiento;
    private boolean visibilidadSupplyPlanTable;
    private boolean visibilidadCrearRubros;
    private boolean visibilidadBudgetCategoriasList;
    private boolean visibilidadCrearRequisicionFormView;
    private boolean visibilidadRequisicionesListView;
}
