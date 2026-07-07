package com.example.Taskguard.Dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ProjectMilestoneDto {
    private Long id;

    @NotNull(message="id should not be null")
    private Long initiativeId;

    @NotBlank(message="title required")
    private String title;

    @NotNull(message="target date is required")
    private LocalDate targetDate;

    @NotNull(message="hrs is required")
    private Integer allocatedhrs;

    @NotBlank(message="status is required")
    private String status;
    
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public Long getInitiativeId() {
        return initiativeId;
    }
    public void setInitiativeId(Long initiativeId) {
        this.initiativeId = initiativeId;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public LocalDate getTargetDate() {
        return targetDate;
    }
    public void setTargetDate(LocalDate targetDate) {
        this.targetDate = targetDate;
    }
    public Integer getAllocatedhrs() {
        return allocatedhrs;
    }
    public void setAllocatedhrs(Integer allocatedhrs) {
        this.allocatedhrs = allocatedhrs;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    
   

}
