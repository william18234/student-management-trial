package com.doxabeta.repository;

import com.doxabeta.entity.DailyHours;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DailyHoursRepository extends JpaRepository<DailyHours, Long> {

    List<DailyHours> findByStudentIdOrderByDateDesc(Long studentId);

    List<DailyHours> findAllByOrderByDateDesc();
}
