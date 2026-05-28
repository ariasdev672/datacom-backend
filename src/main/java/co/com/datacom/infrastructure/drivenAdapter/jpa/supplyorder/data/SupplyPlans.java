package co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.data;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;
import lombok.experimental.SuperBuilder;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

@Entity
@Table(name = "supply_plans")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Builder
public class SupplyPlans {

  @Id
  private String id;

  @Column(name = "active", nullable = false)
  private boolean active;

  @Column(name = "created_at", nullable = false, length = 100)
  private String createdAt;

  @Column(name = "created_by", nullable = false, length = 100)
  private String createdBy;

  @Column(name = "description", nullable = false, length = 100)
  private String description;

  @NotNull(message = "La fecha de fin es requerida")
  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy/MM/dd")
  @Column(name = "end_date", nullable = false)
  private LocalDate endDate;

  @Column(name = "name", nullable = false, length = 100)
  private String name;

  @Column(name = "owner_id", nullable = false, length = 100)
  private String ownerId;

  @NotNull(message = "La fecha de inicio es requerida")
  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy/MM/dd")
  @Column(name = "start_date", nullable = false)
  private LocalDate startDate;

  @Column(name = "status", nullable = false, length = 100)
  private String status;

  @Column(name = "year", nullable = false)
  private int year;

  public SupplyPlans(String uuid, boolean active, String createdAt, String createdBy, String description,
      LocalDate endDate, String ownerId, LocalDate startDate, String status, int year) {
    this.id = uuid;
    this.active = active;
    this.createdAt = createdAt;
    this.createdBy = createdBy;
    this.description = description;
    this.endDate = endDate;
    this.ownerId = ownerId;
    this.startDate = startDate;
    this.status = status;
    this.year = year;
  }

  public String getId() {
    return id;
  }

  public boolean isActive() {
    return active;
  }

  public String getCreatedAt() {
    return createdAt;
  }

  public String getCreatedBy() {
    return createdBy;
  }

  public String getDescription() {
    return description;
  }

  public LocalDate getEndDate() {
    return endDate;
  }

  public String getName() {
    return name;
  }

  public String getOwnerId() {
    return ownerId;
  }

  public LocalDate getStartDate() {
    return startDate;
  }

  public String getStatus() {
    return status;
  }

  public int getYear() {
    return year;
  }

  public void setId(String id) {
    this.id = id;
  }

  public void setActive(boolean active) {
    this.active = active;
  }

  public void setCreatedAt(String createdAt) {
    this.createdAt = createdAt;
  }

  public void setCreatedBy(String createdBy) {
    this.createdBy = createdBy;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public void setEndDate(LocalDate endDate) {
    this.endDate = endDate;
  }

  public void setName(String name) {
    this.name = name;
  }

  public void setOwnerId(String ownerId) {
    this.ownerId = ownerId;
  }

  public void setStartDate(LocalDate startDate) {
    this.startDate = startDate;
  }

  public void setStatus(String status) {
    this.status = status;
  }

  public void setYear(int year) {
    this.year = year;
  }
}
