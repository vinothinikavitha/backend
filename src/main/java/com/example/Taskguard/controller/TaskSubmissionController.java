package com.example.Taskguard.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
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

import com.example.Taskguard.Dto.TaskSubmissionDto;
import com.example.Taskguard.service.TaskSubmissionService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/submissions")
public class TaskSubmissionController {

    private final TaskSubmissionService service;

    public TaskSubmissionController(TaskSubmissionService service) {
        this.service = service;
    }

    @PostMapping
    @PreAuthorize("hasRole('TEAM_CONTRIBUTOR')")
    public ResponseEntity<TaskSubmissionDto> create(@Valid @RequestBody TaskSubmissionDto dto) {
        return ResponseEntity.status(201).body(service.createSubmission(dto));
    }

    @PutMapping("/{id}/review")
    @PreAuthorize("hasAnyRole('PROJECT_DIRECTOR', 'PROJECT_MANAGER')")
    public ResponseEntity<TaskSubmissionDto> review(@PathVariable Long id,
            @RequestBody TaskSubmissionDto dto) {
        return ResponseEntity.ok(service.reviewSubmission(id, dto.getReviewerFeedback(), dto.getCompletionStatus()));
    }

    @GetMapping
    public ResponseEntity<Page<TaskSubmissionDto>> list(
            @RequestParam(required = false) Long taskId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            org.springframework.security.core.Authentication authentication) {
        Pageable pageable = PageRequest.of(page, size);
        String email = authentication.getName();
        boolean isContributor = authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_TEAM_CONTRIBUTOR"));
        return ResponseEntity.ok(service.listSubmissions(taskId, isContributor ? email : null, pageable));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('TEAM_CONTRIBUTOR')")
    public ResponseEntity<TaskSubmissionDto> update(@PathVariable Long id,
            @Valid @RequestBody TaskSubmissionDto dto,
            org.springframework.security.core.Authentication authentication) {
        return ResponseEntity.ok(service.updateSubmission(id, dto, authentication.getName()));
    }
}
