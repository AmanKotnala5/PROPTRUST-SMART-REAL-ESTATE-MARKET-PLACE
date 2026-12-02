package com.proptrust.repository;

import com.proptrust.entity.Favourite;
import com.proptrust.entity.Property;
import com.proptrust.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FavouriteRepository extends JpaRepository<Favourite, Long> {
    List<Favourite> findByUserOrderByCreatedAtDesc(User user);
    Optional<Favourite> findByUserAndProperty(User user, Property property);
    boolean existsByUserAndProperty(User user, Property property);
    void deleteByUserAndProperty(User user, Property property);
    long countByUser(User user);
}
