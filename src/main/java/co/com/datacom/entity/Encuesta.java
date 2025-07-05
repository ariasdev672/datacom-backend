package co.com.datacom.entity;

import java.io.Serializable;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "encuestas")
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Getter
@Setter
@ToString
public class Encuesta extends Transversal implements Serializable  {
	
	private static final long serialVersionUID = 1L;	
    
    @ManyToOne
    @JoinColumn(name="tipo_encuesta_id", nullable=false)
    private TipoEncuesta tipoEncuesta;
    
    @ManyToOne
    @JoinColumn(name="tipo_estudio_id", nullable=false)
    private Parametro tipoEstudio;
    
    @OneToOne(mappedBy = "encuesta")
    private InformacionGeneral informacionGeneral;
    
    @OneToOne(mappedBy = "encuesta")
    private PoblacionPorRangoDeEdad poblacionPorRangoDeEdads;
    
    @OneToOne(mappedBy = "encuesta")
    private CalidadDeVida calidadVida;
    
    @OneToOne(mappedBy = "encuesta")
    private CoberturaEnServicios coberturaEnServicios;
    
    @OneToOne(mappedBy = "encuesta")
    private Educacion educacion;
    
    @OneToOne(mappedBy = "encuesta")
    private Vivienda vivienda;
    
    @OneToOne(mappedBy = "encuesta")
    private Seguridad seguridad;
    
    @OneToOne(mappedBy = "encuesta")
    private IndicadoresDeGestion indicadores;
    
    @OneToOne(mappedBy = "encuesta")
    private Territorio territorio;
    
    @OneToOne(mappedBy = "encuesta", cascade = CascadeType.ALL)
    private InformacionVivienda infoVivienda;
    
    @OneToMany(mappedBy = "encuesta")
    private List<AdministracionPublica> administracionPublica;
    
    @OneToMany(mappedBy = "encuesta")
    private List<PoliticasPublicas> politicas;
    
    @OneToMany(mappedBy = "encuesta")
    private List<Organizaciones> organizaciones;
    
    @OneToMany(mappedBy = "encuesta")
    private List<InfraestructuraPublica> infraestructuras;
    
    @OneToMany(mappedBy = "encuesta")
    private List<Finanza> finanzas;
    
    @OneToMany(mappedBy = "encuesta")
    private List<MediosDeComunicacion> medios;
    
    @OneToMany(mappedBy = "encuesta")
    private List<Producto> productos;
    
    @OneToMany(mappedBy = "encuesta")
    private List<ProductosVivienda> productosVivienda;
    
    @OneToMany(mappedBy = "encuesta")
    private List<Integrante> integrantes;
    
    @OneToMany(mappedBy = "encuesta")
    private List<ViasAcceso> viasAcceso;
    
    @OneToMany(mappedBy = "encuesta")
    private List<Ecosistema> ecosistemas;
    
    @OneToMany(mappedBy = "encuesta")
    private List<InfraestructuraSalud> infraestructuraSalud;
    
    @OneToMany(mappedBy = "encuesta")
    private List<InstitucionesEducativas> institucionesEducativas;
    
    @OneToMany(mappedBy = "encuesta")
    private List<ComiteEmergencia> comiteEmergencia;
    
    @OneToMany(mappedBy = "encuesta")
    private List<ActividadEconomica> actividadesEconomicas;
    
    @OneToMany(mappedBy = "encuesta")
    private List<ParticipacionCiudadana> participacionCiudadana;
    
//    @OneToMany(mappedBy = "encuesta")
//    private List<IcoDetalleAutoevaluacion> detalleAutoevaluacion;
    
    @Column(name = "anio" , nullable = true, length = 4)
    private String anio;
    
    @Column(name = "mes" , nullable = true, length = 2)
    private String mes;
    
    @Column(name = "dia" , nullable = true, length = 2)
    private String dia;
    
    @Column(name = "descripcion" , nullable = true)
    private String descripcion;
    
    @Column(name = "encuesta_cerrada", columnDefinition = "boolean default false")
    private Boolean encuestaCerrada;   
    

}
