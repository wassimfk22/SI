package com.example.gestionetudiants.mapper;

import com.example.gestionetudiants.dto.EtudiantDto;
import com.example.gestionetudiants.entity.Etudiant;
import org.springframework.stereotype.Component;

@Component
public class EtudiantMapper {
    public EtudiantDto toDto(Etudiant e) {
        if (e == null) return null;
        return EtudiantDto.builder()
                .id(e.getId()).login(e.getLogin()).nom(e.getNom()).prenom(e.getPrenom())
                .email(e.getEmail()).telephone(e.getTelephone())
                .numeroEtudiant(e.getNumeroEtudiant()).filiere(e.getFiliere()).build();
    }
}
