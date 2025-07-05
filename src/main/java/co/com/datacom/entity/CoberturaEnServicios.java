package co.com.datacom.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;

import jakarta.persistence.*;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.io.Serializable;

@Entity
@Table(name = "cobertura_en_servicios")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@ToString
public class CoberturaEnServicios extends  Transversal implements Serializable {
	
	@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @OneToOne
    @JoinColumn(name="encuesta_id", referencedColumnName = "id", nullable=true)
    private Encuesta encuesta;
	
    @Column(name = "ano")
    private String ano;
    
    @Column(name = "cobertura_eneria_electrica")
    private Double coberturaEnergiaElectrica;
    @Column(name = "energia_electrica_urbana")
    private Double energiaElectricaUrbana;
    @Column(name = "energia_electrica_rural")
    private Double energiaElectricaRural;
    
    @Column(name = "cobertura_acueducto")
    private Double coberturaAcueducto;
    @Column(name = "acueducto_rural")
    private Double acueductoRural;
    @Column(name = "acueducto_urbana")
    private Double acueductoUrbano;
    
    @Column(name = "cobertura_alcantarillado")
    private Double coberturaAlcantarillado;
    @Column(name = "alcantarillado_urbana")
    private Double alcantarilladoUrbana;
    @Column(name = "alcantarillado_rural")
    private Double alcantarilladoRural;
    
    @Column(name = "cobertura_gas_natural")
    private Double coberturaGasNatural;
    @Column(name = "gas_natural_urbana")
    private Double gasNaturalUrbana;
    @Column(name = "gas_natural_rural")
    private Double gasNaturalRural;
    
    @Column(name = "internet_electrica")
    private Double coberturaInternet;
    @Column(name = "internet_urbana")
    private Double internetUrbana;
    @Column(name = "internet_rural")
    private Double internetRural;
    
    @Column(name = "fuente", nullable = true, length = 255)
    private String fuente;
    
}
