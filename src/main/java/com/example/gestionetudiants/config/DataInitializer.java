package com.example.gestionetudiants.config;

import com.example.gestionetudiants.entity.*;
import com.example.gestionetudiants.entity.Module;
import com.example.gestionetudiants.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UtilisateurRepository utilisateurRepo;
    private final EtudiantRepository etudiantRepo;
    private final ModuleRepository moduleRepo;
    private final NoteRepository noteRepo;
    private final AbsenceRepository absenceRepo;
    private final PasswordEncoder encoder;

    @Override
    public void run(String... args) {
        if (utilisateurRepo.count() > 0) return;

        Enseignant prof = new Enseignant();
        prof.setLogin("prof"); prof.setPassword(encoder.encode("password"));
        prof.setNom("Dupont"); prof.setPrenom("Jean"); prof.setEmail("prof@univ.com");
        prof.setRole(Role.ENSEIGNANT); prof.setSpecialite("Informatique");
        utilisateurRepo.save(prof);

        Etudiant etu = new Etudiant();
        etu.setLogin("etudiant"); etu.setPassword(encoder.encode("password"));
        etu.setNom("Martin"); etu.setPrenom("Alice"); etu.setEmail("alice@univ.com");
        etu.setTelephone("0600000000"); etu.setRole(Role.ETUDIANT);
        etu.setNumeroEtudiant("E001"); etu.setFiliere("Génie Logiciel");
        etudiantRepo.save(etu);

        Module m1 = moduleRepo.save(Module.builder().nom("Java").code("INF101").coefficient(3).build());
        Module m2 = moduleRepo.save(Module.builder().nom("Bases de données").code("INF102").coefficient(2).build());

        noteRepo.save(Note.builder().valeur(15.0).etudiant(etu).module(m1).build());
        noteRepo.save(Note.builder().valeur(12.5).etudiant(etu).module(m2).build());

        absenceRepo.save(Absence.builder().date(LocalDate.now().minusDays(3))
                .motif("Maladie").justifiee(true).etudiant(etu).module(m1).build());

        System.out.println("\n=== Comptes de test ===");
        System.out.println("Enseignant: prof / password");
        System.out.println("Étudiant:   etudiant / password");
        System.out.println("=======================\n");
    }
}
