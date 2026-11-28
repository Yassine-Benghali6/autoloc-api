package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;

import tn.esprit.autoloc.repository.IAgenceRepository;
import tn.esprit.autoloc.repository.IMaintenanceRepository;
import tn.esprit.autoloc.repository.IReservationRepository;
import tn.esprit.autoloc.repository.IVehiculeRepository;

import tn.esprit.autoloc.web.dto.AgenceRechercheDTO;
import tn.esprit.autoloc.web.dto.MaintenanceRechercheDTO;
import tn.esprit.autoloc.web.dto.ReservationRechercheDTO;
import tn.esprit.autoloc.web.dto.VehiculeRechercheDTO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class RechercheServiceImpl implements IRechercheService {

    private final IVehiculeRepository vehiculeRepository;
    private final IAgenceRepository agenceRepository;
    private final IReservationRepository reservationRepository;
    private final IMaintenanceRepository maintenanceRepository;

    // Injection des repositories par constructeur
    public RechercheServiceImpl(
            IVehiculeRepository vehiculeRepository,
            IAgenceRepository agenceRepository,
            IReservationRepository reservationRepository,
            IMaintenanceRepository maintenanceRepository) {

        this.vehiculeRepository = vehiculeRepository;
        this.agenceRepository = agenceRepository;
        this.reservationRepository = reservationRepository;
        this.maintenanceRepository = maintenanceRepository;
    }

    // Partie I - Recherches simples

    @Override
    public List<VehiculeRechercheDTO> rechercherVehiculesParMarque(
            String marque) {

        return vehiculeRepository.findByMarque(marque)
                .stream()
                .map(VehiculeRechercheDTO::from)
                .toList();
    }

    @Override
    public List<VehiculeRechercheDTO> rechercherVehiculesParCategorie(
            CategorieVehicule categorie) {

        return vehiculeRepository.findByCategorie(categorie)
                .stream()
                .map(VehiculeRechercheDTO::from)
                .toList();
    }

    @Override
    public List<VehiculeRechercheDTO> rechercherVehiculesParStatut(
            StatutVehicule statut) {

        return vehiculeRepository.findByStatut(statut)
                .stream()
                .map(VehiculeRechercheDTO::from)
                .toList();
    }

    @Override
    public List<AgenceRechercheDTO> rechercherAgencesParVille(
            String ville) {

        return agenceRepository.findByVille(ville)
                .stream()
                .map(AgenceRechercheDTO::from)
                .toList();
    }


    // Partie II - Recherches partielles

    @Override
    public List<VehiculeRechercheDTO> rechercherVehiculesMarqueContient(
            String texte) {

        return vehiculeRepository
                .findByMarqueContainingIgnoreCase(texte)
                .stream()
                .map(VehiculeRechercheDTO::from)
                .toList();
    }

    @Override
    public List<VehiculeRechercheDTO> rechercherVehiculesModeleCommencePar(
            String prefix) {

        return vehiculeRepository
                .findByModeleStartingWithIgnoreCase(prefix)
                .stream()
                .map(VehiculeRechercheDTO::from)
                .toList();
    }

    @Override
    public List<AgenceRechercheDTO> rechercherAgencesNomSeTerminePar(
            String suffix) {

        return agenceRepository
                .findByNomEndingWithIgnoreCase(suffix)
                .stream()
                .map(AgenceRechercheDTO::from)
                .toList();
    }


    // Partie III - Comparaisons numériques

    @Override
    public List<VehiculeRechercheDTO> rechercherVehiculesTarifSuperieur(
            BigDecimal tarif) {

        return vehiculeRepository
                .findByTarifJournalierGreaterThan(tarif)
                .stream()
                .map(VehiculeRechercheDTO::from)
                .toList();
    }

    @Override
    public List<VehiculeRechercheDTO> rechercherVehiculesTarifInferieur(
            BigDecimal tarif) {

        return vehiculeRepository
                .findByTarifJournalierLessThan(tarif)
                .stream()
                .map(VehiculeRechercheDTO::from)
                .toList();
    }

    @Override
    public List<VehiculeRechercheDTO> rechercherVehiculesTarifSuperieurOuEgal(
            BigDecimal tarif) {

        return vehiculeRepository
                .findByTarifJournalierGreaterThanEqual(tarif)
                .stream()
                .map(VehiculeRechercheDTO::from)
                .toList();
    }


    // Partie IV - Combinaison de critères

    @Override
    public List<VehiculeRechercheDTO> rechercherVehiculesParMarqueEtStatut(
            String marque, StatutVehicule statut) {

        return vehiculeRepository
                .findByMarqueAndStatut(marque, statut)
                .stream()
                .map(VehiculeRechercheDTO::from)
                .toList();
    }

    @Override
    public List<VehiculeRechercheDTO> rechercherVehiculesParCategorieOuCategorie(
            CategorieVehicule categorie1,
            CategorieVehicule categorie2) {

        return vehiculeRepository
                .findByCategorieOrCategorie(categorie1, categorie2)
                .stream()
                .map(VehiculeRechercheDTO::from)
                .toList();
    }

    @Override
    public List<VehiculeRechercheDTO> rechercherVehiculesParMarqueEtTarifInferieur(
            String marque, BigDecimal tarif) {

        return vehiculeRepository
                .findByMarqueAndTarifJournalierLessThan(marque, tarif)
                .stream()
                .map(VehiculeRechercheDTO::from)
                .toList();
    }


    // Partie V - Dates

    @Override
    public List<ReservationRechercheDTO> rechercherReservationsDateDebutApres(
            LocalDate date) {

        return reservationRepository.findByDateDebutAfter(date)
                .stream()
                .map(ReservationRechercheDTO::from)
                .toList();
    }

    @Override
    public List<ReservationRechercheDTO> rechercherReservationsDateFinAvant(
            LocalDate date) {

        return reservationRepository.findByDateFinBefore(date)
                .stream()
                .map(ReservationRechercheDTO::from)
                .toList();
    }

    @Override
    public List<MaintenanceRechercheDTO> rechercherMaintenancesDateFinEntre(
            LocalDate dateDebut, LocalDate dateFin) {

        return maintenanceRepository
                .findByDateFinBetween(dateDebut, dateFin)
                .stream()
                .map(MaintenanceRechercheDTO::from)
                .toList();
    }


    // Partie VI - Tri

    @Override
    public List<VehiculeRechercheDTO> rechercherVehiculesDisponiblesTarifCroissant() {

        return vehiculeRepository
                .findByStatutOrderByTarifJournalierAsc(
                        StatutVehicule.DISPONIBLE)
                .stream()
                .map(VehiculeRechercheDTO::from)
                .toList();
    }

    @Override
    public List<VehiculeRechercheDTO> rechercherTousVehiculesTarifDecroissant() {

        return vehiculeRepository
                .findAllByOrderByTarifJournalierDesc()
                .stream()
                .map(VehiculeRechercheDTO::from)
                .toList();
    }
}