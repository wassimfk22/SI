package com.example.gestionetudiants.service;

import com.example.gestionetudiants.dto.*;
import com.example.gestionetudiants.entity.*;
import com.example.gestionetudiants.entity.Module;
import com.example.gestionetudiants.exception.ResourceNotFoundException;
import com.example.gestionetudiants.mapper.NoteMapper;
import com.example.gestionetudiants.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NoteService {

    private final NoteRepository noteRepo;
    private final EtudiantRepository etudiantRepo;
    private final ModuleRepository moduleRepo;
    private final UtilisateurRepository utilisateurRepo;
    private final NoteMapper mapper;

    public List<NoteDto> findByEtudiant(Long etudiantId) {
        return noteRepo.findByEtudiantId(etudiantId).stream().map(mapper::toDto).collect(Collectors.toList());
    }

    public List<NoteDto> findByEtudiantLogin(String login) {
        Etudiant e = (Etudiant) utilisateurRepo.findByLogin(login)
                .orElseThrow(() -> new ResourceNotFoundException("Étudiant introuvable"));
        return findByEtudiant(e.getId());
    }

    public MoyenneDto moyenneByLogin(String login) {
        Etudiant e = (Etudiant) utilisateurRepo.findByLogin(login)
                .orElseThrow(() -> new ResourceNotFoundException("Étudiant introuvable"));
        List<Note> notes = noteRepo.findByEtudiantId(e.getId());
        double moy = notes.isEmpty() ? 0.0 :
                notes.stream().mapToDouble(Note::getValeur).average().orElse(0.0);
        return MoyenneDto.builder().etudiantId(e.getId()).moyenneGenerale(moy).nombreNotes(notes.size()).build();
    }

    public NoteDto create(NoteRequest req) {
        Etudiant e = etudiantRepo.findById(req.getEtudiantId())
                .orElseThrow(() -> new ResourceNotFoundException("Étudiant introuvable: " + req.getEtudiantId()));
        Module m = moduleRepo.findById(req.getModuleId())
                .orElseThrow(() -> new ResourceNotFoundException("Module introuvable: " + req.getModuleId()));
        Note n = Note.builder().valeur(req.getValeur()).etudiant(e).module(m).build();
        return mapper.toDto(noteRepo.save(n));
    }

    public NoteDto update(Long id, NoteRequest req) {
        Note n = noteRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Note introuvable: " + id));
        n.setValeur(req.getValeur());
        if (req.getEtudiantId() != null)
            n.setEtudiant(etudiantRepo.findById(req.getEtudiantId())
                    .orElseThrow(() -> new ResourceNotFoundException("Étudiant introuvable")));
        if (req.getModuleId() != null)
            n.setModule(moduleRepo.findById(req.getModuleId())
                    .orElseThrow(() -> new ResourceNotFoundException("Module introuvable")));
        return mapper.toDto(noteRepo.save(n));
    }

    public void delete(Long id) {
        if (!noteRepo.existsById(id)) throw new ResourceNotFoundException("Note introuvable: " + id);
        noteRepo.deleteById(id);
    }

    public List<NoteDto> findAll() {
        return noteRepo.findAll().stream().map(mapper::toDto).collect(Collectors.toList());
    }
}
