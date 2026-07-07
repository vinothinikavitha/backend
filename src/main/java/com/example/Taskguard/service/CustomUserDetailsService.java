package com.example.Taskguard.service;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.Taskguard.entity.AuthRequest;
import com.example.Taskguard.repository.AuthRequestrepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final AuthRequestrepository repo;

    public CustomUserDetailsService(AuthRequestrepository repo) {
        this.repo = repo;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        AuthRequest user = repo.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User Not Found!"));
        return User.builder()
                .username(user.getEmail())
                .password(user.getPasswordHash())
                .roles(user.getDomainRole())
                .build();
    }
}
