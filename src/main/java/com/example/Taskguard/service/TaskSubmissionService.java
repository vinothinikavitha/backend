package com.example.Taskguard.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.Taskguard.Dto.TaskSubmissionDto;
import com.example.Taskguard.entity.AuthRequest;
import com.example.Taskguard.entity.ProjectTask;
import com.example.Taskguard.entity.TaskSubmission;
import com.example.Taskguard.exception.ResourceNotFoundException;
import com.example.Taskguard.repository.AuthRequestrepository;
import com.example.Taskguard.repository.ProjectTaskRepository;
import com.example.Taskguard.repository.TaskSubmissionRepository;

@Service
public class TaskSubmissionService {

    private final TaskSubmissionRepository submissionRepo;
    private final ProjectTaskRepository taskRepo;
    private final AuthRequestrepository accountRepo;

    public TaskSubmissionService(TaskSubmissionRepository submissionRepo,
            ProjectTaskRepository taskRepo,
            AuthRequestrepository accountRepo) {
        this.submissionRepo = submissionRepo;
        this.taskRepo = taskRepo;
        this.accountRepo = accountRepo;
    }

    // Create a new submission
    public TaskSubmissionDto createSubmission(TaskSubmissionDto dto) {
        ProjectTask task = taskRepo.findById(dto.getTaskId())
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + dto.getTaskId()));

        AuthRequest contributor = accountRepo.findById(dto.getContributorId())
                .orElseThrow(
                        () -> new ResourceNotFoundException("Contributor not found with id: " + dto.getContributorId()));

        TaskSubmission submission = new TaskSubmission();
        submission.setTask(task);
        submission.setContributor(contributor);
        submission.setHoursSpent(dto.getHoursSpent());
        submission.setSubmissionNotes(dto.getSubmissionNotes());
        submission.setCompletionStatus("PENDING_REVIEW");

        submissionRepo.save(submission);

        return mapToDto(submission);
    }

    // Review a submission (set feedback and status)
    public TaskSubmissionDto reviewSubmission(Long id, String reviewerFeedback, String completionStatus) {
        TaskSubmission submission = submissionRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Submission not found with id: " + id));

        submission.setReviewerFeedback(reviewerFeedback);
        submission.setCompletionStatus(completionStatus);

        submissionRepo.save(submission);

        return mapToDto(submission);
    }

    // List submissions with optional task and contributor email filters
    public Page<TaskSubmissionDto> listSubmissions(Long taskId, String contributorEmail, Pageable pageable) {
        Page<TaskSubmission> submissions;
        Long contributorId = null;
        
        if (contributorEmail != null) {
            AuthRequest contributor = accountRepo.findByEmail(contributorEmail).orElse(null);
            if (contributor != null) {
                contributorId = contributor.getId();
            }
        }

        if (taskId != null && contributorId != null) {
            submissions = submissionRepo.findByTaskIdAndContributorId(taskId, contributorId, pageable);
        } else if (taskId != null) {
            submissions = submissionRepo.findByTaskId(taskId, pageable);
        } else if (contributorId != null) {
            submissions = submissionRepo.findByContributorId(contributorId, pageable);
        } else {
            submissions = submissionRepo.findAll(pageable);
        }

        return submissions.map(this::mapToDto);
    }

    // Update a submission before review (only allowed if status is PENDING_REVIEW and contributor matches)
    public TaskSubmissionDto updateSubmission(Long id, TaskSubmissionDto dto, String email) {
        TaskSubmission submission = submissionRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Submission not found with id: " + id));

        if (!submission.getContributor().getEmail().equalsIgnoreCase(email)) {
            throw new org.springframework.security.access.AccessDeniedException("You are not authorized to update this submission.");
        }

        if (!"PENDING_REVIEW".equalsIgnoreCase(submission.getCompletionStatus())) {
            throw new IllegalStateException("Submissions can only be updated before review.");
        }

        submission.setHoursSpent(dto.getHoursSpent());
        submission.setSubmissionNotes(dto.getSubmissionNotes());
        submissionRepo.save(submission);

        return mapToDto(submission);
    }

    // Delete submission
    public void deleteSubmission(Long id) {
        if (!submissionRepo.existsById(id)) {
            throw new ResourceNotFoundException("Submission not found with id: " + id);
        }
        submissionRepo.deleteById(id);
    }

    // Map entity to DTO
    private TaskSubmissionDto mapToDto(TaskSubmission s) {
        TaskSubmissionDto dto = new TaskSubmissionDto();
        dto.setId(s.getId());
        dto.setTaskId(s.getTask().getId());
        dto.setContributorId(s.getContributor().getId());
        dto.setHoursSpent(s.getHoursSpent());
        dto.setSubmissionNotes(s.getSubmissionNotes());
        dto.setReviewerFeedback(s.getReviewerFeedback());
        dto.setCompletionStatus(s.getCompletionStatus());
        dto.setSubmittedAt(s.getSubmittedAt() != null ? s.getSubmittedAt().toString() : null);
        dto.setTaskCode(s.getTask().getTaskCode());
        dto.setContributorName(s.getContributor().getFullName());
        return dto;
    }
}
