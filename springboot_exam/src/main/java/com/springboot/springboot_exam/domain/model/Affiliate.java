package com.springboot.springboot_exam.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Domain model representing an Affiliate of the cooperative.
 * This is a pure POJO without framework dependencies.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Affiliate {

    private Long id;
    private String document; // Unique identification document
    private String name;
    private BigDecimal salary;
    private LocalDate affiliationDate;
    private AffiliateStatus status;

    // Business method: Check if affiliate can request credit
    public boolean canRequestCredit() {
        return this.status == AffiliateStatus.ACTIVE;
    }

    // Business method: Check minimum seniority (in months)
    public boolean hasMinimumSeniority(int minimumMonths) {
        if (this.affiliationDate == null) {
            return false;
        }
        LocalDate minimumDate = LocalDate.now().minusMonths(minimumMonths);
        return this.affiliationDate.isBefore(minimumDate) ||
               this.affiliationDate.isEqual(minimumDate);
    }

    // Business method: Calculate maximum credit amount based on salary
    public BigDecimal calculateMaxCreditAmount(int salaryMultiplier) {
        if (this.salary == null) {
            return BigDecimal.ZERO;
        }
        return this.salary.multiply(BigDecimal.valueOf(salaryMultiplier));
    }
}

