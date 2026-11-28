
package tn.esprit.autoloc.service;

import jakarta.persistence.EntityNotFoundException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.Vehicule;

import tn.esprit.autoloc.repository.IAgenceRepository;
import tn.esprit.autoloc.repository.IEmployeRepository;
import tn.esprit.autoloc.repository.IEquipementRepository;
import tn.esprit.autoloc.repository.IVehiculeRepository;

import java.util.Objects;

@Service
@Transactional
public class AffectationServiceImpl implements IAffectationService {

    private final IEmployeRepository employeRepository;
    private final IAgenceRepository agenceRepository;
    private final IVehiculeRepository vehiculeRepository;
    private final IEquipementRepository equipementRepository;

    // Injection des dépendances par constructeur
    public AffectationServiceImpl(
            IEmployeRepository employeRepository,
            IAgenceRepository agenceRepository,
            IVehiculeRepository vehiculeRepository,
            IEquipementRepository equipementRepository) {

        this.employeRepository = employeRepository;
        this.agenceRepository = agenceRepository;
        this.vehiculeRepository = vehiculeRepository;
        this.equipementRepository = equipementRepository;
    }

    // 1. Désaffecter un employé de son agence
    @Override
    public Employe desaffecterEmploye(Long idEmploye) {

        Employe employe = employeRepository.findById(idEmploye)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Employé introuvable : " + idEmploye));

        Agence agenceActuelle = employe.getAgence();

        if (agenceActuelle == null) {
            throw new IllegalStateException(
                    "Cet employé n'est affecté à aucune agence.");
        }

        // Mettre à jour le côté inverse de la relation
        agenceActuelle.getEmployes().removeIf(
                e -> Objects.equals(e.getIdEmploye(), idEmploye));

        // Désaffecter l'employé
        employe.setAgence(null);

        return employeRepository.save(employe);
    }

    // 2. Affecter un employé à une agence
    @Override
    public Employe affecterEmploye(Long idEmploye, Long idAgence) {

        Employe employe = employeRepository.findById(idEmploye)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Employé introuvable : " + idEmploye));

        Agence agence = agenceRepository.findById(idAgence)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Agence introuvable : " + idAgence));

        // L'employé doit d'abord être désaffecté
        if (employe.getAgence() != null) {
            throw new IllegalStateException(
                    "L'employé est déjà affecté à une agence. "
                            + "Désaffectez-le avant de le transférer.");
        }

        employe.setAgence(agence);

        // Mettre à jour le côté inverse de la relation
        boolean dejaPresent = agence.getEmployes().stream()
                .anyMatch(e -> Objects.equals(
                        e.getIdEmploye(), idEmploye));

        if (!dejaPresent) {
            agence.getEmployes().add(employe);
        }

        return employeRepository.save(employe);
    }

    // 3. Affecter un véhicule à une agence
    @Override
    public Vehicule affecterVehicule(Long idVehicule, Long idAgence) {

        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Véhicule introuvable : " + idVehicule));

        Agence nouvelleAgence = agenceRepository.findById(idAgence)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Agence introuvable : " + idAgence));

        Agence ancienneAgence = vehicule.getAgence();

        // Retirer le véhicule de l'ancienne agence
        if (ancienneAgence != null) {
            ancienneAgence.getVehicules().removeIf(
                    v -> Objects.equals(
                            v.getIdVehicule(), idVehicule));
        }

        // Affecter le véhicule à la nouvelle agence
        vehicule.setAgence(nouvelleAgence);

        // Mettre à jour le côté inverse de la relation
        boolean dejaPresent = nouvelleAgence.getVehicules().stream()
                .anyMatch(v -> Objects.equals(
                        v.getIdVehicule(), idVehicule));

        if (!dejaPresent) {
            nouvelleAgence.getVehicules().add(vehicule);
        }

        return vehiculeRepository.save(vehicule);
    }

    // 4. Affecter un équipement à un véhicule
    @Override
    public Vehicule affecterEquipement(
            Long idVehicule, Long idEquipement) {

        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Véhicule introuvable : " + idVehicule));

        Equipement equipement =
                equipementRepository.findById(idEquipement)
                        .orElseThrow(() -> new EntityNotFoundException(
                                "Équipement introuvable : " + idEquipement));

        // Vérifier si l'équipement est déjà affecté
        boolean dejaAffecte = vehicule.getEquipements().stream()
                .anyMatch(e -> Objects.equals(
                        e.getIdEquipement(), idEquipement));

        if (!dejaAffecte) {

            // Côté propriétaire de la relation ManyToMany
            vehicule.getEquipements().add(equipement);

            // Synchroniser le côté inverse
            boolean dejaPresent = equipement.getVehicules().stream()
                    .anyMatch(v -> Objects.equals(
                            v.getIdVehicule(), idVehicule));

            if (!dejaPresent) {
                equipement.getVehicules().add(vehicule);
            }
        }

        return vehiculeRepository.save(vehicule);
    }

    // 5. Désaffecter un équipement d'un véhicule
    @Override
    public Vehicule desaffecterEquipement(
            Long idVehicule, Long idEquipement) {

        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Véhicule introuvable : " + idVehicule));

        Equipement equipement =
                equipementRepository.findById(idEquipement)
                        .orElseThrow(() -> new EntityNotFoundException(
                                "Équipement introuvable : " + idEquipement));

        // Retirer l'équipement du véhicule
        boolean supprime = vehicule.getEquipements().removeIf(
                e -> Objects.equals(
                        e.getIdEquipement(), idEquipement));

        if (!supprime) {
            throw new IllegalStateException(
                    "Cet équipement n'est pas affecté à ce véhicule.");
        }

        // Synchroniser le côté inverse
        equipement.getVehicules().removeIf(
                v -> Objects.equals(
                        v.getIdVehicule(), idVehicule));

        return vehiculeRepository.save(vehicule);
    }
}
