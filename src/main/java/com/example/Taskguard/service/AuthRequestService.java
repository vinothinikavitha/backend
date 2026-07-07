package com.example.Taskguard.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.Taskguard.Dto.AuthResponseDto;
import com.example.Taskguard.Dto.SystemAccountDto;
import com.example.Taskguard.entity.AuthRequest;
import com.example.Taskguard.exception.CapacityExceededException;
import com.example.Taskguard.exception.ResourceNotFoundException;
import com.example.Taskguard.exception.UnauthorizedActionException;
import com.example.Taskguard.repository.AuthRequestrepository;

@Service
public class AuthRequestService {

    private final AuthRequestrepository repo;
    private final PasswordEncoder encoder;
    private final JwtService jwtService;

    private static final List<String> VALID_ROLES = List.of(
            "PROJECT_DIRECTOR", "PROJECT_MANAGER", "TEAM_CONTRIBUTOR");

    public AuthRequestService(AuthRequestrepository repo, PasswordEncoder encoder, JwtService jwtService) {
        this.repo = repo;
        this.encoder = encoder;
        this.jwtService = jwtService;
    }

    // Register / Provision a new account
    public SystemAccountDto provisionAccount(SystemAccountDto dto) {
        // Check email uniqueness
        if (repo.findByEmail(dto.getEmail()).isPresent()) {
            throw new CapacityExceededException("Email is already claimed");
        }

        // Validate domain role
        if (dto.getDomainRole() == null || !VALID_ROLES.contains(dto.getDomainRole())) {
            throw new UnauthorizedActionException("Invalid domain role. Must be one of: " + VALID_ROLES);
        }

        AuthRequest account = new AuthRequest();
        account.setEmail(dto.getEmail());
        account.setPasswordHash(encoder.encode(dto.getPassword()));
        account.setFullName(dto.getFullName());
        account.setDomainRole(dto.getDomainRole());
        account.setIsActive(true);

        repo.save(account);

        return mapToDto(account);
    }

    // Authenticate and return JWT token with user info
    public AuthResponseDto authenticate(String email, String password) {
        AuthRequest account = repo.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found for email: " + email));

        if (!encoder.matches(password, account.getPasswordHash())) {
            throw new UnauthorizedActionException("Invalid password");
        }

        if (account.getIsActive() == null || !account.getIsActive()) {
            throw new UnauthorizedActionException("ACCESS_REVOKED: Your account has been deactivated");
        }

        String token = jwtService.generateToken(account);

        return new AuthResponseDto(
                token,
                account.getId(),
                account.getEmail(),
                account.getFullName(),
                account.getDomainRole());
    }

    // Toggle account active status
    public SystemAccountDto toggleAccountStatus(Long id) {
        AuthRequest account = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found with id: " + id));

        account.setIsActive(!account.getIsActive());
        repo.save(account);

        return mapToDto(account);
    }

    // List accounts with optional role filter and pagination
    public Page<SystemAccountDto> listAccounts(String role, Pageable pageable) {
        Page<AuthRequest> accounts;

        if (role == null || role.isEmpty() || role.equalsIgnoreCase("ALL")) {
            accounts = repo.findAll(pageable);
        } else {
            accounts = repo.findByDomainRole(role, pageable);
        }

        return accounts.map(this::mapToDto);
    }

    // Get single account by ID
    public SystemAccountDto getAccountById(Long id) {
        AuthRequest account = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found with id: " + id));
        return mapToDto(account);
    }

    // Update account details
    public SystemAccountDto updateAccount(Long id, SystemAccountDto dto) {
        AuthRequest account = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found with id: " + id));

        if (dto.getFullName() != null) {
            account.setFullName(dto.getFullName());
        }
        if (dto.getEmail() != null) {
            account.setEmail(dto.getEmail());
        }
        if (dto.getDomainRole() != null) {
            if (!VALID_ROLES.contains(dto.getDomainRole())) {
                throw new UnauthorizedActionException("Invalid domain role");
            }
            account.setDomainRole(dto.getDomainRole());
        }
        if (dto.getPassword() != null && !dto.getPassword().isEmpty()) {
            account.setPasswordHash(encoder.encode(dto.getPassword()));
        }

        repo.save(account);
        return mapToDto(account);
    }

    // Delete account
    public void deleteAccount(Long id) {
        if (!repo.existsById(id)) {
            throw new ResourceNotFoundException("Account not found with id: " + id);
        }
        repo.deleteById(id);
    }

    // Helper: map entity to DTO (never expose password hash)
    private SystemAccountDto mapToDto(AuthRequest account) {
        SystemAccountDto dto = new SystemAccountDto();
        dto.setId(account.getId());
        dto.setEmail(account.getEmail());
        dto.setFullName(account.getFullName());
        dto.setDomainRole(account.getDomainRole());
        dto.setIsActive(account.getIsActive());
        return dto;
    }
}