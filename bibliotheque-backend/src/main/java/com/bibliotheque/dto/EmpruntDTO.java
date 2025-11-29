package com.bibliotheque.dto;

import java.time.LocalDate;

import com.bibliotheque.entity.StatutEmprunt;

import lombok.Data;

@Data
public class EmpruntDTO {
    private Long id;
    private Long adherentId;
    private String adherentNom;
    private String adherentPrenom;
    private Long livreId;
    private String livreTitre;
    private String livreAuteur;
    private String livreIsbn;
    private LocalDate dateEmprunt;
    private LocalDate dateRetourPrevue;
    private LocalDate dateRetourEffective;
    private StatutEmprunt statut;
}
