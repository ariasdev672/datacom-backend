package co.com.datacom.domain.models.supplyorder;

import lombok.Builder;
import lombok.Data;

@Data
@Builder(toBuilder = true)
public class SupplyOrderProject {
    private final String id;
    private final String projectId;
    private final double percentage;
}
