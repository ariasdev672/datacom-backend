package co.com.datacom.entity;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.io.Serializable;

@Entity
@Table(name = "territorio")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@SuperBuilder
public class Territorio extends Transversal implements Serializable {
	
	private static final long serialVersionUID = 1L;

    @Column(name = "plan_de_ordenamiento")
    private Boolean planDeOrdenamiento;
    
    @Column(name = "plan_de_gestion_ambiental")
    private Boolean planDeGestionAmbiental;
    
    @Column(name = "delimitacion_de_areas_protegidas")
    private Boolean delimitacionDeAreasProtegidas;
    
    @Column(name = "plan_de_ordenamiento_de_cuentas_hidricas")
    private Boolean planDeOrdenamientoDeCuentasHidricas;
    
    @Column(name = "zona_forestales_protectoras")
    private Boolean zonasForestalesProtectoras;
    
    @Column(name = "en_zona_de_parque_naturales")
    private Boolean enZonaDeParquesNaturales;
    
    @Column(name="nombre_parque")
    private String nombreParque;
    
    @Column(name = "catastro_actualizado")
    private Boolean catastroActualizado;
    
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @OneToOne
    @JoinColumn(name="encuesta_id", referencedColumnName = "id", nullable=true)
    private Encuesta encuesta;
}
