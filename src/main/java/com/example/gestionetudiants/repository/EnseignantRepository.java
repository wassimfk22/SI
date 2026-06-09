package com.example.gestionetudiants.repository;
import com.example.gestionetudiants.entity.Enseignant;
import org.springframework.data.jpa.repository.JpaRepository;
public interface EnseignantRepository extends JpaRepository<Enseignant, Long> {}
