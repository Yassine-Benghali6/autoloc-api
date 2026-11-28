package tn.esprit.autoloc.web.dto;

import tn.esprit.autoloc.domain.Agence;

public record AgenceRechercheDTO(
        Long idAgence,
        String nom,
        String ville,
        String adresse,
        String telephone
) {
    public static AgenceRechercheDTO from(Agence a) {
        return new AgenceRechercheDTO(
                a.getIdAgence(),
                a.getNom(),
                a.getVille(),
                a.getAdresse(),
                a.getTelephone()
        );
    }
}