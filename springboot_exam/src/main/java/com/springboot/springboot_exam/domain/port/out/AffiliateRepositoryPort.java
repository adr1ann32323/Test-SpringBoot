package com.springboot.springboot_exam.domain.port.out;

import com.springboot.springboot_exam.domain.model.Affiliate;

import java.util.Optional;

/**
 * Output port for affiliate persistence operations.
 * This will be implemented by JPA adapter in infrastructure layer.
 */
public interface AffiliateRepositoryPort {

    Affiliate save(Affiliate affiliate);

    Optional<Affiliate> findById(Long id);

    Optional<Affiliate> findByDocument(String document);

    boolean existsByDocument(String document);
}

