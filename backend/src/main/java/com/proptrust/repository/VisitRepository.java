package com.proptrust.repository;

import com.proptrust.entity.Property;
import com.proptrust.entity.User;
import com.proptrust.entity.Visit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VisitRepository extends JpaRepository<Visit, Long> {
    List<Visit> findByUserOrderByVisitDateDesc(User user);
    List<Visit> findByPropertyOrderByVisitDateDesc(Property property);

    @Query("SELECT v FROM Visit v WHERE v.property.owner = :owner ORDER BY v.visitDate DESC")
    List<Visit> findByPropertyOwner(@Param("owner") User owner);

    long countByPropertyOwner(User owner);
}
