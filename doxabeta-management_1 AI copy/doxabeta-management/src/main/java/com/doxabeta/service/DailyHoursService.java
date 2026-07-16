package com.doxabeta.service;

import com.doxabeta.dto.DailyHoursCreateRequest;
import com.doxabeta.dto.DailyHoursResponse;
import com.doxabeta.entity.DailyHours;
import com.doxabeta.entity.Student;
import com.doxabeta.exception.ResourceNotFoundException;
import com.doxabeta.repository.DailyHoursRepository;
import com.doxabeta.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DailyHoursService {

    private final DailyHoursRepository dailyHoursRepository;
    private final StudentRepository studentRepository;

    @Transactional(readOnly = true)
    public List<DailyHoursResponse> findByStudent(Long studentId) {
        List<DailyHours> results = studentId != null
                ? dailyHoursRepository.findByStudentIdOrderByDateDesc(studentId)
                : dailyHoursRepository.findAllByOrderByDateDesc();
        return results.stream().map(DailyHoursResponse::from).toList();
    }

    @Transactional
    public DailyHoursResponse create(DailyHoursCreateRequest request) {
        Student student = studentRepository.findById(request.studentId())
                .orElseThrow(() -> ResourceNotFoundException.of("Student", request.studentId()));
        if (!request.timeOut().isAfter(request.timeIn())) {
            throw new IllegalArgumentException("timeOut must be after timeIn");
        }
        DailyHours entry = new DailyHours();
        entry.setStudent(student);
        entry.setDate(request.date());
        entry.setTimeIn(request.timeIn());
        entry.setTimeOut(request.timeOut());
        entry.setNotes(request.notes());
        return DailyHoursResponse.from(dailyHoursRepository.save(entry));
    }
}
