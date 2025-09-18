package co.com.datacom.domain.models.supplyorder;

import lombok.Builder;
import lombok.Data;

import java.util.Date;

@Data
@Builder(toBuilder = true)
public class AssignmentInfo {
    private final String userId;
    private final String username;
    private final String email;
    private final Date assignmentDate;
    private final String assignmentNotes;
}
