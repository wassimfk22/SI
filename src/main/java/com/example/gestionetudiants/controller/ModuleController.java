package com.example.gestionetudiants.controller;

import com.example.gestionetudiants.dto.ModuleDto;
import com.example.gestionetudiants.service.ModuleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/modules")
@RequiredArgsConstructor
public class ModuleController {

    private final ModuleService moduleService;

    @GetMapping
    public ResponseEntity<List<ModuleDto>> findAll() { return ResponseEntity.ok(moduleService.findAll()); }

    @GetMapping("/{id}")
    public ResponseEntity<ModuleDto> findById(@PathVariable Long id) {
        return ResponseEntity.ok(moduleService.findById(id));
    }

    @PostMapping
    @PreAuthorize("hasRole('ENSEIGNANT')")
    public ResponseEntity<ModuleDto> create(@RequestBody ModuleDto dto) {
        return ResponseEntity.ok(moduleService.create(dto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ENSEIGNANT')")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        moduleService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
