package com.ironhacklab13.ElearningPlatformApplication.controller;
import com.ironhacklab13.ElearningPlatformApplication.dto.request.CourseRecommendationRequest;
import com.ironhacklab13.ElearningPlatformApplication.dto.request.QuizGenerationRequest;
import com.ironhacklab13.ElearningPlatformApplication.dto.request.StudyAssistantRequest;
import com.ironhacklab13.ElearningPlatformApplication.dto.response.AiResponse;
import com.ironhacklab13.ElearningPlatformApplication.service.AiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/ai")
public class AiController {
    @Autowired private AiService aiService;
    @PostMapping("/recommend") @PreAuthorize("hasRole('STUDENT')") public ResponseEntity<AiResponse> recommend(@RequestBody CourseRecommendationRequest r) { return ResponseEntity.ok(aiService.recommendCourses(r.getStudentId(), r.getLearningGoal())); }
    @PostMapping("/generate-quiz") @PreAuthorize("hasAnyRole('INSTRUCTOR','ADMIN')") public ResponseEntity<AiResponse> generateQuiz(@RequestBody QuizGenerationRequest r) { return ResponseEntity.ok(aiService.generateQuizQuestions(r.getCourseId(), r.getNumberOfQuestions() != null ? r.getNumberOfQuestions() : 5, r.getDifficulty() != null ? r.getDifficulty() : "medium")); }
    @PostMapping("/study-assistant") @PreAuthorize("hasRole('STUDENT')") public ResponseEntity<AiResponse> studyAssistant(@RequestBody StudyAssistantRequest r) { return ResponseEntity.ok(aiService.askStudyAssistant(r.getCourseId(), r.getQuestion())); }
}
