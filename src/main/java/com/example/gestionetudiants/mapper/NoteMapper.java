package com.example.gestionetudiants.mapper;

import com.example.gestionetudiants.dto.NoteDto;
import com.example.gestionetudiants.entity.Note;
import org.springframework.stereotype.Component;

@Component
public class NoteMapper {
    public NoteDto toDto(Note n) {
        if (n == null) return null;
        return NoteDto.builder()
                .id(n.getId()).valeur(n.getValeur())
                .etudiantId(n.getEtudiant() != null ? n.getEtudiant().getId() : null)
                .etudiantNom(n.getEtudiant() != null ? n.getEtudiant().getNom() + " " + n.getEtudiant().getPrenom() : null)
                .moduleId(n.getModule() != null ? n.getModule().getId() : null)
                .moduleNom(n.getModule() != null ? n.getModule().getNom() : null)
                .build();
    }
}
