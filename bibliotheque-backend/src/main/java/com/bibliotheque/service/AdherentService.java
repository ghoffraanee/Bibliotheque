package com.bibliotheque.service;

import com.bibliotheque.dto.RegisterRequest;
import com.bibliotheque.dto.UpdateAdherentRequest; // AJOUT
import com.bibliotheque.entity.Adherent;
import com.bibliotheque.entity.Role;
import com.bibliotheque.repository.AdherentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AdherentService {
    
    private final AdherentRepository adherentRepository;
    private final PasswordEncoder passwordEncoder;
    
    public Adherent register(RegisterRequest request) {
        if (adherentRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email déjà utilisé");
        }
        
        Adherent adherent = new Adherent();
        adherent.setNom(request.getNom());
        adherent.setPrenom(request.getPrenom());
        adherent.setEmail(request.getEmail());
        adherent.setPassword(passwordEncoder.encode(request.getPassword()));
        adherent.setRole(Role.USER);
        
        return adherentRepository.save(adherent);
    }
    
    // AJOUT: Méthode pour mettre à jour un adhérent
    public Adherent updateAdherent(Long id, UpdateAdherentRequest request) {
        Adherent adherent = adherentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Adhérent non trouvé"));
        
        // Vérifier si l'email est déjà utilisé par un autre adhérent
        if (!adherent.getEmail().equals(request.getEmail()) && 
            adherentRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email déjà utilisé par un autre adhérent");
        }
        
        adherent.setNom(request.getNom());
        adherent.setPrenom(request.getPrenom());
        adherent.setEmail(request.getEmail());
        
        return adherentRepository.save(adherent);
    }
    
    public Optional<Adherent> findByEmail(String email) {
        return adherentRepository.findByEmail(email);
    }
    
    public Optional<Adherent> findById(Long id) {
        return adherentRepository.findById(id);
    }
    
    public List<Adherent> findAll() {
        return adherentRepository.findAll();
    }
    
    public void deleteAdherent(Long id) {
        adherentRepository.deleteById(id);
    }
    
    public boolean validatePassword(String rawPassword, String encodedPassword) {
        return passwordEncoder.matches(rawPassword, encodedPassword);
    }
    
    public Adherent save(Adherent adherent) {
        return adherentRepository.save(adherent);
    }
    
    public List<Adherent> findAllUsers() {
        return adherentRepository.findAll().stream()
                .filter(adherent -> adherent.getRole() == Role.USER)
                .collect(Collectors.toList());
    }
}