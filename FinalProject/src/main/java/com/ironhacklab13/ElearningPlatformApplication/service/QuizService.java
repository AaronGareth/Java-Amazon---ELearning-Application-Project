package com.ironhacklab13.ElearningPlatformApplication.service;
import com.ironhacklab13.ElearningPlatformApplication.model.Quiz;
import java.util.List;
public interface QuizService { List<Quiz> findByCourse(Long courseId); Quiz findById(Long id); Quiz create(Quiz q); Quiz update(Long id, Quiz q); void delete(Long id); }
