package com.example.gestionetudiants.dto;
import jakarta.validation.constraints.*;
import lombok.*;
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class NoteRequest {
    @NotNull @DecimalMin("0.0") @DecimalMax("20.0")
    private Double valeur;
    @NotNull private Long etudiantId;
    @NotNull private Long moduleId;
}
