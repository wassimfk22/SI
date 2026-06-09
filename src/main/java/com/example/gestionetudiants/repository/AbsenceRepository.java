package com.example.gestionetudiants.repository;
import com.example.gestionetudiants.entity.Absence;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface AbsenceRepository extends JpaRepository<Absence, Long> {
    List<Absence> findByEtudiantId(Long etudiantId);
    long countByEtudiantId(Long etudiantId);
}
