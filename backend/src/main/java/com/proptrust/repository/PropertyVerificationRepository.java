package com.proptrust.repository;

import com.proptrust.entity.Property;
import com.proptrust.entity.PropertyVerification;
import com.proptrust.entity.VerificationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PropertyVerificationRepository extends JpaRepository<PropertyVerification, Long> {
    Optional<PropertyVerification> findByProperty(Property property);
    List<PropertyVerification> findByVerificationStatus(VerificationStatus status);
    long countByVerificationStatus(VerificationStatus status);
}
