package com.example.Taskguard.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Taskguard.Dto.AuthResponseDto;
import com.example.Taskguard.Dto.SystemAccountDto;
import com.example.Taskguard.service.AuthRequestService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthRequestService service;

    @org.springframework.beans.factory.annotation.Autowired
    private com.example.Taskguard.repository.AuthRequestrepository accountRepo;

    @org.springframework.beans.factory.annotation.Autowired
    private com.example.Taskguard.repository.ProjectTaskRepository taskRepo;

    public AuthController(AuthRequestService service) {
        this.service = service;
    }

    @org.springframework.web.bind.annotation.GetMapping("/db-inspect")
    public ResponseEntity<java.util.Map<String, Object>> dbInspect() {
        java.util.Map<String, Object> map = new java.util.HashMap<>();
        map.put("users", accountRepo.findAll());
        map.put("tasks", taskRepo.findAll());
        return ResponseEntity.ok(map);
    }

    @PostMapping("/register")
    public ResponseEntity<SystemAccountDto> register(@RequestBody SystemAccountDto dto) {
        SystemAccountDto result = service.provisionAccount(dto);
        return ResponseEntity.status(201).body(result);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDto> login(@RequestBody LoginRequest request) {
        AuthResponseDto response = service.authenticate(request.getEmail(), request.getPassword());
        return ResponseEntity.ok(response);
    }

    // Simple inner class for login request
    public static class LoginRequest {
        private String email;
        private String password;

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getPassword() {
            return password;
        }

        public void setPassword(String password) {
            this.password = password;
        }
    }
}
