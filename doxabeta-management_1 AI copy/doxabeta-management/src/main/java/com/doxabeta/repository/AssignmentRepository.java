package com.doxabeta.repository;

import com.doxabeta.entity.Assignment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AssignmentRepository extends JpaRepository<Assignment, Long> {

    List<Assignment> findByStudentIdOrderBySubmittedAtDesc(Long studentId);

    List<Assignment> findAllByOrderBySubmittedAtDesc();
}
