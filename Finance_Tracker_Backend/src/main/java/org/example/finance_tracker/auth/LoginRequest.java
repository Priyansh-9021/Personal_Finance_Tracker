package org.example.finance_tracker.auth;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class LoginRequest {
    @NotNull(message = "The email cannot be blank")
    private String email;
    @NotNull(message = "The password cannot be blank")
    private String password;
}
