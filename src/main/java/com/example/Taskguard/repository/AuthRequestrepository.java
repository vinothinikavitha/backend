package com.example.Taskguard.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Taskguard.entity.AuthRequest;


public interface AuthRequestrepository extends JpaRepository<AuthRequest, Long> {

    Optional<AuthRequest> findByEmail(String email);

    Page<AuthRequest> findByDomainRole(String domainRole, Pageable pageable);
}
