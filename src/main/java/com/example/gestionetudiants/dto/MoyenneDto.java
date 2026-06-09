package com.example.gestionetudiants.dto;
import lombok.*;
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class MoyenneDto {
    private Long etudiantId;
    private Double moyenneGenerale;
    private Integer nombreNotes;
}
