package com.doxabeta.repository;

import com.doxabeta.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {

    List<Review> findByStudentIdOrderByReviewDateDesc(Long studentId);

    List<Review> findAllByOrderByReviewDateDesc();
}
