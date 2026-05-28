package co.com.datacom.domain.models.ordencompra;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Aprobaciones {
    private String elaboradoPor;
    private String revisadoPor;
    private String aprobadoPor;
}
