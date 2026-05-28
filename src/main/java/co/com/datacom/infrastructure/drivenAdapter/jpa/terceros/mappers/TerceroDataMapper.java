package co.com.datacom.infrastructure.drivenAdapter.jpa.terceros.mappers;

import co.com.datacom.domain.models.terceros.TerceroDomain;
import co.com.datacom.infrastructure.drivenAdapter.jpa.terceros.data.TerceroData;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class TerceroDataMapper {

    public static TerceroDomain toDomain(TerceroData data) {
        if (data == null) {
            return null;
        }
        return TerceroDomain.builder()
                .id(data.getId())
                .tipoTercero(data.getTipoTercero())
                .tipoDocumento(data.getTipoDocumento())
                .identificacion(data.getIdentificacion())
                .razonSocial(data.getRazonSocial())
                .nombreComercial(data.getNombreComercial())
                .nombres(data.getNombres())
                .apellidos(data.getApellidos())
                .representanteLegal(data.getRepresentanteLegal())
                .direccion(data.getDireccion())
                .telefono(data.getTelefono())
                .email(data.getEmail())
                .ciudad(data.getCiudad())
                .departamento(data.getDepartamento())
                .pais(data.getPais())
                .rut(data.getRut())
                .regimen(data.getRegimen())
                .actividadEconomica(data.getActividadEconomica())
                .responsabilidades(data.getResponsabilidades())
                .agenteRetenedor(data.getAgenteRetenedor())
                .ingresos(data.getIngresos())
                .activos(data.getActivos())
                .pasivos(data.getPasivos())
                .banco(data.getBanco())
                .tipoCuenta(data.getTipoCuenta())
                .numeroCuenta(data.getNumeroCuenta())
                .titularCuenta(data.getTitularCuenta())
                .formaPagoTipo(data.getFormaPagoTipo())
                .diasCredito(data.getDiasCredito())
                .numeroCuotas(data.getNumeroCuotas())
                .mesesPlazo(data.getMesesPlazo())
                .mesesPago(data.getMesesPago())
                .estado(data.getEstado())
                .observaciones(data.getObservaciones())
                .representanteLegalNombre(data.getRepresentanteLegalNombre())
                .aceptacionPoliticas(data.getAceptacionPoliticas())
                .firma(data.getFirma())
                .build();
    }

    public static TerceroData toData(TerceroDomain domain) {
        if (domain == null) {
            return null;
        }
        return TerceroData.builder()
                .id(domain.getId())
                .tipoTercero(domain.getTipoTercero())
                .tipoDocumento(domain.getTipoDocumento())
                .identificacion(domain.getIdentificacion())
                .razonSocial(domain.getRazonSocial())
                .nombreComercial(domain.getNombreComercial())
                .nombres(domain.getNombres())
                .apellidos(domain.getApellidos())
                .representanteLegal(domain.getRepresentanteLegal())
                .direccion(domain.getDireccion())
                .telefono(domain.getTelefono())
                .email(domain.getEmail())
                .ciudad(domain.getCiudad())
                .departamento(domain.getDepartamento())
                .pais(domain.getPais())
                .rut(domain.getRut())
                .regimen(domain.getRegimen())
                .actividadEconomica(domain.getActividadEconomica())
                .responsabilidades(domain.getResponsabilidades())
                .agenteRetenedor(domain.getAgenteRetenedor())
                .ingresos(domain.getIngresos())
                .activos(domain.getActivos())
                .pasivos(domain.getPasivos())
                .banco(domain.getBanco())
                .tipoCuenta(domain.getTipoCuenta())
                .numeroCuenta(domain.getNumeroCuenta())
                .titularCuenta(domain.getTitularCuenta())
                .formaPagoTipo(domain.getFormaPagoTipo())
                .diasCredito(domain.getDiasCredito())
                .numeroCuotas(domain.getNumeroCuotas())
                .mesesPlazo(domain.getMesesPlazo())
                .mesesPago(domain.getMesesPago())
                .estado(domain.getEstado())
                .observaciones(domain.getObservaciones())
                .representanteLegalNombre(domain.getRepresentanteLegalNombre())
                .aceptacionPoliticas(domain.getAceptacionPoliticas())
                .firma(domain.getFirma())
                .build();
    }
}
