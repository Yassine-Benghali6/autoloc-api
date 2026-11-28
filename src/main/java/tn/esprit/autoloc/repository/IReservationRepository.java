
package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import tn.esprit.autoloc.domain.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface IReservationRepository
        extends JpaRepository<Reservation, Long> {

    // 14. Réservations dont la date de début est après une date
    List<Reservation> findByDateDebutAfter(LocalDate date);

    // 15. Réservations dont la date de fin est avant une date
    List<Reservation> findByDateFinBefore(LocalDate date);
}
