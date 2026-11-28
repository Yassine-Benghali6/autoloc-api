package tn.esprit.autoloc.web.controller;

import org.springframework.web.bind.annotation.*;

import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;

import tn.esprit.autoloc.service.IRechercheService;

import tn.esprit.autoloc.web.dto.AgenceRechercheDTO;
import tn.esprit.autoloc.web.dto.MaintenanceRechercheDTO;
import tn.esprit.autoloc.web.dto.ReservationRechercheDTO;
import tn.esprit.autoloc.web.dto.VehiculeRechercheDTO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/recherches")
public class RechercheController {

    private final IRechercheService rechercheService;

    // Injection du service par constructeur
    public RechercheController(IRechercheService rechercheService) {
        this.rechercheService = rechercheService;
    }

    // ==========================================
    // PARTIE I - RECHERCHES SIMPLES
    // ==========================================

    // 1. Rechercher les véhicules par marque
    @GetMapping("/vehicules/marque")
    public List<VehiculeRechercheDTO> rechercherParMarque(
            @RequestParam("marque") String marque) {

        return rechercheService.rechercherVehiculesParMarque(marque);
    }

    // 2. Rechercher les véhicules par catégorie
    @GetMapping("/vehicules/categorie")
    public List<VehiculeRechercheDTO> rechercherParCategorie(
            @RequestParam("categorie") CategorieVehicule categorie) {

        return rechercheService.rechercherVehiculesParCategorie(categorie);
    }

    // 3. Rechercher les véhicules par statut
    // Pour le scénario du TP, utiliser statut=DISPONIBLE
    @GetMapping("/vehicules/statut")
    public List<VehiculeRechercheDTO> rechercherParStatut(
            @RequestParam("statut") StatutVehicule statut) {

        return rechercheService.rechercherVehiculesParStatut(statut);
    }

    // 4. Rechercher les agences par ville
    @GetMapping("/agences/ville")
    public List<AgenceRechercheDTO> rechercherAgencesParVille(
            @RequestParam("ville") String ville) {

        return rechercheService.rechercherAgencesParVille(ville);
    }


    // ==========================================
    // PARTIE II - RECHERCHES PARTIELLES
    // ==========================================

    // 5. Marque contenant une chaîne
    @GetMapping("/vehicules/marque-contient")
    public List<VehiculeRechercheDTO> rechercherMarqueContient(
            @RequestParam("texte") String texte) {

        return rechercheService.rechercherVehiculesMarqueContient(texte);
    }

    // 6. Modèle commençant par une chaîne
    @GetMapping("/vehicules/modele-commence-par")
    public List<VehiculeRechercheDTO> rechercherModeleCommencePar(
            @RequestParam("prefix") String prefix) {

        return rechercheService.rechercherVehiculesModeleCommencePar(prefix);
    }

    // 7. Nom d'agence se terminant par une chaîne
    @GetMapping("/agences/nom-termine-par")
    public List<AgenceRechercheDTO> rechercherNomAgenceTerminePar(
            @RequestParam("suffix") String suffix) {

        return rechercheService.rechercherAgencesNomSeTerminePar(suffix);
    }


    // ==========================================
    // PARTIE III - COMPARAISONS NUMERIQUES
    // ==========================================

    // 8. Tarif supérieur à un montant
    @GetMapping("/vehicules/tarif-superieur")
    public List<VehiculeRechercheDTO> rechercherTarifSuperieur(
            @RequestParam("tarif") BigDecimal tarif) {

        return rechercheService.rechercherVehiculesTarifSuperieur(tarif);
    }

    // 9. Tarif inférieur à un montant
    @GetMapping("/vehicules/tarif-inferieur")
    public List<VehiculeRechercheDTO> rechercherTarifInferieur(
            @RequestParam("tarif") BigDecimal tarif) {

        return rechercheService.rechercherVehiculesTarifInferieur(tarif);
    }

    // 10. Tarif supérieur ou égal à un montant
    @GetMapping("/vehicules/tarif-superieur-ou-egal")
    public List<VehiculeRechercheDTO> rechercherTarifSuperieurOuEgal(
            @RequestParam("tarif") BigDecimal tarif) {

        return rechercheService
                .rechercherVehiculesTarifSuperieurOuEgal(tarif);
    }


    // ==========================================
    // PARTIE IV - COMBINAISON DE CRITERES
    // ==========================================

    // 11. Marque ET statut
    @GetMapping("/vehicules/marque-et-statut")
    public List<VehiculeRechercheDTO> rechercherMarqueEtStatut(
            @RequestParam("marque") String marque,
            @RequestParam("statut") StatutVehicule statut) {

        return rechercheService
                .rechercherVehiculesParMarqueEtStatut(marque, statut);
    }

    // 12. Catégorie SUV OU BERLINE
    @GetMapping("/vehicules/categories")
    public List<VehiculeRechercheDTO> rechercherCategories(
            @RequestParam("categorie1") CategorieVehicule categorie1,
            @RequestParam("categorie2") CategorieVehicule categorie2) {

        return rechercheService
                .rechercherVehiculesParCategorieOuCategorie(
                        categorie1, categorie2);
    }

    // 13. Marque ET tarif inférieur
    @GetMapping("/vehicules/marque-et-tarif-inferieur")
    public List<VehiculeRechercheDTO> rechercherMarqueEtTarifInferieur(
            @RequestParam("marque") String marque,
            @RequestParam("tarif") BigDecimal tarif) {

        return rechercheService
                .rechercherVehiculesParMarqueEtTarifInferieur(
                        marque, tarif);
    }


    // ==========================================
    // PARTIE V - RECHERCHES PAR DATE
    // ==========================================

    // 14. Date de début postérieure à une date
    @GetMapping("/reservations/date-debut-apres")
    public List<ReservationRechercheDTO> rechercherDateDebutApres(
            @RequestParam("date") LocalDate date) {

        return rechercheService
                .rechercherReservationsDateDebutApres(date);
    }

    // 15. Date de fin antérieure à une date
    @GetMapping("/reservations/date-fin-avant")
    public List<ReservationRechercheDTO> rechercherDateFinAvant(
            @RequestParam("date") LocalDate date) {

        return rechercheService
                .rechercherReservationsDateFinAvant(date);
    }

    // 16. Date de fin comprise entre deux dates
    @GetMapping("/maintenances/date-fin-entre")
    public List<MaintenanceRechercheDTO> rechercherDateFinEntre(
            @RequestParam("dateDebut") LocalDate dateDebut,
            @RequestParam("dateFin") LocalDate dateFin) {

        return rechercheService
                .rechercherMaintenancesDateFinEntre(dateDebut, dateFin);
    }


    // ==========================================
    // PARTIE VI - TRI DES RESULTATS
    // ==========================================

    // 17. Véhicules disponibles classés par tarif croissant
    @GetMapping("/vehicules/disponibles/tarif-croissant")
    public List<VehiculeRechercheDTO> rechercherDisponiblesTarifCroissant() {

        return rechercheService
                .rechercherVehiculesDisponiblesTarifCroissant();
    }

    // 18. Tous les véhicules classés par tarif décroissant
    @GetMapping("/vehicules/tarif-decroissant")
    public List<VehiculeRechercheDTO> rechercherTousTarifDecroissant() {

        return rechercheService
                .rechercherTousVehiculesTarifDecroissant();
    }
}