package com.ironhacklab13.ElearningPlatformApplication.controller;
import com.ironhacklab13.ElearningPlatformApplication.model.Enrollment;
import com.ironhacklab13.ElearningPlatformApplication.service.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api/enrollments")
public class EnrollmentController {
    @Autowired private EnrollmentService enrollmentService;
    @PostMapping @PreAuthorize("hasRole('STUDENT')") public ResponseEntity<Enrollment> enroll(@RequestParam Long studentId, @RequestParam Long courseId) { return ResponseEntity.status(HttpStatus.CREATED).body(enrollmentService.enroll(studentId, courseId)); }
    @GetMapping("/my") @PreAuthorize("hasRole('STUDENT')") public ResponseEntity<List<Enrollment>> myEnrollments(@RequestParam Long studentId) { return ResponseEntity.ok(enrollmentService.findByStudent(studentId)); }
    @PutMapping("/{id}/progress") @PreAuthorize("hasRole('STUDENT')") public ResponseEntity<Enrollment> updateProgress(@PathVariable Long id, @RequestParam Integer progress) { return ResponseEntity.ok(enrollmentService.updateProgress(id, progress)); }
    @DeleteMapping("/{id}") @PreAuthorize("hasRole('STUDENT') or hasRole('ADMIN')") public ResponseEntity<Void> unenroll(@PathVariable Long id) { enrollmentService.delete(id); return ResponseEntity.noContent().build(); }
}
