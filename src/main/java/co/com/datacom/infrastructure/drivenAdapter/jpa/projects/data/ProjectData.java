package co.com.datacom.infrastructure.drivenAdapter.jpa.projects.data;

import co.com.datacom.infrastructure.drivenAdapter.jpa.common.AuditField;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Calendar;


@Entity
@Table(name = "pj_projects")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@ToString
public class ProjectData extends AuditField implements Serializable {
    private static final long serialVersionUID = 1L;

    @Column(name="title", nullable = false, length=150)
    private String title;
    private BigDecimal amount;

    @Temporal(TemporalType.DATE)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    @Column(name = "start_at", nullable = false)
    private Calendar startAt;

    @Temporal(TemporalType.DATE)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    @Column(name = "end_at", nullable = false)
    private Calendar endAt;
}
