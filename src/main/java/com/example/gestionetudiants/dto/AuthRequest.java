package com.example.gestionetudiants.dto;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class AuthRequest {
    @NotBlank private String login;
    @NotBlank private String password;
}
