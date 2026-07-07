package com.example.Taskguard.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class ProjectInitiative {
@Id
@GeneratedValue(strategy =GenerationType.IDENTITY)
private Long id;

@Column(name="project_code",nullable=false,unique=true,length=50)
private String projectCode;

@Column(name="title",nullable=false,length=200)
private String title;

@Column(columnDefinition = "TEXT")
private String description;
    
@Column(name="budget_allocated",nullable=false,precision = 15,scale=2)
BigDecimal budgetAllocated;

@Column(name="budget_consumed")
BigDecimal budgetConsumed;

@Column(name="start_date")
LocalDate startDate;

@Column(name="target_end_date")
LocalDateTime targetEndDate;

@Column(name="status")
String status;

@Column(name="created_At")
LocalDateTime createdAt;

@Column(name="updated_At")
LocalDateTime updatedAt;

public Long getId() {
    return id;
}

public void setId(Long id) {
    this.id = id;
}

public String getProjectCode() {
    return projectCode;
}

public void setProjectCode(String projectCode) {
    this.projectCode = projectCode;
}

public String getTitle() {
    return title;
}

public void setTitle(String title) {
    this.title = title;
}

public String getDescription() {
    return description;
}

public void setDescription(String description) {
    this.description = description;
}

public BigDecimal getBudgetAllocated() {
    return budgetAllocated;
}

public void setBudgetAllocated(BigDecimal bugdetAllocated) {
    this.budgetAllocated = bugdetAllocated;
}

public BigDecimal getBudgetConsumed() {
    return budgetConsumed;
}

public void setBudgetConsumed(BigDecimal budgetConsumed) {
    this.budgetConsumed = budgetConsumed;
}

public LocalDate getStartDate() {
    return startDate;
}

public void setStartDate(LocalDate startDate) {
    this.startDate = startDate;
}

public LocalDateTime getTargetEndDate() {
    return targetEndDate;
}

public void setTargetEndDate(LocalDateTime targetEndDate) {
    this.targetEndDate = targetEndDate;
}

public String getStatus() {
    return status;
}

public void setStatus(String status) {
    this.status = status;
}

public LocalDateTime getCreatedAt() {
    return createdAt;
}

public void setCreatedAt(LocalDateTime createdAt) {
    this.createdAt = createdAt;
}

public LocalDateTime getUpdatedAt() {
    return updatedAt;
}

public void setUpdatedAt(LocalDateTime updatedAt) {
    this.updatedAt = updatedAt;
}


}
