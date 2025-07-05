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
    
    @Column(name = "servicio_energia", columnDefinition = "boolean default false")
    private Boolean servicioEnergia;
    
    @Column(name = "servicio_gas", columnDefinition = "boolean default false")
    private Boolean servicioGas;
    
    @Column(name = "servicio_acueducto", columnDefinition = "boolean default false")
    private Boolean servicioAcueducto;
    
    @Column(name = "servicio_internet", columnDefinition = "boolean default false")
    private Boolean servicioInternet;
    
    @Column(name = "servicio_television", columnDefinition = "boolean default false")
    private Boolean servicioTelevision;
    
    @Column(name = "servicio_telefonia", columnDefinition = "boolean default false")
    private Boolean servicioTelefonia;
    
    @Column(name = "servicio_whatsapp", columnDefinition = "boolean default false")
    private Boolean servicioWhatsapp;
    
    @Column(name = "pozo_profundo", columnDefinition = "boolean default false")
    private Boolean pozoProfundo;
    
    @Column(name = "quebradas", columnDefinition = "boolean default false")
    private Boolean quebradas;
    
    @Column(name = "rios", columnDefinition = "boolean default false")
    private Boolean rios;
    
    @Column(name = "represa", columnDefinition = "boolean default false")
    private Boolean represa;
    
    @Column(name = "agua_lluvia", columnDefinition = "boolean default false")
    private Boolean aguaLluvia;
    
    @Column(name = "riesgo_inundacion", columnDefinition = "boolean default false")
    private Boolean riesgoInundacion;
    
    @Column(name = "riesgo_avalancha", columnDefinition = "boolean default false")
    private Boolean riesgoAvalancha;
    
    @Column(name = "riesgo_deslizamiento", columnDefinition = "boolean default false")
    private Boolean riesgoDeslizamiento;
    
    @Column(name = "riesgo_vendaval", columnDefinition = "boolean default false")
    private Boolean riesgoVendaval;
    
    @Column(name = "riesgo_electrico", columnDefinition = "boolean default false")
    private Boolean riesgoElectrico;
    
    @Column(name = "riesgo_incendio", columnDefinition = "boolean default false")
    private Boolean riesgoIncendio;
    
    @Column(name = "riesgo_ductos", columnDefinition = "boolean default false")
    private Boolean riesgoDuctos;
    
    @Column(name = "no_personas")
    private Integer noPersonas;
    
    @Column(name = "no_familias")
    private Integer noFamilias;
    
    /**Datos de la persona que brinda la información*/
    
    @Column(name = "nombre", nullable = true, length = 100)
    private String nombre;
    
    @Column(name = "primer_apellido", nullable = true, length = 50)
    private String primerApellido;
    
    @Column(name = "segundo_apellido", nullable = true, length = 50)
    private String segundoApellido;
    
    @Column(name = "telefono", nullable = true, length = 15)
    private String telefono;
    
    @Column(name = "email", nullable = true)
    private String email;

}
