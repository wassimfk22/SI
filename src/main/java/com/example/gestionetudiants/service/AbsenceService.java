package com.example.gestionetudiants.service;

import com.example.gestionetudiants.dto.*;
import com.example.gestionetudiants.entity.*;
import com.example.gestionetudiants.entity.Module;
import com.example.gestionetudiants.exception.ResourceNotFoundException;
import com.example.gestionetudiants.mapper.AbsenceMapper;
import com.example.gestionetudiants.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AbsenceService {

    private final AbsenceRepository absenceRepo;
    private final EtudiantRepository etudiantRepo;
    private final ModuleRepository moduleRepo;
    private final UtilisateurRepository utilisateurRepo;
    private final AbsenceMapper mapper;

    public List<AbsenceDto> findByEtudiant(Long id) {
        return absenceRepo.findByEtudiantId(id).stream().map(mapper::toDto).collect(Collectors.toList());
    }

    public List<AbsenceDto> findByLogin(String login) {
        Etudiant e = (Etudiant) utilisateurRepo.findByLogin(login)
                .orElseThrow(() -> new ResourceNotFoundException("Étudiant introuvable"));
        return findByEtudiant(e.getId());
    }

    public long countByLogin(String login) {
        Etudiant e = (Etudiant) utilisateurRepo.findByLogin(login)
                .orElseThrow(() -> new ResourceNotFoundException("Étudiant introuvable"));
        return absenceRepo.countByEtudiantId(e.getId());
    }

    public AbsenceDto create(AbsenceRequest req) {
        Etudiant e = etudiantRepo.findById(req.getEtudiantId())
                .orElseThrow(() -> new ResourceNotFoundException("Étudiant introuvable"));
        Module m = req.getModuleId() != null ?
                moduleRepo.findById(req.getModuleId())
                        .orElseThrow(() -> new ResourceNotFoundException("Module introuvable")) : null;
        Absence a = Absence.builder().date(req.getDate()).motif(req.getMotif())
                .justifiee(Boolean.TRUE.equals(req.getJustifiee())).etudiant(e).module(m).build();
        return mapper.toDto(absenceRepo.save(a));
    }

    public AbsenceDto update(Long id, AbsenceRequest req) {
        Absence a = absenceRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Absence introuvable"));
        if (req.getDate() != null) a.setDate(req.getDate());
        a.setMotif(req.getMotif());
        if (req.getJustifiee() != null) a.setJustifiee(req.getJustifiee());
        if (req.getEtudiantId() != null)
            a.setEtudiant(etudiantRepo.findById(req.getEtudiantId())
                    .orElseThrow(() -> new ResourceNotFoundException("Étudiant introuvable")));
        if (req.getModuleId() != null)
            a.setModule(moduleRepo.findById(req.getModuleId())
                    .orElseThrow(() -> new ResourceNotFoundException("Module introuvable")));
        return mapper.toDto(absenceRepo.save(a));
    }

    public void delete(Long id) {
        if (!absenceRepo.existsById(id)) throw new ResourceNotFoundException("Absence introuvable");
        absenceRepo.deleteById(id);
    }

    public List<AbsenceDto> findAll() {
        return absenceRepo.findAll().stream().map(mapper::toDto).collect(Collectors.toList());
    }
}
