package com.example.Taskguard.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Taskguard.entity.TaskSubmission;

@Repository
public interface TaskSubmissionRepository extends JpaRepository<TaskSubmission, Long> {

    Page<TaskSubmission> findByTaskId(Long taskId, Pageable pageable);
    
    Page<TaskSubmission> findByContributorId(Long contributorId, Pageable pageable);
    
    Page<TaskSubmission> findByTaskIdAndContributorId(Long taskId, Long contributorId, Pageable pageable);
}
