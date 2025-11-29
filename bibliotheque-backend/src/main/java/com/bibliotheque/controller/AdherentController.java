package com.bibliotheque.controller;

import com.bibliotheque.dto.AdherentDTO;
import com.bibliotheque.dto.UpdateAdherentRequest;
import com.bibliotheque.entity.Adherent;
import com.bibliotheque.service.AdherentService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.bibliotheque.dto.UpdateAdherentRequest;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/adherents")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class AdherentController {

    private final AdherentService adherentService;

    @GetMapping
    public ResponseEntity<List<AdherentDTO>> getAllAdherents() {
        List<AdherentDTO> adherents = adherentService.findAllUsers().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(adherents);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AdherentDTO> getAdherentById(@PathVariable Long id) {
        return adherentService.findById(id)
                .map(this::convertToDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteAdherent(@PathVariable Long id) {
        try {
            adherentService.deleteAdherent(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Erreur lors de la suppression de l'adhérent");
        }
    }

    private AdherentDTO convertToDTO(Adherent adherent) {
        AdherentDTO dto = new AdherentDTO();
        dto.setId(adherent.getId());
        dto.setNom(adherent.getNom());
        dto.setPrenom(adherent.getPrenom());
        dto.setEmail(adherent.getEmail());
        return dto;
    }
     // AJOUT: Endpoint pour mettre à jour un adhérent
    @PutMapping("/{id}")
    public ResponseEntity<?> updateAdherent(@PathVariable Long id,@Valid @RequestBody UpdateAdherentRequest request) {
        try {
            Adherent updatedAdherent = adherentService.updateAdherent(id, request);
            return ResponseEntity.ok(updatedAdherent);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}