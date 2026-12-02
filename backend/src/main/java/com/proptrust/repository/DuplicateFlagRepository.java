package com.proptrust.repository;

import com.proptrust.entity.DuplicateFlag;
import com.proptrust.entity.DuplicateStatus;
import com.proptrust.entity.Property;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DuplicateFlagRepository extends JpaRepository<DuplicateFlag, Long> {
    List<DuplicateFlag> findByStatus(DuplicateStatus status);
    List<DuplicateFlag> findByNewPropertyOrMatchedProperty(Property p1, Property p2);
    long countByStatus(DuplicateStatus status);
}
