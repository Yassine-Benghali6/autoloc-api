package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.web.dto.AgenceRechercheDTO;
import tn.esprit.autoloc.web.dto.MaintenanceRechercheDTO;
import tn.esprit.autoloc.web.dto.ReservationRechercheDTO;
import tn.esprit.autoloc.web.dto.VehiculeRechercheDTO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface IRechercheService {

    // Partie I - Recherches simples

    // 1. Véhicules par marque
    List<VehiculeRechercheDTO> rechercherVehiculesParMarque(String marque);

    // 2. Véhicules par catégorie
    List<VehiculeRechercheDTO> rechercherVehiculesParCategorie(
            CategorieVehicule categorie);

    // 3. Véhicules par statut
    List<VehiculeRechercheDTO> rechercherVehiculesParStatut(
            StatutVehicule statut);

    // 4. Agences par ville
    List<AgenceRechercheDTO> rechercherAgencesParVille(String ville);


    // Partie II - Recherches partielles

    // 5. Marque contenant une chaîne
    List<VehiculeRechercheDTO> rechercherVehiculesMarqueContient(
            String texte);

    // 6. Modèle commençant par une chaîne
    List<VehiculeRechercheDTO> rechercherVehiculesModeleCommencePar(
            String prefix);

    // 7. Nom d'agence se terminant par une chaîne
    List<AgenceRechercheDTO> rechercherAgencesNomSeTerminePar(
            String suffix);


    // Partie III - Comparaisons numériques

    // 8. Tarif supérieur à 100 DT (ou à un montant fourni)
    List<VehiculeRechercheDTO> rechercherVehiculesTarifSuperieur(
            BigDecimal tarif);

    // 9. Tarif inférieur à 50 DT (ou à un montant fourni)
    List<VehiculeRechercheDTO> rechercherVehiculesTarifInferieur(
            BigDecimal tarif);

    // 10. Tarif supérieur ou égal à 80 DT (ou à un montant fourni)
    List<VehiculeRechercheDTO> rechercherVehiculesTarifSuperieurOuEgal(
            BigDecimal tarif);


    // Partie IV - Combinaison de critères

    // 11. Marque ET statut
    List<VehiculeRechercheDTO> rechercherVehiculesParMarqueEtStatut(
            String marque, StatutVehicule statut);

    // 12. Catégorie SUV OU BERLINE
    List<VehiculeRechercheDTO> rechercherVehiculesParCategorieOuCategorie(
            CategorieVehicule categorie1,
            CategorieVehicule categorie2);

    // 13. Marque ET tarif inférieur
    List<VehiculeRechercheDTO> rechercherVehiculesParMarqueEtTarifInferieur(
            String marque, BigDecimal tarif);


    // Partie V - Dates

    // 14. Date de début postérieure à une date
    List<ReservationRechercheDTO> rechercherReservationsDateDebutApres(
            LocalDate date);

    // 15. Date de fin antérieure à une date
    List<ReservationRechercheDTO> rechercherReservationsDateFinAvant(
            LocalDate date);

    // 16. Date de fin de maintenance comprise entre deux dates
    List<MaintenanceRechercheDTO> rechercherMaintenancesDateFinEntre(
            LocalDate dateDebut, LocalDate dateFin);


    // Partie VI - Tri

    // 17. Véhicules disponibles, tarif croissant
    List<VehiculeRechercheDTO> rechercherVehiculesDisponiblesTarifCroissant();

    // 18. Tous les véhicules, tarif décroissant
    List<VehiculeRechercheDTO> rechercherTousVehiculesTarifDecroissant();
}