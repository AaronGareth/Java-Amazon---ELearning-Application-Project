package com.ironhacklab13.ElearningPlatformApplication.service.impl;
import com.ironhacklab13.ElearningPlatformApplication.exception.ResourceNotFoundException;
import com.ironhacklab13.ElearningPlatformApplication.model.*;
import com.ironhacklab13.ElearningPlatformApplication.repository.*;
import com.ironhacklab13.ElearningPlatformApplication.service.CertificateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CertificateServiceImpl implements CertificateService {
    @Autowired private CertificateRepository certificateRepository;
    @Autowired private UserRepository userRepository;
    @Autowired private CourseRepository courseRepository;
    @Autowired private EnrollmentRepository enrollmentRepository;

    @Override public List<Certificate> findByStudent(Long studentId) { return certificateRepository.findByStudentId(studentId); }
    @Override public Certificate findById(Long id) { return certificateRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Certificate not found: " + id)); }
    @Override public Certificate findByCode(String code) { return certificateRepository.findByCertificateCode(code).orElseThrow(() -> new ResourceNotFoundException("Certificate not found: " + code)); }

    @Override
    public Certificate generate(Long studentId, Long courseId) {
        if (certificateRepository.existsByStudentIdAndCourseId(studentId, courseId))
            throw new IllegalStateException("Certificate already issued");
        Enrollment enrollment = enrollmentRepository.findByStudentIdAndCourseId(studentId, courseId)
                .orElseThrow(() -> new IllegalStateException("Student must be enrolled before receiving a certificate"));
        if (enrollment.getProgress() < 100)
            throw new IllegalStateException("Student has not completed the course (progress: " + enrollment.getProgress() + "%)");
        Student student = (Student) userRepository.findById(studentId).orElseThrow(() -> new ResourceNotFoundException("Student not found: " + studentId));
        Course course = courseRepository.findById(courseId).orElseThrow(() -> new ResourceNotFoundException("Course not found: " + courseId));
        Certificate cert = new Certificate(); cert.setStudent(student); cert.setCourse(course);
        return certificateRepository.save(cert);
    }
    @Override public void revoke(Long id) { certificateRepository.delete(findById(id)); }
}
