package com.springboot.springboot_exam.infrastructure.adapter.out.persistence;

import com.springboot.springboot_exam.AbstractIntegrationTest;
import com.springboot.springboot_exam.domain.model.Affiliate;
import com.springboot.springboot_exam.domain.model.AffiliateStatus;
import com.springboot.springboot_exam.domain.port.out.AffiliateRepositoryPort;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;

/**
 * Integration tests for Affiliate persistence with Testcontainers
 */
@Transactional
@DisplayName("Affiliate Repository Integration Tests with Testcontainers")
class AffiliateRepositoryIntegrationTest extends AbstractIntegrationTest {

    @Autowired
    private AffiliateRepositoryPort affiliateRepository;

    @Test
    @DisplayName("Should save and retrieve affiliate successfully")
    void shouldSaveAndRetrieveAffiliate() {
        // Given
        Affiliate affiliate = new Affiliate();
        affiliate.setDocument("9876543210");
        affiliate.setName("Test User");
        affiliate.setSalary(BigDecimal.valueOf(3000000));
        affiliate.setAffiliationDate(LocalDate.now());
        affiliate.setStatus(AffiliateStatus.ACTIVE);

        // When
        Affiliate savedAffiliate = affiliateRepository.save(affiliate);

        // Then
        assertThat(savedAffiliate.getId()).isNotNull();
        assertThat(savedAffiliate.getDocument()).isEqualTo("9876543210");

        // Retrieve
        Optional<Affiliate> retrieved = affiliateRepository.findById(savedAffiliate.getId());
        assertThat(retrieved).isPresent();
        assertThat(retrieved.get().getName()).isEqualTo("Test User");
    }

    @Test
    @DisplayName("Should find affiliate by document")
    void shouldFindAffiliateByDocument() {
        // Given
        Affiliate affiliate = new Affiliate();
        affiliate.setDocument("1234567890");
        affiliate.setName("Document Test");
        affiliate.setSalary(BigDecimal.valueOf(4000000));
        affiliate.setAffiliationDate(LocalDate.now());
        affiliate.setStatus(AffiliateStatus.ACTIVE);
        affiliateRepository.save(affiliate);

        // When
        Optional<Affiliate> found = affiliateRepository.findByDocument("1234567890");

        // Then
        assertThat(found).isPresent();
        assertThat(found.get().getName()).isEqualTo("Document Test");
    }

    @Test
    @DisplayName("Should check if document exists")
    void shouldCheckIfDocumentExists() {
        // Given
        Affiliate affiliate = new Affiliate();
        affiliate.setDocument("5555555555");
        affiliate.setName("Exists Test");
        affiliate.setSalary(BigDecimal.valueOf(2500000));
        affiliate.setAffiliationDate(LocalDate.now());
        affiliate.setStatus(AffiliateStatus.ACTIVE);
        affiliateRepository.save(affiliate);

        // When & Then
        assertThat(affiliateRepository.existsByDocument("5555555555")).isTrue();
        assertThat(affiliateRepository.existsByDocument("9999999999")).isFalse();
    }

    @Test
    @DisplayName("Should update affiliate status")
    void shouldUpdateAffiliateStatus() {
        // Given
        Affiliate affiliate = new Affiliate();
        affiliate.setDocument("7777777777");
        affiliate.setName("Status Test");
        affiliate.setSalary(BigDecimal.valueOf(3500000));
        affiliate.setAffiliationDate(LocalDate.now());
        affiliate.setStatus(AffiliateStatus.ACTIVE);
        Affiliate saved = affiliateRepository.save(affiliate);

        // When
        saved.setStatus(AffiliateStatus.INACTIVE);
        affiliateRepository.save(saved);

        // Then
        Optional<Affiliate> updated = affiliateRepository.findById(saved.getId());
        assertThat(updated).isPresent();
        assertThat(updated.get().getStatus()).isEqualTo(AffiliateStatus.INACTIVE);
    }
}

