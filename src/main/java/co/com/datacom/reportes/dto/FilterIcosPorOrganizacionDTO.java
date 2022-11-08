package co.com.datacom.reportes.dto;

import co.com.datacom.projections.JacProjection;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class FilterIcosPorOrganizacionDTO {
    private Boolean icoReciente;
    private Long organizacionId;
}
