package co.com.datacom.infrastructure.drivenAdapter.jpa.supplyrequest.data;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "supply_request_projects")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SupplyRequestProjectData {

    @Id
    @Column(name = "id", length = 50)
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "supply_request_id", nullable = false)
    private SupplyRequestData supplyRequestData;

    @Column(name = "plan_abastecimiento_id", length = 50)
    private String planAbastecimientoId;

    @Column(name = "plan_abastecimiento", length = 200)
    private String planAbastecimiento;

    @Column(name = "item_id", length = 50)
    private String itemId;

    @Column(name = "item", length = 200)
    private String item;

    @Column(name = "porcentaje")
    private Double porcentaje;

    @Column(name = "presupuesto_disponible_rubro")
    private Double presupuestoDisponibleRubro;

    @Column(name = "presupuesto_asignado")
    private Double presupuestoAsignado;

    @OneToMany(mappedBy = "projectData", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private List<SupplyRequestProductData> productosServicios;

    public void setProductosServicios(List<SupplyRequestProductData> items) {
        if (items == null) {
            this.productosServicios = new ArrayList<>();
        } else {
            if (this.productosServicios == null) {
                this.productosServicios = new ArrayList<>();
            } else {
                this.productosServicios.clear();
            }
            items.forEach(this::addProductoInfo);
        }
    }

    private void addProductoInfo(SupplyRequestProductData pd) {
        this.productosServicios.add(pd);
        pd.setProjectData(this);
    }
}
