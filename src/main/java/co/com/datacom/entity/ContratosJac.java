package co.com.datacom.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "contratos_jac")
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Getter
@Setter
public class ContratosJac  extends Transversal implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	//@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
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
