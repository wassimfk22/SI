package com.example.gestionetudiants.mapper;

import com.example.gestionetudiants.dto.EnseignantDto;
import com.example.gestionetudiants.entity.Enseignant;
import org.springframework.stereotype.Component;

@Component
public class EnseignantMapper {
    public EnseignantDto toDto(Enseignant e) {
        if (e == null) return null;
        return EnseignantDto.builder()
                .id(e.getId()).login(e.getLogin()).nom(e.getNom()).prenom(e.getPrenom())
                .email(e.getEmail()).telephone(e.getTelephone()).specialite(e.getSpecialite()).build();
    }
}
