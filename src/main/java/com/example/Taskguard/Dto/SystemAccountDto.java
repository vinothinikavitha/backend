package com.example.Taskguard.Dto;

import com.fasterxml.jackson.annotation.JsonAlias;

public class SystemAccountDto {
    private Long id;
    private String email;
    private String password;
    
    @JsonAlias("username")
    private String fullName;
    
    @JsonAlias("role")
    private String domainRole;
    
    private Boolean isActive;

    public SystemAccountDto() {
    }

    // Getters and Setters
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

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    // Aliases to support original frontend fields
    public void setUsername(String username) {
        this.fullName = username;
    }

    public String getUsername() {
        return fullName;
    }

    public String getDomainRole() {
        return domainRole;
    }

    public void setDomainRole(String domainRole) {
        this.domainRole = domainRole;
    }

    // Aliases to support original frontend fields
    public void setRole(String role) {
        this.domainRole = role;
    }

    public String getRole() {
        return domainRole;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }
}
