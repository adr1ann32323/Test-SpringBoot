package com.springboot.springboot_exam.infrastructure.adapter.in.rest.controller;

import com.springboot.springboot_exam.domain.exception.BusinessRuleException;
import com.springboot.springboot_exam.domain.exception.EntityNotFoundException;
import com.springboot.springboot_exam.domain.model.Affiliate;
import com.springboot.springboot_exam.domain.model.CreditApplication;
import com.springboot.springboot_exam.domain.port.in.EvaluateCreditApplicationUseCase;
import com.springboot.springboot_exam.domain.port.in.ManageAffiliateUseCase;
import com.springboot.springboot_exam.domain.port.in.ManageCreditApplicationUseCase;
import com.springboot.springboot_exam.infrastructure.adapter.in.rest.dto.application.CreditApplicationRequest;
import com.springboot.springboot_exam.infrastructure.adapter.in.rest.dto.application.CreditApplicationResponse;
import com.springboot.springboot_exam.infrastructure.adapter.in.rest.mapper.CreditApplicationRestMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * REST Controller for credit application management and evaluation
 */
@RestController
@RequestMapping("/api/applications")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Credit Applications", description = "Credit application management and evaluation endpoints")
@SecurityRequirement(name = "Bearer Authentication")
public class CreditApplicationController {

    private final ManageCreditApplicationUseCase applicationUseCase;
    private final EvaluateCreditApplicationUseCase evaluationUseCase;
    private final ManageAffiliateUseCase affiliateUseCase;
    private final CreditApplicationRestMapper mapper;

    @PostMapping
    @Operation(summary = "Register a new credit application")
    public ResponseEntity<CreditApplicationResponse> registerApplication(
            @Valid @RequestBody CreditApplicationRequest request,
            Authentication authentication) {
        log.info("Register credit application for affiliate ID: {}", request.getAffiliateId());

        // Find affiliate
        Affiliate affiliate = affiliateUseCase.findAffiliateById(request.getAffiliateId())
                .orElseThrow(() -> new BusinessRuleException("Affiliate not found"));

        // Create application
        CreditApplication application = mapper.toDomain(request);
        application.setAffiliate(affiliate);

        // Register application
        CreditApplication savedApplication = applicationUseCase.registerCreditApplication(application);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(mapper.toResponse(savedApplication));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get credit application by ID")
    public ResponseEntity<CreditApplicationResponse> getApplication(@PathVariable Long id) {
        log.info("Get credit application ID: {}", id);

        CreditApplication application = applicationUseCase.findCreditApplicationById(id)
                .orElseThrow(() -> new EntityNotFoundException("CreditApplication", id));

        return ResponseEntity.ok(mapper.toResponse(application));
    }

    @GetMapping("/affiliate/{affiliateId}")
    @Operation(summary = "Get all applications for an affiliate")
    public ResponseEntity<List<CreditApplicationResponse>> getApplicationsByAffiliate(
            @PathVariable Long affiliateId) {
        log.info("Get applications for affiliate ID: {}", affiliateId);

        List<CreditApplication> applications = applicationUseCase.findApplicationsByAffiliateId(affiliateId);
        List<CreditApplicationResponse> responses = applications.stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(responses);
    }

    @GetMapping("/pending")
    @Operation(summary = "Get all pending applications (Analysts only)")
    @PreAuthorize("hasAnyRole('ANALYST', 'ADMIN')")
    public ResponseEntity<List<CreditApplicationResponse>> getPendingApplications() {
        log.info("Get all pending applications");

        List<CreditApplication> applications = applicationUseCase.findPendingApplications();
        List<CreditApplicationResponse> responses = applications.stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(responses);
    }

    @GetMapping
    @Operation(summary = "Get all applications (Analysts and Admins only)")
    @PreAuthorize("hasAnyRole('ANALYST', 'ADMIN')")
    public ResponseEntity<List<CreditApplicationResponse>> getAllApplications() {
        log.info("Get all applications");

        List<CreditApplication> applications = applicationUseCase.findAllApplications();
        List<CreditApplicationResponse> responses = applications.stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(responses);
    }

    @PostMapping("/{id}/evaluate")
    @Operation(summary = "Evaluate a credit application (Analysts only)")
    @PreAuthorize("hasAnyRole('ANALYST', 'ADMIN')")
    public ResponseEntity<CreditApplicationResponse> evaluateApplication(@PathVariable Long id) {
        log.info("Evaluate credit application ID: {}", id);

        CreditApplication evaluatedApplication = evaluationUseCase.evaluateApplication(id);

        return ResponseEntity.ok(mapper.toResponse(evaluatedApplication));
    }
}

