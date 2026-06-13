package com.ironhacklab13.ElearningPlatformApplication.service;
import com.ironhacklab13.ElearningPlatformApplication.model.Enrollment;
import java.util.List;
public interface EnrollmentService { Enrollment enroll(Long studentId, Long courseId); List<Enrollment> findByStudent(Long studentId); Enrollment updateProgress(Long id, Integer progress); void delete(Long id); }
