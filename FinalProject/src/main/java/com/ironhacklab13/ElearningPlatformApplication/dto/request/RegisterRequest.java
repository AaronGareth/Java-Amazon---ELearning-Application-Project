package com.ironhacklab13.ElearningPlatformApplication.dto.request;
import com.ironhacklab13.ElearningPlatformApplication.model.enums.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
@Data public class RegisterRequest {
    @NotBlank(message = "Name is required") private String name;
    @Email(message = "Must be a valid email") @NotBlank(message = "Email is required") private String email;
    @NotBlank(message = "Password is required") private String password;
    @NotNull(message = "Role is required") private Role role;
    private String bio;
    private String expertise;
}
