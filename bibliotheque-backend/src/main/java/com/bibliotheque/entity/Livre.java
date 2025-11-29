package com.bibliotheque.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "livres")
@Data
public class Livre {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "L'ISBN est obligatoire")
    @Column(unique = true, nullable = false)
    private String isbn;
    
    @NotBlank(message = "Le titre est obligatoire")
    @Column(nullable = false)
    private String titre;
    
    @NotBlank(message = "L'auteur est obligatoire")
    @Column(nullable = false)
    private String auteur;
    
    private boolean disponible = true;
    
    @OneToMany(mappedBy = "livre", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Emprunt> emprunts = new ArrayList<>();
    
    // Constructeurs
    public Livre() {}
    
    public Livre(String isbn, String titre, String auteur) {
        this.isbn = isbn;
        this.titre = titre;
        this.auteur = auteur;
    }
}