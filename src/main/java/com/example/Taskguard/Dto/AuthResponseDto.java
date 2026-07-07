package com.example.Taskguard.Dto;

public class AuthResponseDto {
    private String token;
    private Long id;
    private String email;
    private String fullName;
    private String domainRole;

    public AuthResponseDto() {
    }

    public AuthResponseDto(String token, Long id, String email, String fullName, String domainRole) {
        this.token = token;
        this.id = id;
        this.email = email;
        this.fullName = fullName;
        this.domainRole = domainRole;
    }

    // Getters and Setters
    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getDomainRole() {
        return domainRole;
    }

    public void setDomainRole(String domainRole) {
        this.domainRole = domainRole;
    }
}
