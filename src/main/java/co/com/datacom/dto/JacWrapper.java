package co.com.datacom.dto;

import co.com.datacom.entity.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.io.Serializable;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@ToString
public class JacWrapper extends Jac implements Serializable {
    private static final long serialVersionUID = 1L;
    /*private Parametro tipo;
    private String email;
    private Boolean tienePersoneriaJuridica;
    private String noPersoneriaJuridica;
    private String personeriaJuridicaOtorgadaPor;
    private String fechaExpedicionPersoneria;
    private Boolean tieneRut;
    private String noRut;
    private String fechaExpedicionRut;
    private Boolean tieneRuc;
    private String noRuc;
    private String fechaExpedicionRuc;
    private Boolean tieneAutoreconocimiento;
    private String noAutorecocimiento;
    private String autorecocimientoExpedidoPor;
    private String fechaExpedicionAutoreconocimiento;
    private String representanteLegal;
    private Parametro tipoIdentificacionRepresentanteLegal;
    private String noIdentificacionRepresentanteLegal;
    private String fechaNacimiento;
    private Parametro genero;
    private Parametro nivelEducativa;
    private String celular;
    private String direccion;
    private String emailRepresentanteLegal;
    private String fiscal;
    private String noIdentificacionFiscal;
    private String celularFiscal;
    private String emailFiscal;
    private Integer noHombres;
    private Integer noMujeres;
    private Integer noAfros;
    private Integer noIndigenas;
    private Integer noPoblacionDiscapacitada;
    private Integer noPoblacionEntre14y28;
    private Integer noHombresJovenes;
    private Integer noMujeresJovenes;
    private String nombre;
    private Boolean necesidadCapacitacion;
    private Boolean areaInfluencia;
    private Comunidad comunidad;
    private String fechaActualizacionJac;
    private String frecuenciaReunionDirectiva;
    private String tiempoJuntaDirectiva;
    private String aniosPermanenciaDirectiva;
    private String frecuenciaReunionSocios;
    private String fechaUltimaAsamblea;
    private String noSociosAsistentes;
    private Integer noDignatariosComputacion;
    private Boolean tienePlanVeredal;
    private Boolean tienePlanAccion;
    private Boolean estatutosVigentes;
    private String fechaActualizacionEstatutos;
    private Boolean reglamentoInterno;
    private String fechaActualizacionReglamento;
    private Boolean libroActas;
    private String fechaUltimoRegistro;
    private Boolean librosAfiliados;
    private String fechaActualizacionAfiliados;
    private Boolean libroRegistrosFinancieros;
    private Boolean registrosActualizados;
    private Boolean libroInventario;
    private Boolean inventarioActualizados;
    private Boolean cajaMenor;
    private String montoAprobado;
    private Boolean cuentaBancaria;
    private String tipoCuentaBancaria;
    private String numeroCuentaBancaria;
    private Parametro entidadCuentaBancaria;
    private Boolean resolucionFacturacion;
    private String rangoFacturacion;
    private Boolean facturaElectronica;
    private Boolean balanceContable;
    private Boolean capitalTrabajo;
    private String montoCapitalTrabajo;
    private Double caja;
    private Double bancos;
    private Double ctaCobrar;
    private Double otrosActivosCorrientes;
    private Double mueblesEnseres;
    private Double construcciones;
    private Double terrenos;
    private Double otrosActivosFijos;
    private Double obligacionesBancarias;
    private Double obligacionestributarias;
    private Double ctaPagar;
    private Boolean hanEjecutadoContratos;
    private Boolean hanEjecutadoProyectos;
    private Boolean tieneProyectosproductivos;*/
    private List<JuntaDirectivaJac> juntaDirectivaJac;
    private List<ContratosJac> contratos;
    private List<ProyectosProductivos> proyectosProductivos;
    private List<ParticipacionJac> ParticipacionesJac;
    private List<HabilidadesJac> habilidadesJac;

}
