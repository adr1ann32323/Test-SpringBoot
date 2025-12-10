package com.springboot.springboot_exam.infrastructure.adapter.in.rest.controller;

import com.springboot.springboot_exam.domain.exception.EntityNotFoundException;
import com.springboot.springboot_exam.domain.model.Affiliate;
import com.springboot.springboot_exam.domain.port.in.ManageAffiliateUseCase;
import com.springboot.springboot_exam.infrastructure.adapter.in.rest.dto.affiliate.AffiliateRequest;
import com.springboot.springboot_exam.infrastructure.adapter.in.rest.dto.affiliate.AffiliateResponse;
import com.springboot.springboot_exam.infrastructure.adapter.in.rest.mapper.AffiliateRestMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

/**
 * REST Controller for affiliate management
 */
@RestController
@RequestMapping("/api/affiliates")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Affiliates", description = "Affiliate management endpoints")
@SecurityRequirement(name = "Bearer Authentication")
public class AffiliateController {

    private final ManageAffiliateUseCase affiliateUseCase;
    private final AffiliateRestMapper mapper;

    @PostMapping
    @Operation(summary = "Register a new affiliate")
    @PreAuthorize("hasAnyRole('ANALYST', 'ADMIN')")
    public ResponseEntity<AffiliateResponse> registerAffiliate(@Valid @RequestBody AffiliateRequest request) {
        log.info("Register affiliate request for document: {}", request.getDocument());

        Affiliate affiliate = mapper.toDomain(request);
        Affiliate savedAffiliate = affiliateUseCase.registerAffiliate(affiliate);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(mapper.toResponse(savedAffiliate));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update affiliate information")
    @PreAuthorize("hasAnyRole('ANALYST', 'ADMIN')")
    public ResponseEntity<AffiliateResponse> updateAffiliate(
            @PathVariable Long id,
            @Valid @RequestBody AffiliateRequest request) {
        log.info("Update affiliate request for ID: {}", id);

        Affiliate affiliate = mapper.toDomain(request);
        Affiliate updatedAffiliate = affiliateUseCase.updateAffiliate(id, affiliate);

        return ResponseEntity.ok(mapper.toResponse(updatedAffiliate));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get affiliate by ID")
    public ResponseEntity<AffiliateResponse> getAffiliate(@PathVariable Long id) {
        log.info("Get affiliate request for ID: {}", id);

        Affiliate affiliate = affiliateUseCase.findAffiliateById(id)
                .orElseThrow(() -> new EntityNotFoundException("Affiliate", id));

        return ResponseEntity.ok(mapper.toResponse(affiliate));
    }

    @GetMapping("/document/{document}")
    @Operation(summary = "Get affiliate by document")
    public ResponseEntity<AffiliateResponse> getAffiliateByDocument(@PathVariable String document) {
        log.info("Get affiliate request for document: {}", document);

        Affiliate affiliate = affiliateUseCase.findAffiliateByDocument(document)
                .orElseThrow(() -> new EntityNotFoundException("Affiliate with document " + document + " not found"));

        return ResponseEntity.ok(mapper.toResponse(affiliate));
    }
}

