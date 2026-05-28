package co.com.datacom.dto.permissions;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WorkerPermissionsDTO {
    private Long workerId;
    private String workerName;
    private List<Long> grantedActionIds;
}
