package com.springboot.springboot_exam.infrastructure.adapter.in.rest.dto.affiliate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * DTO for affiliate response
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AffiliateResponse {
    private Long id;
    private String document;
    private String name;
    private BigDecimal salary;
    private LocalDate affiliationDate;
    private String status;
}

