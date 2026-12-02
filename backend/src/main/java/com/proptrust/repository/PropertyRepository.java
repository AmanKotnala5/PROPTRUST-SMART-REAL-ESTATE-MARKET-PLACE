package com.proptrust.repository;

import com.proptrust.entity.AvailabilityStatus;
import com.proptrust.entity.Property;
import com.proptrust.entity.PropertyCategory;
import com.proptrust.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface PropertyRepository extends JpaRepository<Property, Long>, JpaSpecificationExecutor<Property> {

    List<Property> findByOwner(User owner);

    Page<Property> findByOwner(User owner, Pageable pageable);

    List<Property> findByFeaturedTrueAndAvailabilityStatus(AvailabilityStatus status);

    List<Property> findTop6ByAvailabilityStatusOrderByCreatedAtDesc(AvailabilityStatus status);

    List<Property> findByAvailabilityStatusAndExpiresAtBefore(AvailabilityStatus status, LocalDateTime dateTime);

    List<Property> findByAvailabilityStatus(AvailabilityStatus status);

    long countByAvailabilityStatus(AvailabilityStatus status);

    long countByCategory(PropertyCategory category);

    long countByDuplicateFlaggedTrue();

    @Query("SELECT p FROM Property p WHERE p.availabilityStatus = :status AND p.id != :excludeId")
    List<Property> findCandidateMatchesForDuplicateCheck(@Param("status") AvailabilityStatus status, @Param("excludeId") Long excludeId);

    List<Property> findTop10ByOrderByCreatedAtDesc();

    @Query("SELECT COUNT(p) FROM Property p JOIN p.verification v WHERE v.verificationStatus = 'VERIFIED'")
    long countVerifiedProperties();

    @Query("SELECT COUNT(p) FROM Property p JOIN p.verification v WHERE v.verificationStatus = 'PENDING_VERIFICATION'")
    long countPendingVerificationProperties();

    @Query("SELECT COUNT(p) FROM Property p JOIN p.verification v WHERE v.verificationStatus = 'REJECTED'")
    long countRejectedProperties();
}
