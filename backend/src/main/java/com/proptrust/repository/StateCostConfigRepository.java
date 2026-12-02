package com.proptrust.repository;

import com.proptrust.entity.StateCostConfig;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StateCostConfigRepository extends JpaRepository<StateCostConfig, Long> {
    Optional<StateCostConfig> findByStateNameIgnoreCase(String stateName);
}
