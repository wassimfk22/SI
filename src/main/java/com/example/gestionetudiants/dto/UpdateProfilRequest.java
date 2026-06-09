package com.example.gestionetudiants.dto;
import lombok.*;
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class UpdateProfilRequest {
    private String email;
    private String telephone;
}
