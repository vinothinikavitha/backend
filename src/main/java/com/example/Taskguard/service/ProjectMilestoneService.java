package com.example.Taskguard.service;



import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import com.example.Taskguard.Dto.ProjectMilestoneDto;
import com.example.Taskguard.entity.ProjectMilestone;
import com.example.Taskguard.exception.ResourceNotFoundException;
import com.example.Taskguard.repository.ProjectInitiativeRepository;
import com.example.Taskguard.repository.ProjectMilestoneRepository;

@Service

public class ProjectMilestoneService {
  @Autowired
  private ProjectMilestoneRepository milestoneRepository;
  @Autowired
   private ProjectInitiativeRepository initiativeRepository;
  

    public ProjectMilestoneDto create(ProjectMilestoneDto dto) {
       if(!initiativeRepository.existsById(dto.getInitiativeId()))
        {        
        throw  new ResourceNotFoundException("Initiative not found");
        }
        ProjectMilestone milestone = new ProjectMilestone();
       
       milestone.setInitiativeId(dto.getInitiativeId());
       milestone.setTitle(dto.getTitle());
       milestone.setTargetDate(dto.getTargetDate());
       milestone.setAllocatedHours(dto.getAllocatedhrs());
       milestone.setStatus(dto.getStatus());

       ProjectMilestone saved = milestoneRepository.save(milestone);
       
       ProjectMilestoneDto resultDto = new ProjectMilestoneDto();
       resultDto.setId(saved.getId());
       resultDto.setInitiativeId(saved.getInitiative());
       resultDto.setTitle(saved.getTitle());
       resultDto.setTargetDate(saved.getTargetDate());
       resultDto.setAllocatedhrs(saved.getAllocatedHours());
       resultDto.setStatus(saved.getStatus());
       return resultDto;
    }

    public void deleteProjectMilestone(Long id) {
      if(!milestoneRepository.existsById(id)){
        throw new ResourceNotFoundException("Id Not Found!!");
      }

        milestoneRepository.deleteById(id);
    }

    public java.util.List<ProjectMilestoneDto> getByInitiativeId(Long initiativeId) {
        java.util.List<com.example.Taskguard.entity.ProjectMilestone> milestones = milestoneRepository.findByInitiativeId(initiativeId);
        java.util.List<ProjectMilestoneDto> dtos = new java.util.ArrayList<>();
        for (com.example.Taskguard.entity.ProjectMilestone m : milestones) {
            ProjectMilestoneDto dto = new ProjectMilestoneDto();
            dto.setId(m.getId());
            dto.setInitiativeId(m.getInitiative());
            dto.setTitle(m.getTitle());
            dto.setTargetDate(m.getTargetDate());
            dto.setAllocatedhrs(m.getAllocatedHours());
            dto.setStatus(m.getStatus());
            dtos.add(dto);
        }
        return dtos;
    }
}