package com.bibliotheque.dto;

import lombok.Data;

@Data
public class LivreDTO {
    private Long id;
    private String isbn;
    private String titre;
    private String auteur;
    private boolean disponible;
}