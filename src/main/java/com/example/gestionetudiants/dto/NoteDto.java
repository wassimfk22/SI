package com.example.gestionetudiants.dto;
import lombok.*;
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class NoteDto {
    private Long id;
    private Double valeur;
    private Long etudiantId;
    private String etudiantNom;
    private Long moduleId;
    private String moduleNom;
}
