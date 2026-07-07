package com.example.Taskguard.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.Taskguard.Dto.ProjectTaskDto;
import com.example.Taskguard.service.ProjectTaskService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/tasks")
public class ProjectTaskController {
    @Autowired
    private ProjectTaskService service;

    @PostMapping
    @PreAuthorize("hasAnyRole('PROJECT_DIRECTOR', 'PROJECT_MANAGER')")
    public ResponseEntity<ProjectTaskDto> createTask(@RequestBody ProjectTaskDto dto) {

        return ResponseEntity.ok(service.createTask(dto));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('PROJECT_DIRECTOR', 'PROJECT_MANAGER', 'TEAM_CONTRIBUTOR')")
    public ResponseEntity<List<ProjectTaskDto>> getAll(org.springframework.security.core.Authentication authentication) {
        String email = authentication.getName();
        boolean isContributor = authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_TEAM_CONTRIBUTOR"));
        
        List<ProjectTaskDto> dto;
        if (isContributor) {
            dto = service.getByAssigneeEmail(email);
        } else {
            dto = service.getAll();
        }
        return ResponseEntity.status(200).body(dto);
    }

    @GetMapping("/my-tasks")
    @PreAuthorize("hasAnyRole('PROJECT_DIRECTOR', 'PROJECT_MANAGER', 'TEAM_CONTRIBUTOR')")
    public ResponseEntity<List<ProjectTaskDto>> getMyTasks(org.springframework.security.core.Authentication authentication) {
        String email = authentication.getName();
        List<ProjectTaskDto> dto = service.getByAssigneeEmail(email);
        return ResponseEntity.status(200).body(dto);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('PROJECT_DIRECTOR', 'PROJECT_MANAGER')")
    public ResponseEntity<ProjectTaskDto> updateTask(
        @PathVariable Long id,
        @Valid @RequestBody ProjectTaskDto dto) {

    ProjectTaskDto updatedTask = service.updateTask(id, dto);

    return ResponseEntity.ok(updatedTask);
}

@PutMapping("/{taskId}/status")
    @PreAuthorize("hasAnyRole('PROJECT_DIRECTOR', 'PROJECT_MANAGER', 'TEAM_CONTRIBUTOR')")
    public String updateTaskStatus(
            @PathVariable Long taskId,
            @RequestParam String newStatus) {
        service.updateTaskStatus(taskId, newStatus);
        return "Task status updated successfully";
    }

    @PutMapping("/{taskId}/log-hours")
    @PreAuthorize("hasAnyRole('PROJECT_DIRECTOR', 'PROJECT_MANAGER', 'TEAM_CONTRIBUTOR')")
    public ResponseEntity<ProjectTaskDto> logHours(
            @PathVariable Long taskId,
            @RequestParam Integer hours) {
        return ResponseEntity.ok(service.logHours(taskId, hours));
    }

}