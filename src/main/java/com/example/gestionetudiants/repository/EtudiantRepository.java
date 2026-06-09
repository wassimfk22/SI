package com.example.gestionetudiants.repository;
import com.example.gestionetudiants.entity.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {
    List<Etudiant> findByNomContainingIgnoreCaseOrPrenomContainingIgnoreCaseOrNumeroEtudiantContainingIgnoreCase(String n, String p, String num);
}
