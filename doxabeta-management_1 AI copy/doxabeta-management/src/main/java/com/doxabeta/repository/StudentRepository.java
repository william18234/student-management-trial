package com.doxabeta.repository;

import com.doxabeta.entity.Student;
import com.doxabeta.entity.StudentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findByCode(String code);

    boolean existsByCode(String code);

    @Query("SELECT s FROM Student s WHERE " +
           "(:mentorId IS NULL OR s.mentor.id = :mentorId) AND " +
           "(:cohort IS NULL OR s.cohort.name = :cohort) AND " +
           "(:status IS NULL OR s.status = :status) " +
           "ORDER BY s.id")
    List<Student> search(@Param("mentorId") Long mentorId,
                          @Param("cohort") String cohort,
                          @Param("status") StudentStatus status);

    List<Student> findByMentorIdOrderById(Long mentorId);

    List<Student> findByCohortIdOrderById(Long cohortId);
}
