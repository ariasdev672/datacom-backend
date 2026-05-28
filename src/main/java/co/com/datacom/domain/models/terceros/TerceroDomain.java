package co.com.datacom.domain.models.terceros;

import lombok.Builder;
import lombok.Data;

@Data
@Builder(toBuilder = true)
public class TerceroDomain {
    private final String id;
    private final String tipoTercero;
    private final String tipoDocumento;
    private final String identificacion;
    private final String razonSocial;
    private final String nombreComercial;
    private final String nombres;
    private final String apellidos;
    private final String representanteLegal;
    private final String direccion;
    private final String telefono;
    private final String email;
    private final String ciudad;
    private final String departamento;
    private final String pais;
    // Tributario
    private final String rut;
    private final String regimen;
    private final String actividadEconomica;
    private final String responsabilidades;
    private final Boolean agenteRetenedor;
    // Financiero
    private final Double ingresos;
    private final Double activos;
    private final Double pasivos;
    // Bancario
    private final String banco;
    private final String tipoCuenta;
    private final String numeroCuenta;
    private final String titularCuenta;
    // Condiciones comerciales / forma de pago (proveedor)
    private final String formaPagoTipo;
    private final Integer diasCredito;
    private final Integer numeroCuotas;
    private final Integer mesesPlazo;
    /** Meses del calendario (1–12) serializados como lista separada por comas, ej. "1,6,12" */
    private final String mesesPago;

    // Estado y control
    private final String estado;
    private final String observaciones;
    // Representante Legal
    private final String representanteLegalNombre;
    private final Boolean aceptacionPoliticas;
    private final String firma;
}
