package com.springboot.springboot_exam.infrastructure.adapter.out.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * JPA Entity for Credit Application persistence.
 * This is the infrastructure/adapter layer entity with JPA annotations.
 */
@Entity
@Table(name = "credit_applications")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreditApplicationEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "affiliate_id", nullable = false)
    private AffiliateEntity affiliate;

    @Column(name = "requested_amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal requestedAmount;

    @Column(name = "term", nullable = false)
    private Integer term;

    @Column(name = "proposed_rate", nullable = false, precision = 5, scale = 2)
    private BigDecimal proposedRate;

    @Column(name = "application_date", nullable = false)
    private LocalDate applicationDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private CreditApplicationStatusEntity status;

    @OneToOne(mappedBy = "creditApplication", cascade = CascadeType.ALL)
    private RiskEvaluationEntity riskEvaluation;
}

