package co.com.datacom.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "jac")
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Getter
@Setter
public class Jac extends Transversal implements Serializable {

    private static final long serialVersionUID = 1L;
    
//    @OneToMany(mappedBy = "jac")
//    private List<JuntaDirectivaJac> juntaDirectivaJac;
//    
//    @OneToMany(mappedBy = "jac")
//    private List<ContratosJac> contratos;
//    
//    @OneToMany(mappedBy = "jac")
//    private List<ProyectosProductivos> proyectosProductivos;

    @Column(name = "direccion_organizacion", length = 150)
    private String direccionOrganizacion;

    @Column(name = "personeria_juridica_escaneada")
    private Boolean personeriaJuridicaEscaneada;

    @Column(name = "autoreconocimiento_escaneada")
    private Boolean autoreconocimientoEscaneada;

    @Column(name = "rut_escaneada")
    private Boolean rutEscaneada;

    @Column(name = "ruc_escaneada")
    private Boolean rucEscaneada;

    @Column(name = "actividad_economica_1", length = 10)
    private String actividadEconomica1;

    @Column(name = "actividad_economica_2", length = 10)
    private String actividadEconomica2;

    @Column(name = "actividad_economica_3", length = 10)
    private String actividadEconomica3;

    @OneToOne
    @JoinColumn(name = "tipo_id", referencedColumnName = "id")
    private Parametro tipo;

    @Column(name = "email", nullable = true, length = 250)
    private String email;

    @Column(name = "tienePersoneriaJuridica")
    private Boolean tienePersoneriaJuridica;

    @Column(name = "no_personeria_juridica", nullable = true, length = 25)
    private String noPersoneriaJuridica;

    @Column(name = "personeria_juridica_otorgada_por", nullable = true, length = 100)
    private String personeriaJuridicaOtorgadaPor;

    @Column(name = "fecha_expedicion_personaria", nullable = true, length = 15)
    private String fechaExpedicionPersoneria;

    @Column(name = "tiene_rut")
    private Boolean tieneRut;

    @Column(name = "no_rut", nullable = true, length = 25)
    private String noRut;

    @Column(name = "fecha_expedicion_rut", nullable = true, length = 15)
    private String fechaExpedicionRut;

    @Column(name = "tiene_ruc")
    private Boolean tieneRuc;

    @Column(name = "no_ruc", nullable = true, length = 25)
    private String noRuc;

    @Column(name = "fecha_expedicion_ruc", nullable = true, length = 15)
    private String fechaExpedicionRuc;

    @Column(name = "tiene_autoreconocimiento")
    private Boolean tieneAutoreconocimiento;

    @Column(name = "no_autoreconocimiento", nullable = true, length = 100)
    private String noAutorecocimiento;
    
    @Column(name = "autoreconocimiento_expedido_por", nullable = true, length = 100)
    private String autorecocimientoExpedidoPor;

    @Column(name = "fecha_expedicion_autoreconocimiento", nullable = true, length = 15)
    private String fechaExpedicionAutoreconocimiento;
    
    @Column(name = "representante_legal", length = 150)
    private String representanteLegal;

    @OneToOne
    @JoinColumn(name = "tipo_identificacion_representante_legal_id", referencedColumnName = "id")
    private Parametro tipoIdentificacionRepresentanteLegal;

    @Column(name = "no_identificacion_representante_legal")
    private String noIdentificacionRepresentanteLegal;

    @Column(name = "fecha_nacimiento", nullable = true, length = 15)
    private String fechaNacimiento;

    @OneToOne
    @JoinColumn(name = "genero_id", referencedColumnName = "id")
    private Parametro genero;

    @OneToOne
    @JoinColumn(name = "nivel_educativa_id", referencedColumnName = "id")
    private Parametro nivelEducativa;

    @Column(name = "celular")
    private String celular;

    @Column(name = "direccion")
    private String direccion;

    @Column(name = "email_representante_legal")
    private String emailRepresentanteLegal;
    
    @Column(name = "fiscal", length = 150)
    private String fiscal;
    
    @Column(name = "no_identificacion_fiscal")
    private String noIdentificacionFiscal;
    
    @Column(name = "celular_fiscal")
    private String celularFiscal;
    
    @Column(name = "email_fiscal")
    private String emailFiscal;

    @Column(name = "no_hombres")
    private Integer noHombres;

    @Column(name = "no_mujeres")
    private Integer noMujeres;

    @Column(name = "no_afros")
    private Integer noAfros;

    @Column(name = "no_room")
    private Integer noRoom;

    @Column(name = "no_indigenas")
    private Integer noIndigenas;

    @Column(name = "no_poblacion_discapacitada")
    private Integer noPoblacionDiscapacitada;

    @Column(name = "no_poblacion_entre_14_y_28")
    private Integer noPoblacionEntre14y28;    

    @Column(name = "no_hombres_jovenes")
    private Integer noHombresJovenes;

    @Column(name = "no_mujeres_jovenes")
    private Integer noMujeresJovenes;

    @Column(name = "nombre", length = 150)
    private String nombre;    

    @Column(name = "necesidad_capacitacion")
    private Boolean necesidadCapacitacion;
	
	@Column(name = "area_influencia")
    private Boolean areaInfluencia;
	
	//@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @ManyToOne
    @JoinColumn(name = "comunidad_id")
    private Comunidad comunidad;
    
    @Column(name = "fecha_actualizacion_jac", nullable = true, length = 15)
    private String fechaActualizacionJac;
    
    /**Nivel Gerencial*/
    
    @Column(name = "frecuencia_reunion_directiva", nullable = true, length = 15)
    private String frecuenciaReunionDirectiva;

    @Column(name = "fecha_reunion_directiva", nullable = true, length = 15)
    private String fechaReuniondirectiva;

    @Column(name = "no_dignatarios_asistentes",  nullable = true, length = 25)
    private String noDignatariosAsistentes;

    @Column(name="es_acorde")
    private Boolean esAcordeLaReunionDirectiva;
    
    @Column(name = "tiempo_junta_directiva", nullable = true, length = 15)
    private String tiempoJuntaDirectiva;
    
    @Column(name = "anios_permanencia_directiva",  nullable = true, length = 35)
    private String aniosPermanenciaDirectiva;
    
    @Column(name = "frecuencia_reunion_socios",  nullable = true, length = 15)
    private String frecuenciaReunionSocios;
    
    @Column(name = "fecha_ultima_asamblea",  nullable = true, length = 15)
    private String fechaUltimaAsamblea;
    
    @Column(name = "no_socios_asistentes",  nullable = true, length = 25)
    private String noSociosAsistentes;
    
    @Column(name= "no_dignatarios_computacion",  nullable = true, length = 15)
    private Integer noDignatariosComputacion;
    
    @Column(name="tiene_plan_veredal")
    private Boolean tienePlanVeredal;
    
    @Column(name="tiene_plan_accion")
    private Boolean tienePlanAccion;
    
    /**Nivel Administrativo*/
    
    @Column(name="estatutos_vigentes")
    private Boolean estatutosVigentes;
    
    @Column(name = "fecha_actualizacion_estatutos",  nullable = true, length = 15)
    private String fechaActualizacionEstatutos;
    
    @Column(name = "reglamento_interno")
    private Boolean reglamentoInterno;
    
    @Column(name="fecha_actualizacion_reglamento",  nullable = true, length = 15)
    private String fechaActualizacionReglamento;
    
    @Column(name="libro_actas")
    private Boolean libroActas;
    
    @Column(name = "fecha_ultimo_registro",  nullable = true, length = 15)
    private String fechaUltimoRegistro;
    
    @Column(name = "libros_afiliados")
    private Boolean librosAfiliados;
    
    @Column(name = "fecha_actualizacion_afiliados",  nullable = true, length = 15)
    private String fechaActualizacionAfiliados;

    @Column(name = "libros_tesoreria")
    private Boolean librosTesoreria;

    @Column(name = "libro_tesoreria_actualizado")
    private Boolean libroTesoreriaActualizado;
    
    @Column(name = "libro_registros_financieros")
    private Boolean libroRegistrosFinancieros;
    
    @Column(name = "registros_actualizados")
    private Boolean registrosActualizados;
    
    @Column(name = "libro_inventario")
    private Boolean libroInventario;
    
    @Column(name = "inventario_actualizados")
    private Boolean inventarioActualizados;

    @Column(name = "libros_actas_directivas")
    private Boolean librosActasDirectivas;

    @Column(name = "fecha_actualizacion_libro_actas_directivas",  nullable = true, length = 15)
    private String fechaActualizacionLibroActasDirectivas;

    @Column(name = "libros_actas_asamblea")
    private Boolean librosActasAsamblea;

    @Column(name = "fecha_actualizacion_libro_actas_asamblea",  nullable = true, length = 15)
    private String fechaActualizacionLibroActasAsamblea;

    @Column(name = "libros_actas_comite_conciliador")
    private Boolean librosActasComiteConciliador;

    @Column(name = "fecha_actualizacion_libro_actas_comite_conciliador",  nullable = true, length = 15)
    private String fechaActualizacionLibroActasComiteConciliador;
    
    @Column(name = "caja_menor")
    private Boolean cajaMenor;
    
    @Column(name = "monto_aprobado",  nullable = true, length = 150)
    private String montoAprobado;
    
    @Column(name = "cuenta_bancaria")
    private Boolean cuentaBancaria;
    
    @Column(name = "tipo_cuenta_bancaria",  nullable = true, length = 12)
    private String tipoCuentaBancaria;
    
    @Column(name = "numero_cuenta_bancaria",  nullable = true, length = 20)
    private String numeroCuentaBancaria;

    @Column(name = "saldo_cuenta_bancaria",  nullable = true)
    private String saldoCuentaBancaria;

    @Column(name = "tienen_estados_financieros")
    private Boolean tienenEstadosFinancieros;
    
    @OneToOne
    @JoinColumn(name = "id_entidad_cuenta_bancaria", referencedColumnName= "id")
    private Parametro entidadCuentaBancaria;
    
    @Column(name = "resolucion_facturacion")
    private Boolean resolucionFacturacion;
    
    @Column(name = "rango_facturacion", nullable = true, length = 150)
    private String rangoFacturacion;
    
    @Column(name = "factura_electronica")
    private Boolean facturaElectronica;

    @Column(name = "nombre_facturador", nullable = true, length = 150)
    private String nombreFacturador;
    
    @Column(name = "balance_contable")
    private Boolean balanceContable;
    
    @Column(name = "capital_trabajo")
    private Boolean capitalTrabajo;
    
    @Column(name = "monto_capital_trabajo", nullable = true, length = 150)
    private String montoCapitalTrabajo;
    
    /**Situación Financiera*/
    
    @Column(name = "caja", nullable = true)
    private Double caja;
    
    @Column(name = "bancos", nullable = true)
    private Double bancos;
    
    @Column(name = "cta_cobrar", nullable = true)
    private Double ctaCobrar;
    
    @Column(name = "otros_activos_corrientes", nullable = true)
    private Double otrosActivosCorrientes;
    
    @Column(name = "muebles_enseres", nullable = true)
    private Double mueblesEnseres;
    
    @Column(name = "construcciones", nullable = true)
    private Double construcciones;
    
    @Column(name = "terrenos", nullable = true)
    private Double terrenos;

    @Column(name = "vehiculos", nullable = true)
    private Double vehiculos;
    
    @Column(name = "otros_activos_fijos", nullable = true)
    private Double otrosActivosFijos;
    
    @Column(name = "obligaciones_bancarias", nullable = true)
    private Double obligacionesBancarias;
    
    @Column(name = "obligaciones_tributarias", nullable = true)
    private Double obligacionestributarias;
    
    @Column(name = "cta_pagar", nullable = true)
    private Double ctaPagar;
    
    /**Capacidad relacionamiento */
    
    @Column(name = "han_ejecutado_contratos")
    private Boolean hanEjecutadoContratos;

    @Column(name = "numero_contratos")
    private Integer numeroContratos;
    
    @Column(name = "han_ejecutado_proyectos")
    private Boolean hanEjecutadoProyectos;

    @Column(name = "numero_proyectos")
    private Integer numeroProyectos;
    
    @Column(name = "tiene_proyectos_productivos")
    private Boolean tieneProyectosproductivos;
    

}
