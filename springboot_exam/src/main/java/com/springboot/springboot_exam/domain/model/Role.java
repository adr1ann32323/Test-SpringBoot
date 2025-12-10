package com.springboot.springboot_exam.domain.model;

/**
 * Enum representing user roles in the system.
 */
public enum Role {
    ROLE_AFFILIATE,   // Affiliate - can only see their own applications
    ROLE_ANALYST,     // Analyst - can evaluate pending applications
    ROLE_ADMIN        // Admin - full access to the system
}

