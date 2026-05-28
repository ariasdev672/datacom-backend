package co.com.datacom.infrastructure.drivenAdapter.jpa.ordencompra.data;

import jakarta.persistence.Embeddable;
import lombok.Data;

@Data
@Embeddable
public class ProveedorData {
    private String proveedorNombre;
    private String proveedorNit;
    private String proveedorDireccion;
    private String proveedorTelefono;
    private String proveedorEmail;
}
