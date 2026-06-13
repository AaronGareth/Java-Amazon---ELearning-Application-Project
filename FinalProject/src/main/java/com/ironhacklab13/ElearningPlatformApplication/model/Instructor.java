package com.ironhacklab13.ElearningPlatformApplication.model;
import com.ironhacklab13.ElearningPlatformApplication.model.enums.Role;
import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name = "instructors") @PrimaryKeyJoinColumn(name = "user_id")
@Getter @Setter @NoArgsConstructor
public class Instructor extends User {
    private String bio;
    private String expertise;
    public Instructor(String name, String email, String password, String bio, String expertise) {
        super(null, name, email, password, Role.INSTRUCTOR);
        this.bio = bio; this.expertise = expertise;
    }
}
