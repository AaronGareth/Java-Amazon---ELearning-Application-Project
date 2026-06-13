package com.ironhacklab13.ElearningPlatformApplication.service.impl;

import com.ironhacklab13.ElearningPlatformApplication.exception.ResourceNotFoundException;
import com.ironhacklab13.ElearningPlatformApplication.model.*;
import com.ironhacklab13.ElearningPlatformApplication.repository.*;
import com.ironhacklab13.ElearningPlatformApplication.service.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnrollmentServiceImpl implements EnrollmentService {
    @Autowired
    private EnrollmentRepository enrollmentRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private CourseRepository courseRepository;

    @Override
    public Enrollment enroll(Long studentId, Long courseId) {
        if (enrollmentRepository.existsByStudentIdAndCourseId(studentId, courseId))
            throw new IllegalStateException("Student is already enrolled in this course");
        Student student = (Student) userRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found: " + studentId));
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found: " + courseId));
        Enrollment e = new Enrollment();
        e.setStudent(student);
        e.setCourse(course);
        e.setProgress(0);
        return enrollmentRepository.save(e);
    }

    @Override
    public List<Enrollment> findByStudent(Long studentId) {
        return enrollmentRepository.findByStudentId(studentId);
    }

    @Override
    public Enrollment updateProgress(Long id, Integer progress) {
        if (progress < 0 || progress > 100) {
            throw new IllegalArgumentException("Progress must be between 0 and 100");
        }
        Enrollment e = enrollmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Enrollment not found: " + id));
        e.setProgress(progress);
        return enrollmentRepository.save(e);
    }

    @Override
    public void delete(Long id) {
        enrollmentRepository.delete(enrollmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Enrollment not found: " + id)));
    }
}
