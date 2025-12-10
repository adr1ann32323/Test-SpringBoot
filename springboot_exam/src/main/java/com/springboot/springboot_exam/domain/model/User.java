package com.springboot.springboot_exam.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

/**
 * Domain model representing a User for authentication and authorization.
 * This is a pure POJO without framework dependencies.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

    private Long id;
    private String username;
    private String password; // Will be encrypted in the infrastructure layer
    private String email;
    private Set<Role> roles;
    private boolean enabled;
    private Affiliate affiliate; // Link to affiliate if user is ROLE_AFILIADO

    // Constructor for registration
    public User(String username, String password, String email, Set<Role> roles) {
        this.username = username;
        this.password = password;
        this.email = email;
        this.roles = roles;
        this.enabled = true;
    }

    // Business method: Check if user has a specific role
    public boolean hasRole(Role role) {
        return this.roles != null && this.roles.contains(role);
    }

    // Business method: Check if user is an affiliate
    public boolean isAffiliate() {
        return hasRole(Role.ROLE_AFFILIATE);
    }

    // Business method: Check if user is an analyst
    public boolean isAnalyst() {
        return hasRole(Role.ROLE_ANALYST);
    }

    // Business method: Check if user is an admin
    public boolean isAdmin() {
        return hasRole(Role.ROLE_ADMIN);
    }
}

