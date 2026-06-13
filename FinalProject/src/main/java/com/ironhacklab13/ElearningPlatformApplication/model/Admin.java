package com.ironhacklab13.ElearningPlatformApplication.model;
import com.ironhacklab13.ElearningPlatformApplication.model.enums.Role;
import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name = "admins") @PrimaryKeyJoinColumn(name = "user_id")
@Getter @Setter @NoArgsConstructor
public class Admin extends User {
    private String permissions;
    public Admin(String name, String email, String password, String permissions) {
        super(null, name, email, password, Role.ADMIN);
        this.permissions = permissions;
    }
}
