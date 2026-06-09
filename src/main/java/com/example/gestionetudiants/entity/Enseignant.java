package com.example.gestionetudiants.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "enseignants")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Enseignant extends Utilisateur {
    private String specialite;
}
