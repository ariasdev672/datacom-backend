package co.com.datacom.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "vias_acceso")
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Getter
@Setter
public class ViasAcceso extends Transversal implements Serializable {
	
	private static final long serialVersionUID = 1L;

    @OneToOne
    @JoinColumn(name = "tipo_via_id", referencedColumnName = "id", nullable = false)
    private Parametro tipoVia;
    
    @Column(name = "transitable")
    private Boolean transitable;
    
    @Column(name = "estado_via", length=15)
    private String estadoVia;
    
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @ManyToOne
    @JoinColumn(name = "encuesta_id")
    private Encuesta encuesta;

}
