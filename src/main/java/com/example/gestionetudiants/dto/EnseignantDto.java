package com.example.gestionetudiants.dto;
import lombok.*;
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class EnseignantDto {
    private Long id;
    private String login;
    private String nom;
    private String prenom;
    private String email;
    private String telephone;
    private String specialite;
}
