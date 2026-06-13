package com.ironhacklab13.ElearningPlatformApplication.controller;
import com.ironhacklab13.ElearningPlatformApplication.model.Certificate;
import com.ironhacklab13.ElearningPlatformApplication.service.CertificateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api/certificates")
public class CertificateController {
    @Autowired private CertificateService certificateService;
    @GetMapping("/my") @PreAuthorize("hasRole('STUDENT')") public ResponseEntity<List<Certificate>> getMy(@RequestParam Long studentId) { return ResponseEntity.ok(certificateService.findByStudent(studentId)); }
    @GetMapping("/{id}") @PreAuthorize("isAuthenticated()") public ResponseEntity<Certificate> getById(@PathVariable Long id) { return ResponseEntity.ok(certificateService.findById(id)); }
    @GetMapping("/verify/{code}") public ResponseEntity<Certificate> verify(@PathVariable String code) { return ResponseEntity.ok(certificateService.findByCode(code)); }
    @PostMapping("/generate") @PreAuthorize("hasRole('ADMIN')") public ResponseEntity<Certificate> generate(@RequestParam Long studentId, @RequestParam Long courseId) { return ResponseEntity.status(HttpStatus.CREATED).body(certificateService.generate(studentId, courseId)); }
    @DeleteMapping("/{id}") @PreAuthorize("hasRole('ADMIN')") public ResponseEntity<Void> revoke(@PathVariable Long id) { certificateService.revoke(id); return ResponseEntity.noContent().build(); }
}
