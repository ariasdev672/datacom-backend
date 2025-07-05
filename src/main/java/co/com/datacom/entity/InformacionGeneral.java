package co.com.datacom.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

@Table(name = "informacion_general")
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@ToString
public class InformacionGeneral extends Transversal implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @OneToOne
    @JoinColumn(name="encuesta_id", referencedColumnName = "id", nullable=true)
    private Encuesta encuesta;
    
    @ManyToOne
    @JoinColumn(name="id_municipio", nullable=true)
    private Municipio municipio;
    
    @ManyToOne
    @JoinColumn(name="comunidad_id", nullable=true)
    private Comunidad comunidad;
    
    @ManyToOne
    @JoinColumn(name="jac_id", nullable=true)
    private Jac jac;
    
    @ManyToOne
    @JoinColumn(name="area_id", nullable=true)
    private Parametro area; 
    
    @Column(name = "region")
    private String region;
    @Column(name = "extension")
    private String extension;
    @Column(name = "limite_norte")
    private String limiteNorte;
    @Column(name = "limite_sur")
    private String limiteSur;
    @Column(name = "limite_oriente")
    private String limiteOriente;
    @Column(name = "limite_occiendente")
    private String limiteOccidente;
    @Column(name = "composicion")
    private String composicion;
    @Column(name = "gentilicio")
    private String gentilicio;
    @Column(name = "altitud")
    private String altitud;
    
    @Column(name = "fecha_fundacion")
    private String fechaFundacion;
    
    @Column(name = "emblema", columnDefinition = "LONGTEXT default ''")
    private String emblema;
    
    @Column(name = "personaje_representativo")
    private String personajeRepresentativo;
    @Column(name = "poblacion_urbana")
    private double poblacionUrbana;
    @Column(name = "poblacion_rural")
    private Integer poblacionRural;
    @Column(name = "no_hombres")
    private Integer noHombres;
    @Column(name = "no_mujeres")
    private Integer noMujeres;
    @Column(name = "no_indigenas")
    private Integer noIndigenas;
    @Column(name = "no_afro")
    private Integer noAfro;
    @Column(name = "tasa_fecundidad")
    private String tasaFecundidad;
    @Column(name = "tasa_natalidad")
    private String tasaNatalidad;
    @Column(name = "densidad")
    private Integer densidad;
    @Column(name = "alcalde")
    private String alcalde;
    @Column(name = "partido_politico")
    private String partidoPolitico;
    @Column(name = "telefono_alcalde")
    private String telefonoAlcalde;
    @Column(name = "correo_alcalde")
    private String correoAlcalde;
    @Column(name = "direccion_alcaldia")
    private String direccionAlcaldia;
    @Column(name = "telefono")
    private String telefono;
    @Column(name = "horario_de_atencion")
    private String horarioDeAtencion;
    @Column(name = "correo")
    private String correo;
    @Column(name = "pagina_de_facebook")
    private String paginaDeFacebook;
    @Column(name = "pagina_web")
    private String paginaWeb;
    @Column(name = "numero_funcionarios")
    private String numeroFuncionarios;
    
    @Column(name = "porcentaje_elecciones", nullable = true, length = 5)
    private String porcentajeElecciones;
    
    @Column(name = "total_votos_alcalde", nullable = true, length = 15)
    private String totalVotosAlcalde;
    
    @Column(name = "porcentaje_votos", nullable = true, length = 5)
    private String porcentajeVotos;
    
    @Column(name = "producto_artesanal", columnDefinition = "LONGTEXT default ''")
    private String productoArtesanal;
    
    @Column(name = "riquesa_natural", columnDefinition = "LONGTEXT default ''")
    private String riquesaNatural;
    
    @Column(name = "expresion_cultural", columnDefinition = "LONGTEXT default ''")
    private String expresionCultural;
    
    @Column(name = "expresion_artistica", columnDefinition = "LONGTEXT default ''")
    private String expresionArtistica;
    
    @Column(name = "no_manzanas", nullable = true, length = 15)
    private String noManzanas;
    
    @Column(name = "distancia_tiempo", nullable = true, length = 45)
    private String distanciaTiempo;
    
    @Column(name = "distancia_km", nullable = true, length = 15)
    private String distanciaKm;
    
    @Column(name = "longitud_oleoducto", nullable = true, length = 150)
    private String longitudOleoducto;
    
    @Column(name = "nombre_inspector", nullable = true, length = 150)
    private String nombreInspector;
    
    @Column(name = "direccion_inspector", nullable = true, length = 150)
    private String direccionInspector;
    
    @Column(name = "telefono_inspector", nullable = true, length = 15)
    private String telefonoInspector;
    
    @Column(name = "promedio_personas_hogar", nullable = true, length = 15)
    private String promedio_personas_hogar;
    
    @Column(name = "tiene_comite_emergencia")
    private Boolean tieneComiteEmergencia;
    
    @Column(name = "direccion_vivienda")
    private String direccionVivienda;
    
    @Column(name = "fuente_info_general", nullable = true, length = 255)
    private String fuenteInfoGeneral;
    
    @Column(name = "fuente_demografia", nullable = true, length = 255)
    private String fuenteDemografia;
    
    @Column(name = "fuente_info_alcaldia", nullable = true, length = 255)
    private String fuenteInfoAlcaldia;
    
    @Column(name = "fuente_info_organizaciones", nullable = true, length = 255)
    private String fuenteInfoOrganizaciones;
    
    @Column(name = "fuente_info_infraestructura", nullable = true, length = 255)
    private String fuenteInfoInfraestructura;
    
    @Column(name = "fuente_info_plan_desarrollo", nullable = true, length = 255)
    private String fuenteInfoPlanDesarrollo;
    
    @Column(name = "fuente_info_finanzas", nullable = true, length = 255)
    private String fuenteInfoFinanzas;
    
    @Column(name = "fuente_info_indicadores", nullable = true, length = 255)
    private String fuenteInfoIndicadores;
    
    @Column(name = "fuente_info_participacion", nullable = true, length = 255)
    private String fuenteInfoParticipacion;
    
    @Column(name = "fuente_info_medios", nullable = true, length = 255)
    private String fuenteInfoMedios;
    

}
