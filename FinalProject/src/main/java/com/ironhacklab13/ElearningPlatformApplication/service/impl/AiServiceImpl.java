package com.ironhacklab13.ElearningPlatformApplication.service.impl;
import com.ironhacklab13.ElearningPlatformApplication.dto.response.AiResponse;
import com.ironhacklab13.ElearningPlatformApplication.model.Course;
import com.ironhacklab13.ElearningPlatformApplication.model.Enrollment;
import com.ironhacklab13.ElearningPlatformApplication.repository.CourseRepository;
import com.ironhacklab13.ElearningPlatformApplication.repository.EnrollmentRepository;
import com.ironhacklab13.ElearningPlatformApplication.service.AiService;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AiServiceImpl implements AiService {
    private final ChatClient chatClient;
    @Autowired private CourseRepository courseRepository;
    @Autowired private EnrollmentRepository enrollmentRepository;

    public AiServiceImpl(ChatClient.Builder builder) { this.chatClient = builder.build(); }

    @Override
    public AiResponse recommendCourses(Long studentId, String goal) {
        List<Course> all = courseRepository.findAll();
        List<Enrollment> enrolled = enrollmentRepository.findByStudentId(studentId);
        String enrolledTitles = enrolled.stream().map(e -> e.getCourse().getTitle()).collect(Collectors.joining(", "));
        String catalogue = all.stream().map(c -> "- " + c.getTitle() + ": " + c.getDescription()).collect(Collectors.joining("\n"));
        String prompt = "You are a course advisor.\n\nAvailable courses:\n" + catalogue + "\n\nAlready enrolled: " + (enrolledTitles.isEmpty() ? "none" : enrolledTitles) + "\n\nGoal: " + (goal != null ? goal : "not specified") + "\n\nRecommend 3 courses with brief explanations. Skip already enrolled ones.";
        return new AiResponse("course-recommendation", chatClient.prompt().user(prompt).call().content());
    }

    @Override
    public AiResponse generateQuizQuestions(Long courseId, int n, String difficulty) {
        Course course = courseRepository.findById(courseId).orElseThrow(() -> new RuntimeException("Course not found: " + courseId));
        String prompt = "Create " + n + " " + difficulty + " multiple-choice questions for the course \"" + course.getTitle() + "\". Description: " + course.getDescription() + ". For each question provide 4 options (A-D), the correct answer, and a brief explanation.";
        return new AiResponse("quiz-generator", chatClient.prompt().user(prompt).call().content());
    }

    @Override
    public AiResponse askStudyAssistant(Long courseId, String question) {
        Course course = courseRepository.findById(courseId).orElseThrow(() -> new RuntimeException("Course not found: " + courseId));
        String prompt = "You are a tutor for the course \"" + course.getTitle() + "\". Description: " + course.getDescription() + ".\n\nStudent question: \"" + question + "\"\n\nAnswer helpfully. If off-topic, redirect to the course material.";
        return new AiResponse("study-assistant", chatClient.prompt().user(prompt).call().content());
    }
}
