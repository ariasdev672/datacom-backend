package co.com.datacom.entity;


import lombok.*;
import lombok.experimental.SuperBuilder;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.io.Serializable;

@Entity
@Table(name = "medios_de_comunicacion")
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Getter
@Setter
@ToString
public class MediosDeComunicacion extends Transversal implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@OneToOne
    @JoinColumn(name = "tipo_medio_id", referencedColumnName = "id", nullable = false)
    private Parametro tipoMedio;

    @Column(name = "nombre")
    private String nombre;
    
    @Column(name = "contacto")
    private String contacto;
    
    @Column(name = "telefono")
    private String telefono;
    
    @Column(name = "alcance")
    private String alcance;
    
    @Column(name = "publico")
    private Boolean publico;
    
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @ManyToOne
    @JoinColumn(name = "encuesta_id")
    private Encuesta encuesta;

}
