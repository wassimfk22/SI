package com.example.gestionetudiants.service;

import com.example.gestionetudiants.dto.*;
import com.example.gestionetudiants.entity.*;
import com.example.gestionetudiants.repository.UtilisateurRepository;
import com.example.gestionetudiants.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.*;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UtilisateurRepository utilisateurRepo;
    private final PasswordEncoder encoder;
    private final JwtService jwtService;
    private final AuthenticationManager authManager;

    public AuthResponse register(RegisterRequest req) {
        if (utilisateurRepo.existsByLogin(req.getLogin()))
            throw new RuntimeException("Login déjà utilisé");

        Role role = Role.valueOf(req.getRole().toUpperCase());
        Utilisateur saved;
        if (role == Role.ETUDIANT) {
            Etudiant e = new Etudiant();
            e.setLogin(req.getLogin());
            e.setPassword(encoder.encode(req.getPassword()));
            e.setNom(req.getNom()); e.setPrenom(req.getPrenom());
            e.setEmail(req.getEmail()); e.setTelephone(req.getTelephone());
            e.setRole(Role.ETUDIANT);
            e.setNumeroEtudiant(req.getNumeroEtudiant());
            e.setFiliere(req.getFiliere());
            saved = utilisateurRepo.save(e);
        } else {
            Enseignant en = new Enseignant();
            en.setLogin(req.getLogin());
            en.setPassword(encoder.encode(req.getPassword()));
            en.setNom(req.getNom()); en.setPrenom(req.getPrenom());
            en.setEmail(req.getEmail()); en.setTelephone(req.getTelephone());
            en.setRole(Role.ENSEIGNANT);
            en.setSpecialite(req.getSpecialite());
            saved = utilisateurRepo.save(en);
        }

        var ud = new User(saved.getLogin(), saved.getPassword(),
                List.of(new SimpleGrantedAuthority("ROLE_" + saved.getRole().name())));
        String token = jwtService.generateToken(ud);
        return AuthResponse.builder().token(token).type("Bearer")
                .id(saved.getId()).login(saved.getLogin()).role(saved.getRole().name()).build();
    }

    public AuthResponse login(AuthRequest req) {
        authManager.authenticate(new UsernamePasswordAuthenticationToken(req.getLogin(), req.getPassword()));
        Utilisateur u = utilisateurRepo.findByLogin(req.getLogin()).orElseThrow();
        var ud = new User(u.getLogin(), u.getPassword(),
                List.of(new SimpleGrantedAuthority("ROLE_" + u.getRole().name())));
        String token = jwtService.generateToken(ud);
        return AuthResponse.builder().token(token).type("Bearer")
                .id(u.getId()).login(u.getLogin()).role(u.getRole().name()).build();
    }
}
