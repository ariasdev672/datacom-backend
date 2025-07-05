package co.com.datacom.infrastructure.entryPoint.web.project.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Calendar;

@Data
@Builder(toBuilder = true)
@AllArgsConstructor
@NoArgsConstructor
public class ProjectResponseDTO {
    private String id;
    private String title;
    private BigDecimal amount;
    private Calendar startAt;
    private Calendar endAt;
}
