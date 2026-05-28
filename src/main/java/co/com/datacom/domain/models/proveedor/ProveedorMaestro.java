package co.com.datacom.domain.models.proveedor;

import co.com.datacom.domain.models.proveedor.enums.EstadoProveedor;
import co.com.datacom.domain.models.proveedor.enums.TipoProveedor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProveedorMaestro {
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
