package com.example.gestionetudiants.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "absences")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Absence {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDate date;

    private String motif;
    private Boolean justifiee = false;

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "etudiant_id", nullable = false)
    private Etudiant etudiant;

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "module_id")
    private Module module;
}
