package co.com.datacom.infrastructure.drivenAdapter.jpa.requisicion.data;

import co.com.datacom.infrastructure.drivenAdapter.jpa.common.AuditField;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@lombok.EqualsAndHashCode(callSuper=true)
@Table(name = "requisiciones")
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class RequisicionData extends AuditField {


    @Column(name = "proyecto", length = 200, nullable = false)
    private String proyecto;

    @Column(name = "linea_accion", length = 200, nullable = false)
    private String lineaAccion;

    @Column(name = "mandato", length = 200)
    private String mandato;

    @Column(name = "municipio", length = 100, nullable = false)
    private String municipio;

    @Column(name = "fecha_solicitud", nullable = false)
    private LocalDate fechaSolicitud;

    @Column(name = "lugar_entrega", length = 200, nullable = false)
    private String lugarEntrega;

    @Column(name = "fecha_entrega", nullable = false)
    private LocalDate fechaEntrega;

    @Column(name = "solicitante", length = 150, nullable = false)
    private String solicitante;

    @Column(name = "justificacion", columnDefinition = "TEXT", nullable = false)
    private String justificacion;

    @Column(name = "recomendaciones", columnDefinition = "TEXT")
    private String recomendaciones;

    @Column(name = "status", length = 50, nullable = false)
    private String status;

    @Column(name = "codigo", length = 50)
    private String codigo;

    @Override
    @jakarta.persistence.PrePersist
    public void prePersist() {
        super.prePersist();
        if (this.codigo == null) {
            this.codigo = "REQ-" + java.util.UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        }
    }

    @OneToMany(mappedBy = "requisicionData", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private List<RequisicionItemData> items;

    // Manejo seguro bidireccional
    public void setItems(List<RequisicionItemData> newItems) {
        if (newItems == null) {
            this.items = new ArrayList<>();
        } else {
            if (this.items == null) {
                this.items = new ArrayList<>();
            } else {
                this.items.clear();
            }
            newItems.forEach(this::addItem);
        }
    }
    
    private void addItem(RequisicionItemData item) {
        this.items.add(item);
        item.setRequisicionData(this);
    }
}
