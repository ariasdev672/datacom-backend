package co.com.datacom.entity;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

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
    
    @OneToOne
    @JoinColumn(name = "plan_de_ordenamiento_file_id", referencedColumnName = "id", nullable = true)
    private DocumentoAdjunto planDeOrdenamientoFile;
    
    @Column(name = "plan_de_gestion_ambiental")
    private Boolean planDeGestionAmbiental;
        
    @OneToOne
    @JoinColumn(name = "plan_de_gestion_ambiental_file_id", referencedColumnName = "id", nullable = true)
    private DocumentoAdjunto planDeGestionAmbientalFile;
    
    @Column(name = "delimitacion_de_areas_protegidas")
    private Boolean delimitacionDeAreasProtegidas;
    
    @OneToOne
    @JoinColumn(name = "delimitacion_de_areas_protegidas_file_id", referencedColumnName = "id", nullable = true)
    private DocumentoAdjunto delimitacionDeAreasProtegidasFile;
    
    @Column(name = "plan_de_ordenamiento_de_cuentas_hidricas")
    private Boolean planDeOrdenamientoDeCuentasHidricas;
    
    @OneToOne
    @JoinColumn(name = "plan_de_ordenamiento_de_cuentas_hidricas_file_id", referencedColumnName = "id", nullable = true)
    private DocumentoAdjunto planDeOrdenamientoDeCuentasHidricasFile;
    
    @Column(name = "zona_forestales_protectoras")
    private Boolean zonasForestalesProtectoras;
    
    @OneToOne
    @JoinColumn(name = "zona_forestales_protectoras_file_id", referencedColumnName = "id", nullable = true)
    private DocumentoAdjunto zonasForestalesProtectorasFile;
    
    @Column(name = "en_zona_de_parque_naturales")
    private Boolean enZonaDeParquesNaturales;
    
    @Column(name="nombre_parque")
    private String nombreParque;
    
    @Column(name = "catastro_actualizado")
    private Boolean catastroActualizado;
    
    @OneToOne
    @JoinColumn(name = "catastro_actualizado_file_id", referencedColumnName = "id", nullable = true)
    private DocumentoAdjunto catastroActualizadoFile;
    
    @Column(name = "fuente", nullable = true, length = 255)
    private String fuente;
    
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @OneToOne
    @JoinColumn(name="encuesta_id", referencedColumnName = "id", nullable=true)
    private Encuesta encuesta;
}
