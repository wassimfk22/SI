package com.example.gestionetudiants.dto;
import lombok.*;
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ModuleDto {
    private Long id;
    private String nom;
    private String code;
    private Integer coefficient;
}
