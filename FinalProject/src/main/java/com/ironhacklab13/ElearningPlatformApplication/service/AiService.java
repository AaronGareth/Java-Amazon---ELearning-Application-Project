package com.ironhacklab13.ElearningPlatformApplication.service;
import com.ironhacklab13.ElearningPlatformApplication.dto.response.AiResponse;
public interface AiService { AiResponse recommendCourses(Long studentId, String goal); AiResponse generateQuizQuestions(Long courseId, int n, String difficulty); AiResponse askStudyAssistant(Long courseId, String question); }
