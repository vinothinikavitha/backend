package com.example.Taskguard.Dto;

import java.time.LocalDate;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ProjectTaskDto {
    private Long id;
    @NotBlank(message="Sequential task tag string must be specified")
    private String taskCode;

    @NotNull(message="Parent project initiative mapping is required")
    private Long initiativeId;

    private Long milestoneId;

    @NotBlank(message="Actionable task scope title is required")
    private String title;

    private String description;

    @NotBlank(message="priority should not be empty ")
    private String priority;

    @NotNull(message="Estimated workload capacity must be a positive count")
    private Integer estimatedHours;

    private Integer loggedHours;

    private LocalDate dueDate;

    private Long asigneeId;

    private String status;
    
    public String getTaskCode() {
        return taskCode;
    }
    public Long getInitiativeId() {
        return initiativeId;
    }
    public Long getMilestoneId() {
        return milestoneId;
    }
    public String getTitle() {
        return title;
    }
    public String getDescription() {
        return description;
    }
    public String getPriority() {
        return priority;
    }
    public Integer getEstimatedHours() {
        return estimatedHours;
    }
    public Integer getLoggedHours() {
        return loggedHours;
    }
    public LocalDate getDueDate() {
        return dueDate;
    }
    public Long getAsigneeId() {
        return asigneeId;
    }
    public String getStatus() {
        return status;
    }
    public void setTaskCode(String taskCode) {
        this.taskCode = taskCode;
    }
    public void setInitiativeId(Long initiativeId) {
        this.initiativeId = initiativeId;
    }
    public void setMilestoneId(Long milestoneId) {
        this.milestoneId = milestoneId;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public void setPriority(String priority) {
        this.priority = priority;
    }
    public void setEstimatedHours(Integer estimatedHours) {
        this.estimatedHours = estimatedHours;
    }
    public void setLoggedHours(Integer loggedHours) {
        this.loggedHours = loggedHours;
    }
    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }
    public void setAsigneeId(Long asigneeId) {
        this.asigneeId = asigneeId;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
}
