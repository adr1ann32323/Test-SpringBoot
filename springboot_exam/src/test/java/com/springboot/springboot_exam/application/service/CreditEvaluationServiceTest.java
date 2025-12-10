package com.springboot.springboot_exam.application.service;

import com.springboot.springboot_exam.domain.exception.BusinessRuleException;
import com.springboot.springboot_exam.domain.exception.EntityNotFoundException;
import com.springboot.springboot_exam.domain.model.*;
import com.springboot.springboot_exam.domain.port.out.CreditApplicationRepositoryPort;
import com.springboot.springboot_exam.domain.port.out.RiskCentralPort;
import com.springboot.springboot_exam.domain.port.out.RiskEvaluationRepositoryPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for CreditEvaluationService
 * Tests the core business logic for credit evaluation
 */
@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
@DisplayName("Credit Evaluation Service Tests")
class CreditEvaluationServiceTest {

    @Mock
    private CreditApplicationRepositoryPort applicationRepository;

    @Mock
    private RiskEvaluationRepositoryPort riskEvaluationRepository;

    @Mock
    private RiskCentralPort riskCentralPort;

    @InjectMocks
    private CreditEvaluationService evaluationService;

    private Affiliate activeAffiliate;
    private Affiliate inactiveAffiliate;
    private Affiliate recentAffiliate;
    private CreditApplication pendingApplication;
    private RiskEvaluation lowRiskEvaluation;
    private RiskEvaluation highRiskEvaluation;

    @BeforeEach
    void setUp() {
        // Active affiliate with good seniority
        activeAffiliate = new Affiliate(
                1L,
                "1017654321",
                "John Doe",
                BigDecimal.valueOf(5000000),
                LocalDate.now().minusMonths(12),
                AffiliateStatus.ACTIVE
        );

        // Inactive affiliate
        inactiveAffiliate = new Affiliate(
                2L,
                "1025874632",
                "Jane Smith",
                BigDecimal.valueOf(4000000),
                LocalDate.now().minusMonths(12),
                AffiliateStatus.INACTIVE
        );

        // Recent affiliate (less than 6 months)
        recentAffiliate = new Affiliate(
                3L,
                "1036987456",
                "Bob Johnson",
                BigDecimal.valueOf(3000000),
                LocalDate.now().minusMonths(3),
                AffiliateStatus.ACTIVE
        );

        // Pending credit application
        pendingApplication = new CreditApplication(
                1L,
                activeAffiliate,
                BigDecimal.valueOf(10000000), // 10M
                36,
                BigDecimal.valueOf(12.5),
                LocalDate.now(),
                CreditApplicationStatus.PENDING,
                null
        );

        // Low risk evaluation
        lowRiskEvaluation = new RiskEvaluation(
                "1017654321",
                750,
                RiskLevel.LOW,
                "Excellent credit history"
        );

        // High risk evaluation
        highRiskEvaluation = new RiskEvaluation(
                "1017654321",
                450,
                RiskLevel.HIGH,
                "Poor credit history"
        );
    }

    @Test
    @DisplayName("Should approve application when all conditions are met")
    void shouldApproveApplicationWhenAllConditionsMet() {
        // Given
        when(applicationRepository.findById(1L)).thenReturn(Optional.of(pendingApplication));
        when(riskCentralPort.evaluateRisk(anyString(), anyDouble(), anyInt()))
                .thenReturn(lowRiskEvaluation);
        when(riskEvaluationRepository.save(any(RiskEvaluation.class)))
                .thenReturn(lowRiskEvaluation);
        when(applicationRepository.save(any(CreditApplication.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        // When
        CreditApplication result = evaluationService.evaluateApplication(1L);

        // Then
        assertThat(result.getStatus()).isEqualTo(CreditApplicationStatus.APPROVED);
        assertThat(result.getRiskEvaluation()).isNotNull();
        verify(riskCentralPort, times(1)).evaluateRisk(anyString(), anyDouble(), anyInt());
        verify(applicationRepository, times(1)).save(any(CreditApplication.class));
    }

    @Test
    @DisplayName("Should reject application when affiliate is INACTIVE")
    void shouldRejectApplicationWhenAffiliateInactive() {
        // Given
        pendingApplication.setAffiliate(inactiveAffiliate);
        when(applicationRepository.findById(1L)).thenReturn(Optional.of(pendingApplication));
        when(applicationRepository.save(any(CreditApplication.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        // When
        CreditApplication result = evaluationService.evaluateApplication(1L);

        // Then
        assertThat(result.getStatus()).isEqualTo(CreditApplicationStatus.REJECTED);
        verify(riskCentralPort, never()).evaluateRisk(anyString(), anyDouble(), anyInt());
    }

    @Test
    @DisplayName("Should reject application when affiliate lacks minimum seniority")
    void shouldRejectApplicationWhenLacksMinimumSeniority() {
        // Given
        pendingApplication.setAffiliate(recentAffiliate);
        when(applicationRepository.findById(1L)).thenReturn(Optional.of(pendingApplication));
        when(applicationRepository.save(any(CreditApplication.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        // When
        CreditApplication result = evaluationService.evaluateApplication(1L);

        // Then
        assertThat(result.getStatus()).isEqualTo(CreditApplicationStatus.REJECTED);
        verify(riskCentralPort, never()).evaluateRisk(anyString(), anyDouble(), anyInt());
    }

    @Test
    @DisplayName("Should reject application when risk level is HIGH")
    void shouldRejectApplicationWhenRiskLevelHigh() {
        // Given
        when(applicationRepository.findById(1L)).thenReturn(Optional.of(pendingApplication));
        when(riskCentralPort.evaluateRisk(anyString(), anyDouble(), anyInt()))
                .thenReturn(highRiskEvaluation);
        when(riskEvaluationRepository.save(any(RiskEvaluation.class)))
                .thenReturn(highRiskEvaluation);
        when(applicationRepository.save(any(CreditApplication.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        // When
        CreditApplication result = evaluationService.evaluateApplication(1L);

        // Then
        assertThat(result.getStatus()).isEqualTo(CreditApplicationStatus.REJECTED);
        assertThat(result.getRiskEvaluation()).isNotNull();
        assertThat(result.getRiskEvaluation().isHighRisk()).isTrue();
    }

    @Test
    @DisplayName("Should reject application when requested amount exceeds maximum")
    void shouldRejectApplicationWhenAmountExceedsMaximum() {
        // Given
        // Affiliate salary: 5M, max credit: 50M (salary * 10)
        // Requested: 60M (exceeds limit)
        pendingApplication.setRequestedAmount(BigDecimal.valueOf(60000000));

        when(applicationRepository.findById(1L)).thenReturn(Optional.of(pendingApplication));
        when(riskCentralPort.evaluateRisk(anyString(), anyDouble(), anyInt()))
                .thenReturn(lowRiskEvaluation);
        when(riskEvaluationRepository.save(any(RiskEvaluation.class)))
                .thenReturn(lowRiskEvaluation);
        when(applicationRepository.save(any(CreditApplication.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        // When
        CreditApplication result = evaluationService.evaluateApplication(1L);

        // Then
        assertThat(result.getStatus()).isEqualTo(CreditApplicationStatus.REJECTED);
    }

    @Test
    @DisplayName("Should reject application when payment to income ratio exceeds 40%")
    void shouldRejectApplicationWhenPaymentToIncomeRatioExceeds40Percent() {
        // Given
        // Affiliate salary: 5M
        // Requested: 40M at 15% for 24 months
        // With simplified formula: (40M * 1.15) / 24 = 1,916,666 monthly
        // Ratio: 1,916,666 / 5,000,000 = 38.33% but with interest should exceed 40%
        // Let's use 45M to ensure it exceeds 40%
        pendingApplication.setRequestedAmount(BigDecimal.valueOf(45000000));
        pendingApplication.setTerm(24);
        pendingApplication.setProposedRate(BigDecimal.valueOf(15.0));

        when(applicationRepository.findById(1L)).thenReturn(Optional.of(pendingApplication));
        when(riskCentralPort.evaluateRisk(anyString(), anyDouble(), anyInt()))
                .thenReturn(lowRiskEvaluation);
        when(riskEvaluationRepository.save(any(RiskEvaluation.class)))
                .thenReturn(lowRiskEvaluation);
        when(applicationRepository.save(any(CreditApplication.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        // When
        CreditApplication result = evaluationService.evaluateApplication(1L);

        // Then
        assertThat(result.getStatus()).isEqualTo(CreditApplicationStatus.REJECTED);
    }

    @Test
    @DisplayName("Should throw exception when application not found")
    void shouldThrowExceptionWhenApplicationNotFound() {
        // Given
        when(applicationRepository.findById(999L)).thenReturn(Optional.empty());

        // When & Then
        assertThatThrownBy(() -> evaluationService.evaluateApplication(999L))
                .isInstanceOf(EntityNotFoundException.class)
                .hasMessageContaining("CreditApplication");
    }

    @Test
    @DisplayName("Should throw exception when application is not PENDING")
    void shouldThrowExceptionWhenApplicationNotPending() {
        // Given
        pendingApplication.setStatus(CreditApplicationStatus.APPROVED);
        when(applicationRepository.findById(1L)).thenReturn(Optional.of(pendingApplication));

        // When & Then
        assertThatThrownBy(() -> evaluationService.evaluateApplication(1L))
                .isInstanceOf(BusinessRuleException.class)
                .hasMessageContaining("not in PENDING status");
    }
}

