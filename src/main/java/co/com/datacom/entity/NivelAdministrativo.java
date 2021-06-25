package co.com.datacom.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;

import javax.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Table(name = "nivel_administrativo")
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@ToString
@Getter
@Setter
public class NivelAdministrativo extends Transversal implements Serializable {
    @ManyToOne
    @JoinColumn(name = "jac_id", referencedColumnName = "id")
    private Jac jac;
    @Column(name="estatutos_vigentes")
    private Boolean estatutosVigentes;
    @Column(name = "fecha_actualizacion_estatutos")
    private LocalDate fechaActualizacionEstatutos;
    @Column(name = "reglamento_interno")
    private Boolean reglamentoInterno;
    @Column(name="fecha_actualizacion_reglamento")
    private LocalDate fechaActualizacionReglamento;
    @Column(name="libro_actas")
    private Boolean libroActas;
    @Column(name = "fecha_ultimo_registro")
    private LocalDate fechaUltimoRegistro;
    @Column(name = "libros_afiliados")
    private Boolean librosAfiliados;
    @Column(name = "fecha_actualizacion_afiliados")
    private LocalDate fechaActualizacionAfiliados;
    @Column(name = "libro_registros_financieros")
    private Boolean libroRegistrosFinancieros;
    @Column(name = "registros_actualizados")
    private Boolean registrosActualizados;
    @Column(name = "inventario_actualizados")
    private Boolean inventarioActualizados;
    @Column(name = "caja_menor")
    private Boolean cajaMenor;
    @Column(name = "monto_aprobado")
    private Double montoAprobado;
    @Column(name = "cuenta_bancaria")
    private Boolean cuentaBancaria;
    @OneToOne
    @JoinColumn(name = "id_entidad_cuenta_bancaria", referencedColumnName= "id")
    private Parametro entidadCuentaBancaria;
    @Column(name = "resolucion_facturacion")
    private Boolean resolucionFacturacion;
    @Column(name = "rango_facturacion")
    private String rangoFacturacion;
    @Column(name = "factura_electronica")
    private Boolean facturaElectronica;
    @Column(name = "capital_trabajo")
    private Boolean capitalTrabajo;
    @Column(name = "monto_capital")
    private Double montoCapital;



}
