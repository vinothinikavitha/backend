package com.example.Taskguard.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.Taskguard.Dto.SystemAccountDto;
import com.example.Taskguard.service.AuthRequestService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/accounts")
public class SystemAccountController {

    private final AuthRequestService service;

    public SystemAccountController(AuthRequestService service) {
        this.service = service;
    }

    @PostMapping("/provision")
    @PreAuthorize("hasRole('PROJECT_DIRECTOR')")
    public ResponseEntity<SystemAccountDto> provision(@Valid @RequestBody SystemAccountDto dto) {
        return ResponseEntity.status(201).body(service.provisionAccount(dto));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('PROJECT_DIRECTOR', 'PROJECT_MANAGER')")
    public ResponseEntity<SystemAccountDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getAccountById(id));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('PROJECT_DIRECTOR', 'PROJECT_MANAGER')")
    public ResponseEntity<Page<SystemAccountDto>> listAccounts(
            @RequestParam(defaultValue = "ALL") String role,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        return ResponseEntity.ok(service.listAccounts(role, pageable));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('PROJECT_DIRECTOR')")
    public ResponseEntity<SystemAccountDto> update(@PathVariable Long id,
            @Valid @RequestBody SystemAccountDto dto) {
        return ResponseEntity.ok(service.updateAccount(id, dto));
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasRole('PROJECT_DIRECTOR')")
    public ResponseEntity<SystemAccountDto> toggleStatus(@PathVariable Long id) {
        return ResponseEntity.ok(service.toggleAccountStatus(id));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('PROJECT_DIRECTOR')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteAccount(id);
        return ResponseEntity.noContent().build();
    }
}
