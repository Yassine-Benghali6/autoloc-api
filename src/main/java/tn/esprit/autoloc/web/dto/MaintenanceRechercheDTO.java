package tn.esprit.autoloc.web.dto;

import tn.esprit.autoloc.domain.Maintenance;

import java.time.LocalDate;

public record MaintenanceRechercheDTO(
        Long idMaintenance,
        LocalDate dateDebut,
        LocalDate dateFin,
        String description,
        Long idVehicule
) {
    public static MaintenanceRechercheDTO from(Maintenance m) {
        return new MaintenanceRechercheDTO(
                m.getIdMaintenance(),
                m.getDateDebut(),
                m.getDateFin(),
                m.getDescription(),
                m.getVehicule() == null ? null : m.getVehicule().getIdVehicule()
        );
    }
}