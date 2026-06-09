package com.example.gestionetudiants.service;

import com.example.gestionetudiants.dto.ModuleDto;
import com.example.gestionetudiants.exception.ResourceNotFoundException;
import com.example.gestionetudiants.mapper.ModuleMapper;
import com.example.gestionetudiants.repository.ModuleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ModuleService {
    private final ModuleRepository repo;
    private final ModuleMapper mapper;

    public List<ModuleDto> findAll() { return repo.findAll().stream().map(mapper::toDto).collect(Collectors.toList()); }
    public ModuleDto create(ModuleDto d) { return mapper.toDto(repo.save(mapper.toEntity(d))); }
    public ModuleDto findById(Long id) {
        return mapper.toDto(repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Module introuvable")));
    }
    public void delete(Long id) { repo.deleteById(id); }
}
