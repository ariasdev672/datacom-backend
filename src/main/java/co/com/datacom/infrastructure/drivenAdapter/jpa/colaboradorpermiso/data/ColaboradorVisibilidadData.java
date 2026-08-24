package co.com.datacom.infrastructure.drivenAdapter.jpa.colaboradorpermiso.data;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "colaborador_visibilidad")
public class ColaboradorVisibilidadData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "colaborador_id", length = 36)
    private String colaboradorId;

    @Column(name = "usuario_id", length = 36)
    private String usuarioId;

    @Column(name = "visibilidad_crear_plan_abastecimiento", nullable = false)
    private boolean visibilidadCrearPlanAbastecimiento;

    @Column(name = "visibilidad_supply_plan_table", nullable = false)
    private boolean visibilidadSupplyPlanTable;

    @Column(name = "visibilidad_crear_rubros", nullable = false)
    private boolean visibilidadCrearRubros;

    @Column(name = "visibilidad_budget_categorias_list", nullable = false)
    private boolean visibilidadBudgetCategoriasList;

    @Column(name = "visibilidad_crear_requisicion_form_view", nullable = false)
    private boolean visibilidadCrearRequisicionFormView;

    @Column(name = "visibilidad_requisiciones_list_view", nullable = false)
    private boolean visibilidadRequisicionesListView;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    void onCreate() {
        LocalDateTime now = LocalDateTime.now();
        this.createdAt = now;
        this.updatedAt = now;
    }
}
