package com.example.Taskguard.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Taskguard.entity.ProjectMilestone;
@Repository
public interface ProjectMilestoneRepository extends JpaRepository<ProjectMilestone,Long>{


    List<ProjectMilestone> findByInitiativeId(Long initiativeId);

    void deleteByInitiativeId(Long initiativeId);
}
