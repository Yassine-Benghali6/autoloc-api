
package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeRepository
        extends JpaRepository<Vehicule, Long> {

    // Partie I - Recherches simples

    // 1. Rechercher par marque
    List<Vehicule> findByMarque(String marque);

    // 2. Rechercher par catégorie
    List<Vehicule> findByCategorie(CategorieVehicule categorie);

    // 3. Rechercher par statut
    List<Vehicule> findByStatut(StatutVehicule statut);


    // Partie II - Recherches partielles

    // 5. Marque contenant une chaîne
    List<Vehicule> findByMarqueContainingIgnoreCase(String marque);

    // 6. Modèle commençant par une chaîne
    List<Vehicule> findByModeleStartingWithIgnoreCase(String prefix);


    // Partie III - Comparaisons numériques

    // 8. Tarif supérieur à un montant
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);

    // 9. Tarif inférieur à un montant
    List<Vehicule> findByTarifJournalierLessThan(BigDecimal tarif);

    // 10. Tarif supérieur ou égal à un montant
    List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarif);


    // Partie IV - Combinaison de plusieurs critères

    // 11. Marque donnée ET statut donné
    List<Vehicule> findByMarqueAndStatut(
            String marque,
            StatutVehicule statut
    );

    // 12. Catégorie SUV OU BERLINE
    List<Vehicule> findByCategorieOrCategorie(
            CategorieVehicule categorie1,
            CategorieVehicule categorie2
    );

    // 13. Marque donnée ET tarif inférieur à un montant
    List<Vehicule> findByMarqueAndTarifJournalierLessThan(
            String marque,
            BigDecimal tarif
    );


    // Partie VI - Tri des résultats

    // 17. Véhicules d'un statut donné, tarif croissant
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(
            StatutVehicule statut
    );

    // 18. Tous les véhicules, tarif décroissant
    List<Vehicule> findAllByOrderByTarifJournalierDesc();
}
