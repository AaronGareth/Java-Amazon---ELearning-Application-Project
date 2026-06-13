package com.ironhacklab13.ElearningPlatformApplication.dto.request;
import lombok.Data;
@Data public class QuizGenerationRequest { private Long courseId; private Integer numberOfQuestions; private String difficulty; }
