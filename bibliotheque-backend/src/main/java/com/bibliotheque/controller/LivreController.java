package com.bibliotheque.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bibliotheque.dto.LivreDTO;
import com.bibliotheque.entity.Livre;
import com.bibliotheque.service.LivreService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/livres")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class LivreController {

    private final LivreService livreService;

    @GetMapping
    public ResponseEntity<List<LivreDTO>> getAllLivres() {
        List<LivreDTO> livres = livreService.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(livres);
    }

    @GetMapping("/disponibles")
    public ResponseEntity<List<LivreDTO>> getLivresDisponibles() {
        List<LivreDTO> livres = livreService.findAvailableBooks().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(livres);
    }

    @GetMapping("/{id}")
    public ResponseEntity<LivreDTO> getLivreById(@PathVariable Long id) {
        return livreService.findById(id)
                .map(this::convertToDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> createLivre(@Valid @RequestBody Livre livre) {
        try {
            if (livreService.existsByIsbn(livre.getIsbn())) {
                return ResponseEntity.badRequest().body("Un livre avec cet ISBN existe déjà");
            }
            Livre savedLivre = livreService.save(livre);
            return ResponseEntity.ok(convertToDTO(savedLivre));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Erreur lors de la création du livre");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateLivre(@PathVariable Long id, @Valid @RequestBody Livre livre) {
        if (!livreService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        livre.setId(id);
        Livre updatedLivre = livreService.save(livre);
        return ResponseEntity.ok(convertToDTO(updatedLivre));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteLivre(@PathVariable Long id) {
        if (!livreService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        livreService.delete(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/search")
    public ResponseEntity<List<LivreDTO>> searchLivres(
            @RequestParam(required = false) String titre,
            @RequestParam(required = false) String auteur) {
        
        List<Livre> livres;
        if (titre != null) {
            livres = livreService.searchByTitre(titre);
        } else if (auteur != null) {
            livres = livreService.searchByAuteur(auteur);
        } else {
            livres = livreService.findAll();
        }
        
        List<LivreDTO> livreDTOs = livres.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(livreDTOs);
    }

    private LivreDTO convertToDTO(Livre livre) {
        LivreDTO dto = new LivreDTO();
        dto.setId(livre.getId());
        dto.setIsbn(livre.getIsbn());
        dto.setTitre(livre.getTitre());
        dto.setAuteur(livre.getAuteur());
        dto.setDisponible(livre.isDisponible());
        return dto;
    }
}