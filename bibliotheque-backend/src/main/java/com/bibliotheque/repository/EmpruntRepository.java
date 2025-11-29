package com.bibliotheque.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bibliotheque.entity.Emprunt;
import com.bibliotheque.entity.StatutEmprunt;

@Repository
public interface EmpruntRepository extends JpaRepository<Emprunt, Long> {
    List<Emprunt> findByAdherentId(Long adherentId);
    List<Emprunt> findByStatut(StatutEmprunt statut);
    Optional<Emprunt> findByLivreIdAndStatut(Long livreId, StatutEmprunt statut);
    List<Emprunt> findByAdherentEmail(String email);
}