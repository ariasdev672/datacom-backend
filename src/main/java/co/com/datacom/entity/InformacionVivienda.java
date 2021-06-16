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
import lombok.ToString;
import lombok.experimental.SuperBuilder;

@Table(name = "informacion_vivienda")
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@ToString
public class InformacionVivienda extends Transversal implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @OneToOne
    @JoinColumn(name="encuesta_id", referencedColumnName = "id", nullable=true)
    private Encuesta encuesta;
	
	@OneToOne
    @JoinColumn(name = "tenencia_id", referencedColumnName = "id", nullable = true)
    private Parametro tenencia;
	
	@Column(name = "no_habitaciones")
    private Integer noHabitaciones;
	
	@OneToOne
    @JoinColumn(name = "material_paredes_id", referencedColumnName = "id", nullable = true)
    private Parametro materialParedes;
	
    @Column(name = "estado_paredes")
    private Integer estadoParedes;
    
    @OneToOne
    @JoinColumn(name = "material_piso_id", referencedColumnName = "id", nullable = true)
    private Parametro materialPiso;
    
    @Column(name = "estado_piso")
    private Integer estadoPiso;
    
    @OneToOne
    @JoinColumn(name = "material_techo_id", referencedColumnName = "id", nullable = true)
    private Parametro materialTecho;
    
    @Column(name = "estado_techos")
    private Integer estadoTecho;
    
    @Column(name = "calidad_agua")
    private Integer calidadAgua;
    
    @OneToOne
    @JoinColumn(name = "frecuencia_servicio_id", referencedColumnName = "id", nullable = true)
    private Parametro frecuenciaServicioAcueducto;
    
    @OneToOne
    @JoinColumn(name = "excretas_id", referencedColumnName = "id", nullable = true)
    private Parametro excretas;
    
    @OneToOne
    @JoinColumn(name = "residuos_id", referencedColumnName = "id", nullable = true)
    private Parametro residuos;
    
    @OneToOne
    @JoinColumn(name = "capacidad_almacenamiento_agua_id", referencedColumnName = "id", nullable = true)
    private Parametro capacidadAlmacenamientoAgua;
    
    @Column(name = "no_personas")
    private Integer noPersonas;
    
    @Column(name = "no_familias")
    private Integer noFamilias;

}
