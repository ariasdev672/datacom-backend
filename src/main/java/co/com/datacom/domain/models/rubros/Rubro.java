package co.com.datacom.domain.models.rubros;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "supply_plan_items")
@Data
@Builder(toBuilder = true)
@AllArgsConstructor
@NoArgsConstructor
public class Rubro {

  @Id
  private String id;
  @Column(name = "name", nullable = false)
  private String name;
  @Column(name = "description", nullable = false)
  private String description;
  @Column(name = "active", nullable = false)
  private boolean active;
  @NotNull(message = "La fecha de inicio es requerido")
  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy/MM/dd")
  @Column(name = "start_date", nullable = false)
  private LocalDate startDate;
  @NotNull(message = "La fecha final es requerida")
  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy/MM/dd")
  @Column(name = "end_date", nullable = false)
  private LocalDate endDate;
  @Column(name = "total_budget", nullable = false)
  private BigDecimal totalBudget;
  @Column(name = "used_budget", nullable = false)
  private BigDecimal usedBudget;
  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy/MM/dd")
  @Column(name = "created_at", nullable = false)
  private LocalDate createdAt;
  @Column(name = "create_by", nullable = false)
  private String createdBy;
  @Column(name = "plan_id", nullable = false)
  private String planId;
}
