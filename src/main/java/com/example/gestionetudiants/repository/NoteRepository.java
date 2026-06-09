package com.example.gestionetudiants.repository;
import com.example.gestionetudiants.entity.Note;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface NoteRepository extends JpaRepository<Note, Long> {
    List<Note> findByEtudiantId(Long etudiantId);
    List<Note> findByEtudiantIdAndModuleId(Long etudiantId, Long moduleId);
}
