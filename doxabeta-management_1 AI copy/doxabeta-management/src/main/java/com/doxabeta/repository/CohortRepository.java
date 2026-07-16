package com.doxabeta.repository;

import com.doxabeta.entity.Cohort;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CohortRepository extends JpaRepository<Cohort, Long> {

    Optional<Cohort> findByName(String name);

    boolean existsByName(String name);
}
