package com.example.Taskguard.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Taskguard.Dto.ProjectMilestoneDto;
import com.example.Taskguard.service.ProjectMilestoneService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/milestones")
public class ProjectMilestoneController {
    @Autowired
    ProjectMilestoneService service;

    @PostMapping
    @PreAuthorize("hasAnyRole('PROJECT_DIRECTOR', 'PROJECT_MANAGER')")
    public ResponseEntity<?> create(@Valid @RequestBody ProjectMilestoneDto dto) {
        return ResponseEntity.status(201).body(service.create(dto));
    }
   
    
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('PROJECT_DIRECTOR', 'PROJECT_MANAGER')")
    public ResponseEntity<?> deleteProjectMilestone(@PathVariable Long id) {

        service.deleteProjectMilestone(id);
        return ResponseEntity.noContent().build();
    }

    @org.springframework.web.bind.annotation.GetMapping("/initiative/{initiativeId}")
    @PreAuthorize("hasAnyRole('PROJECT_DIRECTOR', 'PROJECT_MANAGER', 'TEAM_CONTRIBUTOR')")
    public ResponseEntity<?> getMilestonesByInitiative(@PathVariable Long initiativeId) {
        return ResponseEntity.ok(service.getByInitiativeId(initiativeId));
    }
}
