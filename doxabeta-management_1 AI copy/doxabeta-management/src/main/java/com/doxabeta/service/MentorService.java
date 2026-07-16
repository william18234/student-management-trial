package com.doxabeta.service;

import com.doxabeta.dto.MentorCreateRequest;
import com.doxabeta.dto.MentorResponse;
import com.doxabeta.dto.StudentResponse;
import com.doxabeta.entity.Mentor;
import com.doxabeta.exception.DuplicateResourceException;
import com.doxabeta.exception.ResourceNotFoundException;
import com.doxabeta.repository.MentorRepository;
import com.doxabeta.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MentorService {

    private final MentorRepository mentorRepository;
    private final StudentRepository studentRepository;

    @Transactional(readOnly = true)
    public List<MentorResponse> findAll() {
        return mentorRepository.findAll().stream().map(MentorResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public MentorResponse getById(Long id) {
        return MentorResponse.from(findMentorOrThrow(id));
    }

    @Transactional(readOnly = true)
    public List<StudentResponse> getStudents(Long mentorId) {
        findMentorOrThrow(mentorId);
        return studentRepository.findByMentorIdOrderById(mentorId).stream()
                .map(StudentResponse::from)
                .toList();
    }

    @Transactional
    public MentorResponse create(MentorCreateRequest request) {
        if (mentorRepository.existsByCode(request.code())) {
            throw new DuplicateResourceException("A mentor with code '" + request.code() + "' already exists");
        }
        Mentor mentor = new Mentor();
        mentor.setCode(request.code());
        mentor.setName(request.name());
        mentor.setEmail(request.email());
        return MentorResponse.from(mentorRepository.save(mentor));
    }

    private Mentor findMentorOrThrow(Long id) {
        return mentorRepository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.of("Mentor", id));
    }
}
