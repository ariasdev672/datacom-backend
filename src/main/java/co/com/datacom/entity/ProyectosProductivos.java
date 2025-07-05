package co.com.datacom.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import jakarta.persistence.*;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.io.Serializable;

@Entity
@Table(name = "proyectos_productivos")
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Getter
@Setter
public class ProyectosProductivos  extends Transversal implements Serializable {
	
private static final long serialVersionUID = 1L;
	
	//@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @ManyToOne
    @JoinColumn(name = "jac_id", referencedColumnName = "id")
    private Jac jac;

    @Column(name = "descripcion")
    private String descripcion;

    @OneToOne
    @JoinColumn(name = "linea_id", referencedColumnName = "id")
    private Parametro linea;

    @Column(name = "avaluo")
    private Double avaluo;

}
