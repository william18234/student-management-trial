package com.doxabeta.repository;

import com.doxabeta.entity.Mentor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MentorRepository extends JpaRepository<Mentor, Long> {

    Optional<Mentor> findByCode(String code);

    boolean existsByCode(String code);
}
