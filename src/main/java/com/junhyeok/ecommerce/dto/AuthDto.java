package com.junhyeok.ecommerce.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

public class AuthDto {

    @Getter @AllArgsConstructor @NoArgsConstructor
    public static class SignupRequest {
        @NotBlank @Email
        private String email;
        @NotBlank
        private String password;
        @NotBlank
        private String name;
    }

    @Getter @AllArgsConstructor @NoArgsConstructor
    public static class LoginRequest {
        @NotBlank @Email
        private String email;
        @NotBlank
        private String password;
    }

    @Getter @AllArgsConstructor
    public static class TokenResponse {
        private String token;
    }
}
