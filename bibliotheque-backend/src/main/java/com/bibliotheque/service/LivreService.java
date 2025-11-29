package com.bibliotheque.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.bibliotheque.entity.Livre;
import com.bibliotheque.repository.LivreRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LivreService {
    
    private final LivreRepository livreRepository;
    
    public List<Livre> findAll() {
        return livreRepository.findAll();
    }
    
    public List<Livre> findAvailableBooks() {
        return livreRepository.findByDisponibleTrue();
    }
    
    public Optional<Livre> findById(Long id) {
        return livreRepository.findById(id);
    }
    
    public Optional<Livre> findByIsbn(String isbn) {
        return livreRepository.findByIsbn(isbn);
    }
    
    public Livre save(Livre livre) {
        return livreRepository.save(livre);
    }
    
    public void delete(Long id) {
        livreRepository.deleteById(id);
    }
    
    public boolean existsByIsbn(String isbn) {
        return livreRepository.existsByIsbn(isbn);
    }
    
    public List<Livre> searchByTitre(String titre) {
        return livreRepository.findByTitreContainingIgnoreCase(titre);
    }
    
    public List<Livre> searchByAuteur(String auteur) {
        return livreRepository.findByAuteurContainingIgnoreCase(auteur);
    }
}