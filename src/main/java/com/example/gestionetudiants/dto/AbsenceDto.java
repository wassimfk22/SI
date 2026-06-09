package com.example.gestionetudiants.dto;
import lombok.*;
import java.time.LocalDate;
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class AbsenceDto {
    private Long id;
    private LocalDate date;
    private String motif;
    private Boolean justifiee;
    private Long etudiantId;
    private String etudiantNom;
    private Long moduleId;
    private String moduleNom;
}
