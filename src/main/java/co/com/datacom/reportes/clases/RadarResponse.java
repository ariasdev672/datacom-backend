package co.com.datacom.reportes.clases;

import co.com.datacom.reportes.dto.IcoRadarDTO;
import lombok.*;

import java.util.List;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RadarResponse {
    private String titulo;
    private Integer totalJac;
    private String fecha;
    private List<IcoRadarDTO> data;
}
