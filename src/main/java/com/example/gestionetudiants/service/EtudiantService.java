package com.example.gestionetudiants.service;

import com.example.gestionetudiants.dto.*;
import com.example.gestionetudiants.entity.Etudiant;
import com.example.gestionetudiants.exception.ResourceNotFoundException;
import com.example.gestionetudiants.mapper.EtudiantMapper;
import com.example.gestionetudiants.repository.EtudiantRepository;
import com.example.gestionetudiants.repository.UtilisateurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EtudiantService {

    private final EtudiantRepository etudiantRepo;
    private final UtilisateurRepository utilisateurRepo;
    private final EtudiantMapper mapper;

    public List<EtudiantDto> findAll() {
        return etudiantRepo.findAll().stream().map(mapper::toDto).collect(Collectors.toList());
    }

    public List<EtudiantDto> search(String q) {
        return etudiantRepo
                .findByNomContainingIgnoreCaseOrPrenomContainingIgnoreCaseOrNumeroEtudiantContainingIgnoreCase(q, q, q)
                .stream().map(mapper::toDto).collect(Collectors.toList());
    }

    public EtudiantDto findById(Long id) {
        return mapper.toDto(etudiantRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Étudiant introuvable: " + id)));
    }

    public EtudiantDto findByLogin(String login) {
        Etudiant e = (Etudiant) utilisateurRepo.findByLogin(login)
                .orElseThrow(() -> new ResourceNotFoundException("Étudiant introuvable"));
        return mapper.toDto(e);
    }

    public EtudiantDto updateProfil(String login, UpdateProfilRequest req) {
        Etudiant e = (Etudiant) utilisateurRepo.findByLogin(login)
                .orElseThrow(() -> new ResourceNotFoundException("Étudiant introuvable"));
        if (req.getEmail() != null) e.setEmail(req.getEmail());
        if (req.getTelephone() != null) e.setTelephone(req.getTelephone());
        return mapper.toDto(etudiantRepo.save(e));
    }
}
