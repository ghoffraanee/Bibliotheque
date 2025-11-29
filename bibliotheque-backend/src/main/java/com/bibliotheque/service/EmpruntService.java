package com.bibliotheque.service;

import com.bibliotheque.entity.Emprunt;
import com.bibliotheque.entity.Livre;
import com.bibliotheque.entity.Adherent;
import com.bibliotheque.entity.StatutEmprunt;
import com.bibliotheque.repository.EmpruntRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EmpruntService {
    
    private final EmpruntRepository empruntRepository;
    private final LivreService livreService;
    private final AdherentService adherentService;
    
    public Emprunt emprunterLivre(Long adherentId, Long livreId) {
        Optional<Adherent> adherentOpt = adherentService.findById(adherentId);
        Optional<Livre> livreOpt = livreService.findById(livreId);
        
        if (adherentOpt.isEmpty() || livreOpt.isEmpty()) {
            throw new RuntimeException("Adhérent ou livre non trouvé");
        }
        
        Adherent adherent = adherentOpt.get();
        Livre livre = livreOpt.get();
        
        if (!livre.isDisponible()) {
            throw new RuntimeException("Livre non disponible");
        }
        
        // Vérifier si l'adhérent a déjà emprunté ce livre
        Optional<Emprunt> empruntExistant = empruntRepository.findByLivreIdAndStatut(livreId, StatutEmprunt.EN_COURS);
        if (empruntExistant.isPresent()) {
            throw new RuntimeException("Livre déjà emprunté");
        }
        
        Emprunt emprunt = new Emprunt();
        emprunt.setAdherent(adherent);
        emprunt.setLivre(livre);
        emprunt.setStatut(StatutEmprunt.EN_COURS);
        
        // Marquer le livre comme non disponible
        livre.setDisponible(false);
        livreService.save(livre);
        
        return empruntRepository.save(emprunt);
    }
    
    public Emprunt retournerLivre(Long empruntId) {
        Optional<Emprunt> empruntOpt = empruntRepository.findById(empruntId);
        
        if (empruntOpt.isEmpty()) {
            throw new RuntimeException("Emprunt non trouvé");
        }
        
        Emprunt emprunt = empruntOpt.get();
        emprunt.setStatut(StatutEmprunt.RENDU);
        emprunt.setDateRetourEffective(LocalDate.now());
        
        // Rendre le livre disponible
        Livre livre = emprunt.getLivre();
        livre.setDisponible(true);
        livreService.save(livre);
        
        return empruntRepository.save(emprunt);
    }
    
    public List<Emprunt> getEmpruntsByAdherent(Long adherentId) {
        return empruntRepository.findByAdherentId(adherentId);
    }
    
    public List<Emprunt> getEmpruntsByAdherentEmail(String email) {
        return empruntRepository.findByAdherentEmail(email);
    }
    
    public List<Emprunt> getAllEmprunts() {
        return empruntRepository.findAll();
    }
    
    public void updateRetardEmprunts() {
        List<Emprunt> empruntsEnCours = empruntRepository.findByStatut(StatutEmprunt.EN_COURS);
        
        for (Emprunt emprunt : empruntsEnCours) {
            if (emprunt.estEnRetard()) {
                emprunt.setStatut(StatutEmprunt.RETARD);
                empruntRepository.save(emprunt);
            }
        }
    }
}