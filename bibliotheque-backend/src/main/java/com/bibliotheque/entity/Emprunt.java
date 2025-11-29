package com.bibliotheque.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "emprunts")
@Data
public class Emprunt {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "adherent_id", nullable = false)
    private Adherent adherent;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "livre_id", nullable = false)
    private Livre livre;
    
    @Column(nullable = false)
    private LocalDate dateEmprunt;
    
    @Column(nullable = false)
    private LocalDate dateRetourPrevue;
    
    private LocalDate dateRetourEffective;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutEmprunt statut = StatutEmprunt.EN_COURS;
    
    // Méthodes utilitaires
    @PrePersist
    public void prePersist() {
        this.dateEmprunt = LocalDate.now();
        this.dateRetourPrevue = LocalDate.now().plusDays(30); // 30 jours pour retour
    }
    
    public boolean estEnRetard() {
        return LocalDate.now().isAfter(dateRetourPrevue) && statut == StatutEmprunt.EN_COURS;
    }
}