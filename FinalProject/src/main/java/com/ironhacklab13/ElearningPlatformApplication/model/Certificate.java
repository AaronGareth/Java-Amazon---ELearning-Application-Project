package com.ironhacklab13.ElearningPlatformApplication.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "certificates")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Certificate {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "student_id", nullable = false)
    @JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
    private Student student;

    @ManyToOne
    @JoinColumn(name = "course_id", nullable = false)
    @JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
    private Course course;

    @Column(nullable = false)
    private LocalDate issuedAt;

    @Column(nullable = false, unique = true)
    private String certificateCode;

    @PrePersist
    protected void onIssue() {
        this.issuedAt = LocalDate.now();
        this.certificateCode = UUID.randomUUID().toString().toUpperCase().substring(0, 12);
    }
}
