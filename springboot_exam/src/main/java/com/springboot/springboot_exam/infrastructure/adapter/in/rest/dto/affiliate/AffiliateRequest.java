package com.springboot.springboot_exam.infrastructure.adapter.in.rest.dto.affiliate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * DTO for creating/updating an affiliate
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AffiliateRequest {

    @NotBlank(message = "Document is required")
    private String document;

    @NotBlank(message = "Name is required")
    private String name;

    @NotNull(message = "Salary is required")
    @Positive(message = "Salary must be positive")
    private BigDecimal salary;

    @NotNull(message = "Affiliation date is required")
    private LocalDate affiliationDate;

    @NotBlank(message = "Status is required")
    private String status; // ACTIVE or INACTIVE
}

