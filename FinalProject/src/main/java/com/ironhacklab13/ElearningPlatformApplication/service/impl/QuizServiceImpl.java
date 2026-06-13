package com.ironhacklab13.ElearningPlatformApplication.service.impl;
import com.ironhacklab13.ElearningPlatformApplication.exception.ResourceNotFoundException;
import com.ironhacklab13.ElearningPlatformApplication.model.*;
import com.ironhacklab13.ElearningPlatformApplication.repository.*;
import com.ironhacklab13.ElearningPlatformApplication.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class QuizServiceImpl implements QuizService {
    @Autowired private QuizRepository quizRepository;
    @Autowired private CourseRepository courseRepository;
    @Override public List<Quiz> findByCourse(Long courseId) { courseRepository.findById(courseId).orElseThrow(() -> new ResourceNotFoundException("Course not found: " + courseId)); return quizRepository.findByCourseId(courseId); }
    @Override public Quiz findById(Long id) { return quizRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Quiz not found: " + id)); }
    @Override public Quiz create(Quiz q) { Course c = courseRepository.findById(q.getCourse().getId()).orElseThrow(() -> new ResourceNotFoundException("Course not found")); q.setCourse(c); return quizRepository.save(q); }
    @Override public Quiz update(Long id, Quiz u) { Quiz e = findById(id); e.setTitle(u.getTitle()); e.setQuestions(u.getQuestions()); e.setPassingScore(u.getPassingScore()); return quizRepository.save(e); }
    @Override public void delete(Long id) { quizRepository.delete(findById(id)); }
}
