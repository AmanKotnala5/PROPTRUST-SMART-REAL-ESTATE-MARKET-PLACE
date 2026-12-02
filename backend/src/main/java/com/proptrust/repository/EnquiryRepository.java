package com.proptrust.repository;

import com.proptrust.entity.Enquiry;
import com.proptrust.entity.Property;
import com.proptrust.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EnquiryRepository extends JpaRepository<Enquiry, Long> {
    List<Enquiry> findByUserOrderByCreatedAtDesc(User user);
    List<Enquiry> findByPropertyOrderByCreatedAtDesc(Property property);

    @Query("SELECT e FROM Enquiry e WHERE e.property.owner = :owner ORDER BY e.createdAt DESC")
    List<Enquiry> findByPropertyOwner(@Param("owner") User owner);

    long countByPropertyOwner(User owner);
}
