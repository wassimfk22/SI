package com.example.gestionetudiants.controller;

import com.example.gestionetudiants.dto.*;
import com.example.gestionetudiants.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/etudiants")
@RequiredArgsConstructor
public class EtudiantController {

    private final EtudiantService etudiantService;
    private final NoteService noteService;
    private final AbsenceService absenceService;

    // ===== Espace Étudiant (profil personnel) =====

    @GetMapping("/me")
    @PreAuthorize("hasRole('ETUDIANT')")
    public ResponseEntity<EtudiantDto> myProfile(@AuthenticationPrincipal UserDetails ud) {
        return ResponseEntity.ok(etudiantService.findByLogin(ud.getUsername()));
    }

    @PutMapping("/me")
    @PreAuthorize("hasRole('ETUDIANT')")
    public ResponseEntity<EtudiantDto> updateMyProfile(@AuthenticationPrincipal UserDetails ud,
                                                       @RequestBody UpdateProfilRequest req) {
        return ResponseEntity.ok(etudiantService.updateProfil(ud.getUsername(), req));
    }

    @GetMapping("/me/notes")
    @PreAuthorize("hasRole('ETUDIANT')")
    public ResponseEntity<List<NoteDto>> myNotes(@AuthenticationPrincipal UserDetails ud) {
        return ResponseEntity.ok(noteService.findByEtudiantLogin(ud.getUsername()));
    }

    @GetMapping("/me/moyenne")
    @PreAuthorize("hasRole('ETUDIANT')")
    public ResponseEntity<MoyenneDto> myMoyenne(@AuthenticationPrincipal UserDetails ud) {
        return ResponseEntity.ok(noteService.moyenneByLogin(ud.getUsername()));
    }

    @GetMapping("/me/absences")
    @PreAuthorize("hasRole('ETUDIANT')")
    public ResponseEntity<List<AbsenceDto>> myAbsences(@AuthenticationPrincipal UserDetails ud) {
        return ResponseEntity.ok(absenceService.findByLogin(ud.getUsername()));
    }

    @GetMapping("/me/absences/count")
    @PreAuthorize("hasRole('ETUDIANT')")
    public ResponseEntity<Long> myAbsencesCount(@AuthenticationPrincipal UserDetails ud) {
        return ResponseEntity.ok(absenceService.countByLogin(ud.getUsername()));
    }

    // ===== Espace Enseignant (gestion étudiants) =====

    @GetMapping
    @PreAuthorize("hasRole('ENSEIGNANT')")
    public ResponseEntity<List<EtudiantDto>> findAll() {
        return ResponseEntity.ok(etudiantService.findAll());
    }

    @GetMapping("/search")
    @PreAuthorize("hasRole('ENSEIGNANT')")
    public ResponseEntity<List<EtudiantDto>> search(@RequestParam("q") String q) {
        return ResponseEntity.ok(etudiantService.search(q));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ENSEIGNANT')")
    public ResponseEntity<EtudiantDto> findById(@PathVariable Long id) {
        return ResponseEntity.ok(etudiantService.findById(id));
    }
}
