package com.springboot.springboot_exam.infrastructure.adapter.in.rest.controller;

import com.springboot.springboot_exam.domain.model.Affiliate;
import com.springboot.springboot_exam.domain.model.AffiliateStatus;
import com.springboot.springboot_exam.domain.model.CreditApplication;
import com.springboot.springboot_exam.domain.port.out.AffiliateRepositoryPort;
import com.springboot.springboot_exam.domain.port.out.CreditApplicationRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Temporary controller to insert test data
 * DELETE THIS AFTER INSERTING DATA
 */
@RestController
@RequestMapping("/api/test-data")
@RequiredArgsConstructor
public class TestDataController {

    private final AffiliateRepositoryPort affiliateRepository;
    private final CreditApplicationRepositoryPort applicationRepository;

    @GetMapping("/insert")
    public ResponseEntity<String> insertTestData() {
        try {
            StringBuilder result = new StringBuilder("Test data inserted:\n\n");

            // Check if affiliates already exist
            if (affiliateRepository.existsByDocument("1017654321")) {
                result.append("Affiliates already exist. Skipping affiliate creation.\n\n");
            } else {
                // Create test affiliates
                Affiliate affiliate1 = new Affiliate();
                affiliate1.setDocument("1017654321");
                affiliate1.setName("Juan Carlos Pérez");
                affiliate1.setSalary(BigDecimal.valueOf(5000000));
                affiliate1.setAffiliationDate(LocalDate.now().minusMonths(12));
                affiliate1.setStatus(AffiliateStatus.ACTIVE);
                affiliate1 = affiliateRepository.save(affiliate1);
                result.append("Created Affiliate 1: ").append(affiliate1.getName()).append(" (ID: ").append(affiliate1.getId()).append(")\n");

                Affiliate affiliate2 = new Affiliate();
                affiliate2.setDocument("1025874632");
                affiliate2.setName("María Fernanda López");
                affiliate2.setSalary(BigDecimal.valueOf(4000000));
                affiliate2.setAffiliationDate(LocalDate.now().minusMonths(18));
                affiliate2.setStatus(AffiliateStatus.ACTIVE);
                affiliate2 = affiliateRepository.save(affiliate2);
                result.append("Created Affiliate 2: ").append(affiliate2.getName()).append(" (ID: ").append(affiliate2.getId()).append(")\n\n");
            }

            // Get first affiliate for creating applications
            Affiliate firstAffiliate = affiliateRepository.findByDocument("1017654321")
                    .orElseThrow(() -> new RuntimeException("First affiliate not found"));

            // Create test applications
            CreditApplication app1 = new CreditApplication();
            app1.setAffiliate(firstAffiliate);
            app1.setRequestedAmount(BigDecimal.valueOf(10000000));
            app1.setTerm(36);
            app1.setProposedRate(BigDecimal.valueOf(12.5));
            app1 = applicationRepository.save(app1);
            result.append("Created Application 1 (ID: ").append(app1.getId()).append(") for ").append(firstAffiliate.getName()).append("\n");

            CreditApplication app2 = new CreditApplication();
            app2.setAffiliate(firstAffiliate);
            app2.setRequestedAmount(BigDecimal.valueOf(15000000));
            app2.setTerm(48);
            app2.setProposedRate(BigDecimal.valueOf(13.0));
            app2 = applicationRepository.save(app2);
            result.append("Created Application 2 (ID: ").append(app2.getId()).append(") for ").append(firstAffiliate.getName()).append("\n");

            result.append("\n✅ Test data inserted successfully!");
            result.append("\nYou can now evaluate applications.");

            return ResponseEntity.ok(result.toString());

        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body("Error inserting test data: " + e.getMessage());
        }
    }
}

