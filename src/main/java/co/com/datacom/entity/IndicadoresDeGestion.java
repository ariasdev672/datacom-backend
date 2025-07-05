package co.com.datacom.entity;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.io.Serializable;

@Entity
@Table(name = "indicadores_de_gestion")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class IndicadoresDeGestion extends Transversal implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Column(name = "categoria")
    private String categoria;

    @Column(name = "indice_de_desempeno_fiscal")
    private Double indiceDeDesempenoFiscal;
    
    @Column(name = "nivel_de_desempeno")
    private String nivelDeDesempeno;
    
    @Column(name = "indice_de_funcionamiento")
    private Double indiceDeFuncionamiento;
    
    @Column(name = "cumple_limite_de_ley")
    private Boolean cumpleLimiteDeley;
    
    @Column(name = "dependecia_de_transferencia")
    private Double dependenciaDetransferencia;
    
    @Column(name = "indice_de_gestion_y_transferencia")
    private Double indiceDeGestionYTransferencia;
    
    @Column(name = "indice_de_resultado")
    private Double indiceDeResultado;
    
    @Column(name = "medidor_desempeno_municipal")
    private Double medidorDesempenoMunicipal;
    
    @Column(name = "nivel_desempeno_municipal")
    private String nivelDesempenoMunicipal;
    
    @Column(name = "fuente", nullable = true, length = 255)
    private String fuente;
    
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @OneToOne
    @JoinColumn(name="encuesta_id", referencedColumnName = "id", nullable=true)
    private Encuesta encuesta;

}
