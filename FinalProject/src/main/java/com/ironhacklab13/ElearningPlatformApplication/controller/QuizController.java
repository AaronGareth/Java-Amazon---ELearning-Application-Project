package com.ironhacklab13.ElearningPlatformApplication.controller;
import com.ironhacklab13.ElearningPlatformApplication.model.Quiz;
import com.ironhacklab13.ElearningPlatformApplication.service.QuizService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api/quizzes")
public class QuizController {
    @Autowired private QuizService quizService;
    @GetMapping("/course/{courseId}") @PreAuthorize("isAuthenticated()") public ResponseEntity<List<Quiz>> getByCourse(@PathVariable Long courseId) { return ResponseEntity.ok(quizService.findByCourse(courseId)); }
    @GetMapping("/{id}") @PreAuthorize("isAuthenticated()") public ResponseEntity<Quiz> getById(@PathVariable Long id) { return ResponseEntity.ok(quizService.findById(id)); }
    @PostMapping @PreAuthorize("hasRole('INSTRUCTOR')") public ResponseEntity<Quiz> create(@Valid @RequestBody Quiz q) { return ResponseEntity.status(HttpStatus.CREATED).body(quizService.create(q)); }
    @PutMapping("/{id}") @PreAuthorize("hasRole('INSTRUCTOR') or hasRole('ADMIN')") public ResponseEntity<Quiz> update(@PathVariable Long id, @Valid @RequestBody Quiz q) { return ResponseEntity.ok(quizService.update(id, q)); }
    @DeleteMapping("/{id}") @PreAuthorize("hasRole('ADMIN')") public ResponseEntity<Void> delete(@PathVariable Long id) { quizService.delete(id); return ResponseEntity.noContent().build(); }
}
