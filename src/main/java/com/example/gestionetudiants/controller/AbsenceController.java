package com.example.gestionetudiants.controller;

import com.example.gestionetudiants.dto.*;
import com.example.gestionetudiants.service.AbsenceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/absences")
@RequiredArgsConstructor
//@PreAuthorize("hasRole('ENSEIGNANT')")
public class AbsenceController {

    private final AbsenceService absenceService;

    @GetMapping
    public ResponseEntity<List<AbsenceDto>> findAll() { return ResponseEntity.ok(absenceService.findAll()); }

    @GetMapping("/etudiant/{etudiantId}")
    public ResponseEntity<List<AbsenceDto>> findByEtudiant(@PathVariable Long etudiantId) {
        return ResponseEntity.ok(absenceService.findByEtudiant(etudiantId));
    }

    @PostMapping
    public ResponseEntity<AbsenceDto> create(@Valid @RequestBody AbsenceRequest req) {
        return ResponseEntity.ok(absenceService.create(req));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AbsenceDto> update(@PathVariable Long id, @Valid @RequestBody AbsenceRequest req) {
        return ResponseEntity.ok(absenceService.update(id, req));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        absenceService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
