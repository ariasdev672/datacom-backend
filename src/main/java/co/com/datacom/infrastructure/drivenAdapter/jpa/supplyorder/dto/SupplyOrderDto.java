package co.com.datacom.infrastructure.drivenAdapter.jpa.supplyorder.dto;

import java.time.LocalDate;
import java.util.UUID;

public class SupplyOrderDto {
  private String uuid;
  private boolean active;
  private String createdAt;
  private String createdBy;
  private String description;
  private LocalDate endDate;
  private String name;
  private String ownerId;
  private LocalDate startDate;
  private String status;
  private int year;

  public SupplyOrderDto() {
  }

  public SupplyOrderDto(String uuid, boolean active, String createdAt, String createdBy, String description,
      LocalDate endDate, String name, String ownerId, LocalDate startDate, String status, int year) {
    this.uuid = uuid;
    this.active = active;
    this.createdAt = createdAt;
    this.createdBy = createdBy;
    this.description = description;
    this.endDate = endDate;
    this.name = name;
    this.ownerId = ownerId;
    this.startDate = startDate;
    this.status = status;
    this.year = year;
  }

  public String getUuid() {
    return uuid;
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

  public void setUuid(String uuid) {
    this.uuid = uuid;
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
