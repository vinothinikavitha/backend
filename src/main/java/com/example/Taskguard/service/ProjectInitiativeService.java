package com.example.Taskguard.service;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Taskguard.Dto.ProjectInitiativeDTO;
import com.example.Taskguard.entity.ProjectInitiative;
import com.example.Taskguard.exception.ProjectCodeAlreadyExistsException;

import com.example.Taskguard.exception.ResourceNotFoundException;
import com.example.Taskguard.repository.ProjectInitiativeRepository;


@Service
public class ProjectInitiativeService {

    @Autowired
    ProjectInitiativeRepository repo;

  
    public ProjectInitiativeDTO addInitiative(ProjectInitiativeDTO dto) {

        if (repo.existsByProjectCode(dto.getProjectCode())) {
            throw new ProjectCodeAlreadyExistsException("Project code already exists");
           
        }


        ProjectInitiative p = new ProjectInitiative();

        p.setId(dto.getId());
        p.setProjectCode(dto.getProjectCode());
        p.setTitle(dto.getTitle());
        p.setDescription(dto.getDescription());
        p.setBudgetAllocated(dto.getBudgetAllocated());
        p.setBudgetConsumed(dto.getBudgetConsumed());
        p.setStartDate(dto.getStartDate());
        p.setTargetEndDate(dto.getTargetEndDate());
        p.setStatus(dto.getStatus());
    

        repo.save(p);

        ProjectInitiativeDTO result = new ProjectInitiativeDTO(
                p.getProjectCode(),
                p.getTitle(),
                p.getDescription(),
                p.getBudgetAllocated(),
                p.getBudgetConsumed(),
                p.getStartDate(),
                p.getTargetEndDate(),
                p.getStatus());
        result.setId(p.getId());
        return result;
    }

    public ProjectInitiativeDTO getInitiativeById(Long id) {

        ProjectInitiative p = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Initiative Not Found"));

        ProjectInitiativeDTO dto = new ProjectInitiativeDTO(
                p.getProjectCode(),
                p.getTitle(),
                p.getDescription(),
                p.getBudgetAllocated(),
                p.getBudgetConsumed(),
                p.getStartDate(),
                p.getTargetEndDate(),
                p.getStatus());
        dto.setId(p.getId());

        return dto;
    }

public List<ProjectInitiativeDTO> getAllInitiatives() {

    List<ProjectInitiative> initiatives = repo.findAll();

    List<ProjectInitiativeDTO> dto = new ArrayList<>();

    for (ProjectInitiative p : initiatives) {

        ProjectInitiativeDTO projectDto = new ProjectInitiativeDTO(
                p.getProjectCode(),
                p.getTitle(),
                p.getDescription(),
                p.getBudgetAllocated(),
                p.getBudgetConsumed(),
                p.getStartDate(),
                p.getTargetEndDate(),
                p.getStatus());
        projectDto.setId(p.getId());

        dto.add(projectDto);
    }

    return dto;
}
    public ProjectInitiativeDTO updateInitiative(Long id, ProjectInitiativeDTO dto) {

        ProjectInitiative p = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Initiative Not Found"));

        p.setProjectCode(dto.getProjectCode());
        p.setTitle(dto.getTitle());
        p.setDescription(dto.getDescription());
        p.setBudgetAllocated(dto.getBudgetAllocated());
        p.setBudgetConsumed(dto.getBudgetConsumed());
        p.setStartDate(dto.getStartDate());
        p.setTargetEndDate(dto.getTargetEndDate());
        p.setStatus(dto.getStatus());

        repo.save(p);

        ProjectInitiativeDTO result = new ProjectInitiativeDTO(
                p.getProjectCode(),
                p.getTitle(),
                p.getDescription(),
                p.getBudgetAllocated(),
                p.getBudgetConsumed(),
                p.getStartDate(),
                p.getTargetEndDate(),
                p.getStatus());
        result.setId(p.getId());
        return result;
    }

    public void deleteInitiative(Long id) {

        ProjectInitiative p = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Initiative Not Found"));

        repo.deleteById(id);
    }


    

 
    
}
