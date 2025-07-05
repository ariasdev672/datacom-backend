package co.com.datacom.infrastructure.drivenAdapter.jpa.common;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PrePersist;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@MappedSuperclass
public class AuditField {
    @Id
    @Column(length = 36, nullable = false, updatable = false)
    private String id;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Column(name = "active", columnDefinition = "tinyint(1) default 1")
    private Boolean active;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Column(name = "created_at")
    private String createdAt;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Column(name = "created_by")
    private String createdBy;

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDate.now().toString();
        this.createdBy = "system";
        this.active = true;
    }
}
