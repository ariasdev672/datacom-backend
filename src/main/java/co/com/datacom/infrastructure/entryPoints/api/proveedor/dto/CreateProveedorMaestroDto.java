package co.com.datacom.infrastructure.entryPoints.api.proveedor.dto;

import co.com.datacom.domain.models.proveedor.enums.EstadoProveedor;
import co.com.datacom.domain.models.proveedor.enums.TipoProveedor;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class CreateProveedorMaestroDto {

    @NotBlank(message = "La razón social es obligatoria")
    private String nombreRazonSocial;

    @NotBlank(message = "El NIT es obligatorio")
    private String nit;

    private String contactoPrincipal;
    private String telefono;

    @Email(message = "Correo electrónico no válido")
    private String correo;

    private String direccion;

    @NotNull(message = "El tipo de proveedor es obligatorio")
    private TipoProveedor tipoProveedor;

    private EstadoProveedor estado;
}
