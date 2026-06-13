package com.ironhacklab13.ElearningPlatformApplication.model;
import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name = "text_courses") @PrimaryKeyJoinColumn(name = "course_id")
@Getter @Setter @NoArgsConstructor
public class TextCourse extends Course {
    @Column(columnDefinition = "TEXT") private String content;
    private Integer pageCount;
    private Integer readingTime;
    public TextCourse(String title, String description, Double price, Instructor instructor,
                      String content, Integer pageCount, Integer readingTime) {
        super(null, title, description, price, instructor);
        this.content = content; this.pageCount = pageCount; this.readingTime = readingTime;
    }
}
