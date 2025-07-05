package co.com.datacom.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "calidad_de_vida")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@ToString
public class CalidadDeVida extends Transversal implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
    @Column(name = "ano")
    private String ano;
    @Column(name = "ipm_urbana")
    private Double ipmUrbana;
    @Column(name = "ipm_rural")
    private Double ipmRural;
    @Column(name = "ipm_total")
    private Double ipmTotal;
    @Column(name = "nbi_urbano")
    private Double nbi_urbano;
    @Column(name = "nbi_rural")
    private Double nbi_rural;
    @Column(name = "pcm")
    private Double pcm;
    @Column(name = "pcm_urbano")
    private Double pcmUrbano;
    @Column(name = "pcmRural")
    private Double pcmRural;
    
    @Column(name = "no_personas_subsidiado")
    private Double noPersonasSubsidiado;
    
    @Column(name = "no_personas_contributivo")
    private Double noPersonasContributivo;
    
    @Column(name = "fuente", nullable = true, length = 255)
    private String fuente;
    
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @OneToOne
    @JoinColumn(name="encuesta_id", referencedColumnName = "id", nullable=true)
    private Encuesta encuesta;


}
