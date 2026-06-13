package com.ironhacklab13.ElearningPlatformApplication.model;
import com.ironhacklab13.ElearningPlatformApplication.model.enums.Role;
import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name = "students") @PrimaryKeyJoinColumn(name = "user_id")
@Getter @Setter @NoArgsConstructor
public class Student extends User {
    public Student(String name, String email, String password) {
        super(null, name, email, password, Role.STUDENT);
    }
}
