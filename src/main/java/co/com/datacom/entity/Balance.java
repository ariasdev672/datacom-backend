package co.com.datacom.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;

import javax.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "nivel_generencial")
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@ToString
@Getter
@Setter
public class Balance extends Transversal implements Serializable {
    @ManyToOne
    @JoinColumn(name = "jac_id", referencedColumnName = "id")
    private Jac jac;
    @Column(name = "caja")
    private Double caja;
    @Column(name = "bancos")
    private Double bancos;
    @Column(name = "cuentas_x_cobrar")
    private Double cuentasXCobrar;
    @Column(name = "otros_activos_corrientes")
    private Double otrosActivosCorrientes;
    @Column(name = "muebles_enseres")
    private Double mueblesEnseres;
    @Column(name = "construciones")
    private Double construciones;
    @Column(name = "terrenos")
    private Double terrenos;
    @Column(name = "otros_activos_fijos")
    private Double otrosActivosFijos;
    @Column(name = "obligaciones_bancarias")
    private Double obligacionesBancarias;
    @Column(name = "obligaciones_tributarias")
    private Double obligacionesTributarias;
    @Column(name = "cuentas_x_pagar")
    private Double cuentasXPagar;

}
