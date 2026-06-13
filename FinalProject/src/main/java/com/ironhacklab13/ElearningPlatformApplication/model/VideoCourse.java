package com.ironhacklab13.ElearningPlatformApplication.model;
import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name = "video_courses") @PrimaryKeyJoinColumn(name = "course_id")
@Getter @Setter @NoArgsConstructor
public class VideoCourse extends Course {
    private String videoUrl;
    private Integer duration;
    private String resolution;
    public VideoCourse(String title, String description, Double price, Instructor instructor,
                       String videoUrl, Integer duration, String resolution) {
        super(null, title, description, price, instructor);
        this.videoUrl = videoUrl; this.duration = duration; this.resolution = resolution;
    }
}
