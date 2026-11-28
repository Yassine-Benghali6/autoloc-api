
package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import tn.esprit.autoloc.domain.Agence;

import java.util.List;

public interface IAgenceRepository
        extends JpaRepository<Agence, Long> {

    // 4. Rechercher les agences par ville
    List<Agence> findByVille(String ville);

    // 7. Rechercher les agences dont le nom se termine par une chaîne
    List<Agence> findByNomEndingWithIgnoreCase(String suffix);
}
