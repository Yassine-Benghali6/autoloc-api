package tn.esprit.autoloc.web.dto;

import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;

import java.math.BigDecimal;

public record VehiculeRechercheDTO(
        Long idVehicule,
        String immatriculation,
        String marque,
        String modele,
        CategorieVehicule categorie,
        BigDecimal tarifJournalier,
        StatutVehicule statut,
        Long idAgence
) {
    public static VehiculeRechercheDTO from(Vehicule v) {
        return new VehiculeRechercheDTO(
                v.getIdVehicule(),
                v.getImmatriculation(),
                v.getMarque(),
                v.getModele(),
                v.getCategorie(),
                v.getTarifJournalier(),
                v.getStatut(),
                v.getAgence() == null ? null : v.getAgence().getIdAgence()
        );
    }
}