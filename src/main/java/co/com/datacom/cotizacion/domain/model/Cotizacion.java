package co.com.datacom.cotizacion.domain.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "cotizaciones")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Cotizacion {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID idCotizacion;

    @Column(unique = true, nullable = false)
    private String codigo;

    private String titulo;

    private LocalDate fechaCotizacion;

    @Enumerated(EnumType.STRING)
    private CotizacionStatus status;

    @Enumerated(EnumType.STRING)
    private FormaPago formaPago;

    private Integer plazoDias;

    private String descripcionPago;

    @Column(columnDefinition = "TEXT")
    private String observaciones;

    private UUID proveedorGanadorId;

    @OneToMany(mappedBy = "cotizacion", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Proveedor> proveedores = new ArrayList<>();

    @OneToMany(mappedBy = "cotizacion", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<ItemCotizacion> items = new ArrayList<>();

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        if (status == null) status = CotizacionStatus.BORRADOR;
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
