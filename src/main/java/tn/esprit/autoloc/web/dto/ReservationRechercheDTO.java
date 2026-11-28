package tn.esprit.autoloc.web.dto;

import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.StatutReservation;

import java.time.LocalDate;

public record ReservationRechercheDTO(
        Long idReservation,
        LocalDate dateDebut,
        LocalDate dateFin,
        StatutReservation statut,
        Long idClient,
        Long idVehicule
) {
    public static ReservationRechercheDTO from(Reservation r) {
        return new ReservationRechercheDTO(
                r.getIdReservation(),
                r.getDateDebut(),
                r.getDateFin(),
                r.getStatut(),
                r.getClient() == null ? null : r.getClient().getIdClient(),
                r.getVehicule() == null ? null : r.getVehicule().getIdVehicule()
        );
    }
}