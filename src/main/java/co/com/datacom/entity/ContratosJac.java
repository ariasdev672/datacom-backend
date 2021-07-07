package co.com.datacom.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;

@Entity
@Table(name = "contratos_jac")
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Getter
@Setter
public class ContratosJac  extends Transversal implements Serializable {
    @ManyToOne
    @JoinColumn(name = "jac_id", referencedColumnName = "id")
    private Jac jac;
    
    @OneToOne
    @JoinColumn(name = "tipo_contrato_id", referencedColumnName = "id")
    private Parametro tipoContrato;
    
    @Column(name = "descripcion")
    private String descripcion;
    @Column(name = "fecha_ejecucion")
    private String fechaEjecucion;
    @Column(name = "valor")
    private Double valor;
    @Column(name = "entidad")
    private String entidad;
    @Column(name = "monto_excedente")
    private Double montoExcedente;
    @Column(name = "monto_inversion")
    private Double montoInversion;


}
