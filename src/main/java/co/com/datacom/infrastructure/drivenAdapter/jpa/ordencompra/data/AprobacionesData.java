package co.com.datacom.infrastructure.drivenAdapter.jpa.ordencompra.data;

import jakarta.persistence.Embeddable;
import lombok.Data;

@Data
@Embeddable
public class AprobacionesData {
    private String elaboradoPor;
    private String revisadoPor;
    private String aprobadoPor;
}
