package co.com.datacom.infrastructure.drivenAdapter.jpa.supplyrequest.data;

import co.com.datacom.infrastructure.drivenAdapter.jpa.common.AuditField;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

@Entity
@lombok.EqualsAndHashCode(callSuper=true)
@Table(name = "supply_requests")
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class SupplyRequestData extends AuditField {

    @Column(name = "nombre_orden", length = 200)
    private String nombreOrden;

    @Column(name = "subdireccion", length = 200)
    private String subdireccion;

    @Column(name = "descripcion_necesidad", columnDefinition = "TEXT")
    private String descripcionNecesidad;

    @Column(name = "presupuesto_disponible", precision = 15, scale = 2)
    private BigDecimal presupuestoDisponible;

    @Column(name = "nivel_aprobacion", length = 100)
    private String nivelAprobacion; 

    @Column(name = "observaciones_productos", columnDefinition = "TEXT")
    private String observacionesProductos;

    @Column(name = "estado", length = 50)
    private String estado;

    @ElementCollection
    @CollectionTable(name = "supply_request_responsible", joinColumns = @JoinColumn(name = "supply_request_id"))
    @Column(name = "responsible_name")
    private List<String> encargados;

    @Column(name = "nota_devolucion", columnDefinition = "TEXT")
    private String notaDevolucion;

    @Column(name = "departamento", length = 200)
    private String departamento;

    @Column(name = "municipio", length = 200)
    private String municipio;

    @Column(name = "direccion", length = 300)
    private String direccion;

    @Column(name = "contacto", length = 200)
    private String contacto;

    @Column(name = "telefono", length = 50)
    private String telefono;

    @Column(name = "fecha_entrega", columnDefinition = "VARCHAR(50)")
    private String fechaEntrega;

    @Column(name = "requiere_flete")
    private Boolean requiereFlete;

    @Column(name = "garantias", columnDefinition = "TEXT")
    private String garantias;

    @Column(name = "departamento_id", length = 50)
    private String departamentoId;

    @Column(name = "departamento_nombre", length = 200)
    private String departamentoNombre;

    @Column(name = "area_nombre", length = 200)
    private String areaNombre;

    @OneToMany(mappedBy = "supplyRequestData", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private List<SupplyRequestProjectData> proyectos;

    @OneToMany(mappedBy = "supplyRequestData", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private List<SupplyRequestApproverData> aprobadores;

    @OneToMany(mappedBy = "supplyRequestData", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private List<SupplyRequestHistoryData> historial;

    // Manejo seguro bidireccional
    public void setProyectos(List<SupplyRequestProjectData> items) {
        if (items == null) {
            this.proyectos = new ArrayList<>();
        } else {
            if (this.proyectos == null) {
                this.proyectos = new ArrayList<>();
            } else {
                this.proyectos.clear();
            }
            items.forEach(this::addProyecto);
        }
    }
    private void addProyecto(SupplyRequestProjectData i) {
        this.proyectos.add(i);
        i.setSupplyRequestData(this);
    }
    
    public void setAprobadores(List<SupplyRequestApproverData> items) {
        if (items == null) {
            this.aprobadores = new ArrayList<>();
        } else {
            if (this.aprobadores == null) {
                this.aprobadores = new ArrayList<>();
            } else {
                this.aprobadores.clear();
            }
            items.forEach(this::addAprobador);
        }
    }
    private void addAprobador(SupplyRequestApproverData a) {
        this.aprobadores.add(a);
        a.setSupplyRequestData(this);
    }

    public void setHistorial(List<SupplyRequestHistoryData> items) {
        if (items == null) {
            this.historial = new ArrayList<>();
        } else {
            if (this.historial == null) {
                this.historial = new ArrayList<>();
            } else {
                this.historial.clear();
            }
            items.forEach(this::addHistoryRecord);
        }
    }

    private void addHistoryRecord(SupplyRequestHistoryData h) {
        this.historial.add(h);
        h.setSupplyRequestData(this);
        h.setSupplyRequestId(this.getId());
    }
}
