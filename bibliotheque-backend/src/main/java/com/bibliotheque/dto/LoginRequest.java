package com.bibliotheque.dto;

import lombok.Data;
import jakarta.validation.constraints.*;
@Data
public class LoginRequest {
     @NotBlank(message = "L'email est obligatoire")
    @Email(message = "Format d'email invalide")
    private String email;

    @NotBlank(message = "Le mot de passe est obligatoire")
    private String password;
    private boolean isAdmin;
}
