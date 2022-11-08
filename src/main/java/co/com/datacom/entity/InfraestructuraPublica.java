package co.com.datacom.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;


@Entity
@Table(name = "infraestructura_publica")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class InfraestructuraPublica extends Transversal implements Serializable {
	
	private static final long serialVersionUID = 1L;

    @OneToOne
    @JoinColumn(name = "id_tipoInfraestructura", referencedColumnName = "id", nullable = false)
    private Parametro tipoInfraestructura;    
    
    @Column(name = "contacto")
    private String contacto;
    
    @Column(name = "telefono")
    private String telefono;
    
    @Column(name = "correo")
    private String correo;
    
    @Column(name = "direccion")
    private String direccion;
    
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @OneToOne
    @JoinColumn(name="encuesta_id", referencedColumnName = "id", nullable=true)
    private Encuesta encuesta;
}
