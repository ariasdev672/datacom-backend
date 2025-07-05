package co.com.datacom.domain.models.project;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Calendar;
import java.util.Date;

@Data
@Builder(toBuilder = true)
public class Project {
    private final String id;
    private final String title;
    private final BigDecimal amount;
    private final Calendar startAt;
    private final Calendar endAt;
}
