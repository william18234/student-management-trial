package com.doxabeta.service;

import com.doxabeta.dto.ReviewCreateRequest;
import com.doxabeta.dto.ReviewResponse;
import com.doxabeta.entity.Mentor;
import com.doxabeta.entity.Review;
import com.doxabeta.entity.ReviewStatus;
import com.doxabeta.entity.Student;
import com.doxabeta.exception.ResourceNotFoundException;
import com.doxabeta.repository.MentorRepository;
import com.doxabeta.repository.ReviewRepository;
import com.doxabeta.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final StudentRepository studentRepository;
    private final MentorRepository mentorRepository;

    @Transactional(readOnly = true)
    public List<ReviewResponse> findByStudent(Long studentId) {
        List<Review> results = studentId != null
                ? reviewRepository.findByStudentIdOrderByReviewDateDesc(studentId)
                : reviewRepository.findAllByOrderByReviewDateDesc();
        return results.stream().map(ReviewResponse::from).toList();
    }

    @Transactional
    public ReviewResponse create(ReviewCreateRequest request) {
        Student student = studentRepository.findById(request.studentId())
                .orElseThrow(() -> ResourceNotFoundException.of("Student", request.studentId()));
        Mentor mentor = mentorRepository.findById(request.mentorId())
                .orElseThrow(() -> ResourceNotFoundException.of("Mentor", request.mentorId()));
        Review review = new Review();
        review.setStudent(student);
        review.setMentor(mentor);
        review.setReviewDate(request.reviewDate());
        review.setScore(request.score());
        review.setLearningOutcomes(request.learningOutcomes());
        review.setNotes(request.notes());
        review.setNextSteps(request.nextSteps());
        review.setStatus(request.status() != null ? request.status() : ReviewStatus.DRAFT);
        return ReviewResponse.from(reviewRepository.save(review));
    }
}
