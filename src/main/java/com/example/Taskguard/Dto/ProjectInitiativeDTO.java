package com.example.Taskguard.Dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class ProjectInitiativeDTO {

    private Long id;
    private String projectCode;
    private String title;
    private String description;
    private BigDecimal budgetAllocated;
    private BigDecimal budgetConsumed;
    private LocalDate startDate;
    private String status;
    private LocalDateTime targetEndDate;

    public ProjectInitiativeDTO() {
    }

    public ProjectInitiativeDTO(String projectCode, String title, String description, BigDecimal budgetAllocated,
            BigDecimal budgetConsumed, LocalDate startDate, LocalDateTime targetEndDate, String status) {
        this.projectCode = projectCode;
        this.title = title;
        this.description = description;
        this.budgetAllocated = budgetAllocated;
        this.budgetConsumed = budgetConsumed;
        this.startDate = startDate;
        this.targetEndDate = targetEndDate;
        this.status = status;
    }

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

    public void setBudgetAllocated(BigDecimal budgetAllocated) {
        this.budgetAllocated = budgetAllocated;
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
}
