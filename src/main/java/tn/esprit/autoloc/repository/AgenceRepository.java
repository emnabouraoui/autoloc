package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.domain.Agence;

import java.util.List;

@Repository
public interface AgenceRepository extends JpaRepository<Agence, Long> {

    // Partie I - Recherches simples
    List<Agence> findByVille(String ville);

    // Partie II - Recherches partielles
    List<Agence> findByNomEndingWith(String nom);
}
