package com.bibliotheque.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bibliotheque.dto.EmpruntDTO;
import com.bibliotheque.entity.Emprunt;
import com.bibliotheque.service.EmpruntService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/emprunts")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class EmpruntController {

    private final EmpruntService empruntService;

    @PostMapping("/emprunter")
    public ResponseEntity<?> emprunterLivre(@RequestParam Long adherentId, @RequestParam Long livreId) {
        try {
            Emprunt emprunt = empruntService.emprunterLivre(adherentId, livreId);
            return ResponseEntity.ok(convertToDTO(emprunt));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/{id}/retourner")
    public ResponseEntity<?> retournerLivre(@PathVariable Long id) {
        try {
            Emprunt emprunt = empruntService.retournerLivre(id);
            return ResponseEntity.ok(convertToDTO(emprunt));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/adherent/{adherentId}")
    public ResponseEntity<List<EmpruntDTO>> getEmpruntsByAdherent(@PathVariable Long adherentId) {
        List<EmpruntDTO> emprunts = empruntService.getEmpruntsByAdherent(adherentId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(emprunts);
    }

    @GetMapping("/adherent/email/{email}")
    public ResponseEntity<List<EmpruntDTO>> getEmpruntsByAdherentEmail(@PathVariable String email) {
        List<EmpruntDTO> emprunts = empruntService.getEmpruntsByAdherentEmail(email).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(emprunts);
    }

    @GetMapping
    public ResponseEntity<List<EmpruntDTO>> getAllEmprunts() {
        List<EmpruntDTO> emprunts = empruntService.getAllEmprunts().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(emprunts);
    }

    private EmpruntDTO convertToDTO(Emprunt emprunt) {
        EmpruntDTO dto = new EmpruntDTO();
        dto.setId(emprunt.getId());
        dto.setAdherentId(emprunt.getAdherent().getId());
        dto.setAdherentNom(emprunt.getAdherent().getNom());
        dto.setAdherentPrenom(emprunt.getAdherent().getPrenom());
        dto.setLivreId(emprunt.getLivre().getId());
        dto.setLivreTitre(emprunt.getLivre().getTitre());
        dto.setLivreAuteur(emprunt.getLivre().getAuteur());
        dto.setLivreIsbn(emprunt.getLivre().getIsbn());
        dto.setDateEmprunt(emprunt.getDateEmprunt());
        dto.setDateRetourPrevue(emprunt.getDateRetourPrevue());
        dto.setDateRetourEffective(emprunt.getDateRetourEffective());
        dto.setStatut(emprunt.getStatut());
        return dto;
    }
}