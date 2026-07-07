package com.example.Taskguard.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Taskguard.Dto.ProjectTaskDto;
import com.example.Taskguard.entity.ProjectTask;
import com.example.Taskguard.exception.CapacityExceededException;
import com.example.Taskguard.exception.ResourceNotFoundException;
import com.example.Taskguard.repository.ProjectInitiativeRepository;
import com.example.Taskguard.repository.ProjectTaskRepository;

@Service
public class ProjectTaskService {

    @Autowired
    private ProjectTaskRepository repository;

    @Autowired
    private ProjectInitiativeRepository initiativeRepository;

    @Autowired
    private com.example.Taskguard.repository.AuthRequestrepository accountRepository;

    public List<ProjectTaskDto> getByAssigneeEmail(String email) {
        com.example.Taskguard.entity.AuthRequest user = accountRepository.findByEmail(email).orElse(null);
        if (user == null) {
            return new ArrayList<>();
        }
        
        List<ProjectTask> tasks = repository.findByAssigneeId(user.getId());
        List<ProjectTaskDto> dtto = new ArrayList<>();

        for (ProjectTask pro : tasks) {
            ProjectTaskDto dto = new ProjectTaskDto();
            dto.setId(pro.getId());
            dto.setTaskCode(pro.getTaskCode());
            dto.setTitle(pro.getTitle());
            dto.setDescription(pro.getDescription());
            dto.setInitiativeId(pro.getInitiativeId());
            dto.setMilestoneId(pro.getMilestoneId());
            dto.setAsigneeId(pro.getAssigneeId());
            dto.setPriority(pro.getPriority());
            dto.setEstimatedHours(pro.getEstimatedHours());
            dto.setLoggedHours(pro.getLoggedHours());
            dto.setDueDate(pro.getDueDate());
            dto.setStatus(pro.getStatus());
            dtto.add(dto);
        }

        return dtto;
    }

    public ProjectTaskDto createTask(ProjectTaskDto dto) {

        if (repository.findByTaskCode(dto.getTaskCode()).isPresent()) {
            throw new CapacityExceededException("Task Code already exists");
        }

        if (!initiativeRepository.existsById(dto.getInitiativeId())) {
            throw new ResourceNotFoundException("Initiative not found");
        }

        ProjectTask task = new ProjectTask();

        task.setTaskCode(dto.getTaskCode());
        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setInitiativeId(dto.getInitiativeId());
        task.setMilestoneId(dto.getMilestoneId());
        task.setAssigneeId(dto.getAsigneeId());
        task.setDueDate(dto.getDueDate());
        task.setLoggedHours(dto.getLoggedHours() != null ? dto.getLoggedHours() : 0);
        task.setPriority(dto.getPriority().toUpperCase());
        task.setEstimatedHours(dto.getEstimatedHours());

        if (dto.getStatus() == null || dto.getStatus().isEmpty()) {
            task.setStatus("PENDING");
        } else {
            task.setStatus(dto.getStatus());
        }

        repository.save(task);
        dto.setId(task.getId());

        return dto;
    }

    public List<ProjectTaskDto> getAll() {

        List<ProjectTask> tasks = repository.findAll();
        List<ProjectTaskDto> dtto = new ArrayList<>();

        for (ProjectTask pro : tasks) {

            ProjectTaskDto dto = new ProjectTaskDto();

            dto.setId(pro.getId());
            dto.setTaskCode(pro.getTaskCode());
            dto.setTitle(pro.getTitle());
            dto.setDescription(pro.getDescription());
            dto.setInitiativeId(pro.getInitiativeId());
            dto.setMilestoneId(pro.getMilestoneId());
            dto.setAsigneeId(pro.getAssigneeId());
            dto.setPriority(pro.getPriority());
            dto.setEstimatedHours(pro.getEstimatedHours());
            dto.setLoggedHours(pro.getLoggedHours());
            dto.setDueDate(pro.getDueDate());
            dto.setStatus(pro.getStatus());

            dtto.add(dto);
        }

        return dtto;
    }

    public ProjectTaskDto updateTask(Long id, ProjectTaskDto dto) {
        ProjectTask task = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + id));

        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setPriority(dto.getPriority());
        task.setEstimatedHours(dto.getEstimatedHours());
        task.setStatus(dto.getStatus());
        task.setDueDate(dto.getDueDate());
        if (dto.getLoggedHours() != null) {
            task.setLoggedHours(dto.getLoggedHours());
        }
        task.setAssigneeId(dto.getAsigneeId());
        task.setInitiativeId(dto.getInitiativeId());
        task.setMilestoneId(dto.getMilestoneId());

        repository.save(task);

        dto.setId(task.getId());
        return dto;
    }

    public String updateTaskStatus(Long taskId, String newStatus) {

        ProjectTask task = repository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + taskId));

        task.setStatus(newStatus);
        repository.save(task);
        return "Status updated";
    }

    public ProjectTaskDto logHours(Long taskId, Integer hours) {
        ProjectTask task = repository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + taskId));
        task.setLoggedHours((task.getLoggedHours() != null ? task.getLoggedHours() : 0) + hours);
        repository.save(task);

        ProjectTaskDto dto = new ProjectTaskDto();
        dto.setId(task.getId());
        dto.setTaskCode(task.getTaskCode());
        dto.setTitle(task.getTitle());
        dto.setDescription(task.getDescription());
        dto.setInitiativeId(task.getInitiativeId());
        dto.setMilestoneId(task.getMilestoneId());
        dto.setAsigneeId(task.getAssigneeId());
        dto.setPriority(task.getPriority());
        dto.setEstimatedHours(task.getEstimatedHours());
        dto.setLoggedHours(task.getLoggedHours());
        dto.setDueDate(task.getDueDate());
        dto.setStatus(task.getStatus());
        return dto;
    }
}
