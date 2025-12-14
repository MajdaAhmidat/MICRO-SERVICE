package com.cinema.reservation.repository;

import com.cinema.reservation.model.Reservation;
import com.cinema.reservation.model.StatutReservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findByUtilisateurId(Long utilisateurId);
    List<Reservation> findBySeanceId(Long seanceId);
    List<Reservation> findByStatut(StatutReservation statut);
    List<Reservation> findByUtilisateurIdAndStatut(Long utilisateurId, StatutReservation statut);
}
