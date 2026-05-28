package co.com.datacom.infrastructure.entryPoints.api.proveedor.dto;

import co.com.datacom.domain.models.proveedor.enums.EstadoProveedor;
import co.com.datacom.domain.models.proveedor.enums.TipoProveedor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ProveedorMaestroResponseDto {
    private String idProveedor;
    private String nombreRazonSocial;
    private String nit;
    private String contactoPrincipal;
    private String telefono;
    private String correo;
    private String direccion;
    private TipoProveedor tipoProveedor;
    private EstadoProveedor estado;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
    private String updatedBy;
}
