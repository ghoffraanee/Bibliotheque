package com.bibliotheque.dto;

import lombok.Data;

@Data
public class UpdateAdherentRequest {
    private String nom;
    private String prenom;
    private String email;
}