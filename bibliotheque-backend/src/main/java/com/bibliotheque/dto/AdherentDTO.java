package com.bibliotheque.dto;

import lombok.Data;

@Data
public class AdherentDTO {
    private Long id;
    private String nom;
    private String prenom;
    private String email;
}