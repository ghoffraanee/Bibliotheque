package com.bibliotheque.controller;

import java.util.HashMap;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bibliotheque.dto.AuthResponse;
import com.bibliotheque.dto.LoginRequest;
import com.bibliotheque.dto.RegisterRequest;
import com.bibliotheque.entity.Adherent;
import com.bibliotheque.entity.Role;
import com.bibliotheque.service.AdherentService;
import com.bibliotheque.service.AuthService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class AuthController {

    private final AdherentService adherentService;
    private final AuthService authService;

    @PostMapping("/inscription")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest request) {
        try {
            Adherent adherent = adherentService.register(request);
            String token = authService.generateToken(adherent.getEmail());
            
            AuthResponse response = new AuthResponse(
                token, 
                adherent.getEmail(), 
                adherent.getRole(), 
                "Inscription réussie"
            );
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

  @PostMapping("/cnx")
public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request) {
    try {
        System.out.println("=== TENTATIVE DE CONNEXION ===");
        System.out.println("Email: " + request.getEmail());
        System.out.println("Admin: " + request.isAdmin());
        
        Adherent adherent = adherentService.findByEmail(request.getEmail())
                .orElseThrow(() -> {
                    System.out.println("❌ Utilisateur non trouvé: " + request.getEmail());
                    return new RuntimeException("Utilisateur non trouvé");
                });

        System.out.println("✅ Utilisateur trouvé: " + adherent.getEmail());
        System.out.println("Rôle: " + adherent.getRole());
        System.out.println("Password dans la base: " + adherent.getPassword());
        
        // Vérification du rôle
        if (request.isAdmin() && adherent.getRole() != Role.ADMIN) {
            System.out.println("❌ Accès admin refusé");
            return ResponseEntity.badRequest().body("Accès administrateur refusé");
        }

        // Vérification du mot de passe
        boolean passwordValid = adherentService.validatePassword(request.getPassword(), adherent.getPassword());
        System.out.println("Mot de passe valide: " + passwordValid);
        System.out.println("Password fourni: " + request.getPassword());
        
        if (!passwordValid) {
            System.out.println("❌ Mot de passe incorrect");
            return ResponseEntity.badRequest().body("Mot de passe incorrect");
        }

        String token = authService.generateToken(adherent.getEmail());
        System.out.println("✅ Token généré: " + token.substring(0, 20) + "...");
        
        Map<String, Object> response = new HashMap<>();
        response.put("token", token);
        response.put("email", adherent.getEmail());
        response.put("role", adherent.getRole());
        response.put("message", "Connexion réussie");
        response.put("id", adherent.getId());
        
        System.out.println("=== CONNEXION RÉUSSIE ===");
        return ResponseEntity.ok(response);
        
    } catch (RuntimeException e) {
        System.out.println("❌ Erreur: " + e.getMessage());
        return ResponseEntity.badRequest().body(e.getMessage());
    }
}
}