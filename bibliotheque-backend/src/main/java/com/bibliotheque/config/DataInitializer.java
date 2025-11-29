package com.bibliotheque.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.bibliotheque.entity.Adherent;
import com.bibliotheque.entity.Livre;
import com.bibliotheque.entity.Role;
import com.bibliotheque.repository.AdherentRepository;
import com.bibliotheque.repository.LivreRepository;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final AdherentRepository adherentRepository;
    private final LivreRepository livreRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Créer l'admin
        if (adherentRepository.findByEmail("admin@bibliotheque.com").isEmpty()) {
            Adherent admin = new Adherent();
            admin.setNom("Admin");
            admin.setPrenom("System");
            admin.setEmail("admin@bibliotheque.com");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRole(Role.ADMIN);
            adherentRepository.save(admin);
            System.out.println("Admin créé: admin@bibliotheque.com / admin123");
        }

        // Créer quelques livres
        if (livreRepository.count() == 0) {
            Livre livre1 = new Livre("978-2070360021", "L'Étranger", "Albert Camus");
            Livre livre2 = new Livre("978-2070360427", "1984", "George Orwell");
            Livre livre3 = new Livre("978-2253006329", "Le Petit Prince", "Antoine de Saint-Exupéry");
            Livre livre4 = new Livre("978-2070381651", "Madame Bovary", "Gustave Flaubert");
            
            livreRepository.save(livre1);
            livreRepository.save(livre2);
            livreRepository.save(livre3);
            livreRepository.save(livre4);
            
            System.out.println("4 livres de démonstration créés");
        }
    }
}