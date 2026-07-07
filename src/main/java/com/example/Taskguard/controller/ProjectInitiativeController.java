package com.example.Taskguard.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Taskguard.Dto.ProjectInitiativeDTO;
import com.example.Taskguard.service.ProjectInitiativeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/initiatives")
public class ProjectInitiativeController {

    @Autowired
    ProjectInitiativeService initiativeService;

   
    @PostMapping("/create")
    @PreAuthorize("hasRole('PROJECT_DIRECTOR')")
    public ResponseEntity<ProjectInitiativeDTO> addInitiative( @RequestBody ProjectInitiativeDTO dto) {
        return ResponseEntity.status(201).body(initiativeService.addInitiative(dto));
    }

    @GetMapping("/getbyid/{id}")
    @PreAuthorize("hasAnyRole('PROJECT_DIRECTOR', 'PROJECT_MANAGER', 'TEAM_CONTRIBUTOR')")
    public ResponseEntity<ProjectInitiativeDTO> getInitiativeById(@PathVariable Long id) {
        return ResponseEntity.status(200).body(initiativeService.getInitiativeById(id));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('PROJECT_DIRECTOR', 'PROJECT_MANAGER', 'TEAM_CONTRIBUTOR')")
    public ResponseEntity<List<ProjectInitiativeDTO>> getAllInitiatives()
     {

    List<ProjectInitiativeDTO> dto = initiativeService.getAllInitiatives();
    return ResponseEntity.status(200).body(dto);
    }

    

    
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('PROJECT_DIRECTOR')")
    public ResponseEntity<ProjectInitiativeDTO> updateInitiative(@PathVariable Long id,

            @Valid @RequestBody ProjectInitiativeDTO dto) {

        return ResponseEntity.status(200).body(initiativeService.updateInitiative(id, dto));
    }


    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('PROJECT_DIRECTOR')")
    public ResponseEntity<Void> deleteInitiative(@PathVariable Long id) {

        initiativeService.deleteInitiative(id);
        return ResponseEntity.noContent().build();
    }
}
