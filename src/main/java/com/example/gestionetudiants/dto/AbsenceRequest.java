package com.example.gestionetudiants.dto;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import java.time.LocalDate;
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class AbsenceRequest {
    @NotNull private LocalDate date;
    private String motif;
    private Boolean justifiee;
    @NotNull private Long etudiantId;
    private Long moduleId;
}
