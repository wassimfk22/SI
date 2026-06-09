package com.example.gestionetudiants.dto;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class RegisterRequest {
    @NotBlank private String login;
    @NotBlank private String password;
    private String nom;
    private String prenom;
    private String email;
    private String telephone;
    @NotBlank private String role; // ETUDIANT or ENSEIGNANT
    private String numeroEtudiant;
    private String filiere;
    private String specialite;
}
