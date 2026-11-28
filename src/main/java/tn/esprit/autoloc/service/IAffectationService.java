package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.domain.Vehicule;

public interface IAffectationService {

    // Affectation et désaffectation des employés
    Employe desaffecterEmploye(Long idEmploye);

    Employe affecterEmploye(Long idEmploye, Long idAgence);

    // Affectation des véhicules
    Vehicule affecterVehicule(Long idVehicule, Long idAgence);

    // Affectation et désaffectation des équipements
    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);

    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);
}