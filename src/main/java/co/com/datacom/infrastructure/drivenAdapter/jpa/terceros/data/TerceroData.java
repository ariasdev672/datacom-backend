package co.com.datacom.infrastructure.drivenAdapter.jpa.terceros.data;

import co.com.datacom.infrastructure.drivenAdapter.jpa.common.AuditField;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.io.Serializable;

@Entity
@Table(name = "tercero_domain")
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class TerceroData extends AuditField implements Serializable {
    private static final long serialVersionUID = 1L;

    @Column(name = "tipo_tercero")
    private String tipoTercero;

    @Column(name = "tipo_documento")
    private String tipoDocumento;

    @Column(name = "identificacion", unique = true)
    private String identificacion;

    @Column(name = "razon_social")
    private String razonSocial;

    @Column(name = "nombre_comercial")
    private String nombreComercial;

    @Column(name = "nombres")
    private String nombres;

    @Column(name = "apellidos")
    private String apellidos;

    @Column(name = "representante_legal")
    private String representanteLegal;

    @Column(name = "direccion")
    private String direccion;

    @Column(name = "telefono")
    private String telefono;

    @Column(name = "email")
    private String email;

    @Column(name = "ciudad")
    private String ciudad;

    @Column(name = "departamento")
    private String departamento;

    @Column(name = "pais")
    private String pais;

    // Tributario
    @Column(name = "rut")
    private String rut;

    @Column(name = "regimen")
    private String regimen;

    @Column(name = "actividad_economica")
    private String actividadEconomica;

    @Column(name = "responsabilidades")
    private String responsabilidades;

    @Column(name = "agente_retenedor")
    private Boolean agenteRetenedor;

    // Financiero
    @Column(name = "ingresos")
    private Double ingresos;

    @Column(name = "activos")
    private Double activos;

    @Column(name = "pasivos")
    private Double pasivos;

    // Bancario
    @Column(name = "banco")
    private String banco;

    @Column(name = "tipo_cuenta")
    private String tipoCuenta;

    @Column(name = "numero_cuenta")
    private String numeroCuenta;

    @Column(name = "titular_cuenta")
    private String titularCuenta;

    @Column(name = "forma_pago_tipo")
    private String formaPagoTipo;

    @Column(name = "dias_credito")
    private Integer diasCredito;

    @Column(name = "numero_cuotas")
    private Integer numeroCuotas;

    @Column(name = "meses_plazo")
    private Integer mesesPlazo;

    @Column(name = "meses_pago", length = 64)
    private String mesesPago;

    // Estado y control
    @Column(name = "estado")
    private String estado;

    @Column(name = "observaciones", columnDefinition = "TEXT")
    private String observaciones;

    // Representante Legal
    @Column(name = "representante_legal_nombre")
    private String representanteLegalNombre;

    @Column(name = "aceptacion_politicas")
    private Boolean aceptacionPoliticas;

    @Column(name = "firma", columnDefinition = "TEXT")
    private String firma;
}
