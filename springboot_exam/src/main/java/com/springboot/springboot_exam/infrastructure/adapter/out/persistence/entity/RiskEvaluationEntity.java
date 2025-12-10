package com.springboot.springboot_exam.infrastructure.adapter.out.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * JPA Entity for Risk Evaluation persistence.
 * This is the infrastructure/adapter layer entity with JPA annotations.
 */
@Entity
@Table(name = "risk_evaluations")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RiskEvaluationEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "document", nullable = false, length = 50)
    private String document;

    @Column(name = "score", nullable = false)
    private Integer score;

    @Enumerated(EnumType.STRING)
    @Column(name = "risk_level", nullable = false, length = 20)
    private RiskLevelEntity riskLevel;

    @Column(name = "detail", columnDefinition = "TEXT")
    private String detail;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "credit_application_id", nullable = false)
    private CreditApplicationEntity creditApplication;
}

