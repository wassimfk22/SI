package com.example.gestionetudiants.controller;

import com.example.gestionetudiants.dto.*;
import com.example.gestionetudiants.service.NoteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notes")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ENSEIGNANT')")
public class NoteController {

    private final NoteService noteService;

    @GetMapping
    public ResponseEntity<List<NoteDto>> findAll() { return ResponseEntity.ok(noteService.findAll()); }

    @GetMapping("/etudiant/{etudiantId}")
    public ResponseEntity<List<NoteDto>> findByEtudiant(@PathVariable Long etudiantId) {
        return ResponseEntity.ok(noteService.findByEtudiant(etudiantId));
    }

    @PostMapping
    public ResponseEntity<NoteDto> create(@Valid @RequestBody NoteRequest req) {
        return ResponseEntity.ok(noteService.create(req));
    }

    @PutMapping("/{id}")
    public ResponseEntity<NoteDto> update(@PathVariable Long id, @Valid @RequestBody NoteRequest req) {
        return ResponseEntity.ok(noteService.update(id, req));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        noteService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
