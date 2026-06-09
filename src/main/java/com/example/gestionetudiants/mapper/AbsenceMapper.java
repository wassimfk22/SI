package com.example.gestionetudiants.mapper;

import com.example.gestionetudiants.dto.AbsenceDto;
import com.example.gestionetudiants.entity.Absence;
import org.springframework.stereotype.Component;

@Component
public class AbsenceMapper {
    public AbsenceDto toDto(Absence a) {
        if (a == null) return null;
        return AbsenceDto.builder()
                .id(a.getId()).date(a.getDate()).motif(a.getMotif()).justifiee(a.getJustifiee())
                .etudiantId(a.getEtudiant() != null ? a.getEtudiant().getId() : null)
                .etudiantNom(a.getEtudiant() != null ? a.getEtudiant().getNom() + " " + a.getEtudiant().getPrenom() : null)
                .moduleId(a.getModule() != null ? a.getModule().getId() : null)
                .moduleNom(a.getModule() != null ? a.getModule().getNom() : null)
                .build();
    }
}
