package com.example.Taskguard.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Taskguard.entity.ProjectInitiative;

@Repository
public interface ProjectInitiativeRepository extends JpaRepository<ProjectInitiative,Long>{

   public boolean existsByProjectCode(String projectcode); 
}
    



    

