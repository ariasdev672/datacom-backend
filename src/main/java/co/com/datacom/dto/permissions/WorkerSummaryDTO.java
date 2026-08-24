package co.com.datacom.dto.permissions;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WorkerSummaryDTO {
    private Long id;
    private String code;
    private String fullName;
    private String email;
    private String position;
    private String department;
    private Boolean active;
}
