package com.example.gestionetudiants.mapper;

import com.example.gestionetudiants.dto.ModuleDto;
import com.example.gestionetudiants.entity.Module;
import org.springframework.stereotype.Component;

@Component
public class ModuleMapper {
    public ModuleDto toDto(Module m) {
        if (m == null) return null;
        return ModuleDto.builder().id(m.getId()).nom(m.getNom()).code(m.getCode()).coefficient(m.getCoefficient()).build();
    }
    public Module toEntity(ModuleDto d) {
        return Module.builder().id(d.getId()).nom(d.getNom()).code(d.getCode()).coefficient(d.getCoefficient()).build();
    }
}
