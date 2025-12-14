package com.cinema.reservation.service;

import com.cinema.reservation.client.FilmServiceClient;
import com.cinema.reservation.dto.ReservationDTO;
import com.cinema.reservation.dto.SeanceDTO;
import com.cinema.reservation.model.Reservation;
import com.cinema.reservation.model.StatutReservation;
import com.cinema.reservation.model.Utilisateur;
import com.cinema.reservation.repository.ReservationRepository;
import com.cinema.reservation.repository.UtilisateurRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final UtilisateurRepository utilisateurRepository;
    private final UtilisateurService utilisateurService;
    private final FilmServiceClient filmServiceClient;

    public List<ReservationDTO> getAllReservations() {
        return reservationRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public ReservationDTO getReservationById(Long id) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Réservation non trouvée avec l'id: " + id));
        return toDTO(reservation);
    }

    public List<ReservationDTO> getReservationsByUtilisateurId(Long utilisateurId) {
        return reservationRepository.findByUtilisateurId(utilisateurId).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public List<ReservationDTO> getReservationsBySeanceId(Long seanceId) {
        return reservationRepository.findBySeanceId(seanceId).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public ReservationDTO createReservation(ReservationDTO reservationDTO) {
        // Verify seance exists and has available places
        SeanceDTO seance = filmServiceClient.getSeanceById(reservationDTO.getSeanceId());
        if (seance == null) {
            throw new EntityNotFoundException("Séance non trouvée avec l'id: " + reservationDTO.getSeanceId());
        }
        
        if (seance.getPlacesDisponibles() < reservationDTO.getPlacesReservees()) {
            throw new IllegalArgumentException("Pas assez de places disponibles. Disponibles: " + 
                    seance.getPlacesDisponibles() + ", Demandées: " + reservationDTO.getPlacesReservees());
        }

        // Get or create user
        Utilisateur utilisateur = utilisateurRepository.findById(reservationDTO.getUtilisateurId())
                .orElseThrow(() -> new EntityNotFoundException("Utilisateur non trouvé avec l'id: " + reservationDTO.getUtilisateurId()));

        // Reserve places in film-service
        boolean reserved = filmServiceClient.reservePlaces(reservationDTO.getSeanceId(), reservationDTO.getPlacesReservees());
        if (!reserved) {
            throw new IllegalStateException("Impossible de réserver les places");
        }

        // Create reservation
        Reservation reservation = new Reservation();
        reservation.setSeanceId(reservationDTO.getSeanceId());
        reservation.setUtilisateur(utilisateur);
        reservation.setPlacesReservees(reservationDTO.getPlacesReservees());
        reservation.setStatut(StatutReservation.EN_ATTENTE);
        reservation.setDateReservation(LocalDateTime.now());

        reservation = reservationRepository.save(reservation);
        return toDTO(reservation);
    }

    public ReservationDTO updateReservationStatut(Long id, StatutReservation newStatut) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Réservation non trouvée avec l'id: " + id));
        
        reservation.setStatut(newStatut);
        reservation = reservationRepository.save(reservation);
        return toDTO(reservation);
    }

    public ReservationDTO confirmReservation(Long id) {
        return updateReservationStatut(id, StatutReservation.CONFIRMEE);
    }

    public ReservationDTO cancelReservation(Long id) {
        return updateReservationStatut(id, StatutReservation.ANNULEE);
    }

    public void deleteReservation(Long id) {
        if (!reservationRepository.existsById(id)) {
            throw new EntityNotFoundException("Réservation non trouvée avec l'id: " + id);
        }
        reservationRepository.deleteById(id);
    }

    // Mapper methods
    public ReservationDTO toDTO(Reservation reservation) {
        ReservationDTO dto = new ReservationDTO();
        dto.setId(reservation.getId());
        dto.setSeanceId(reservation.getSeanceId());
        dto.setUtilisateurId(reservation.getUtilisateur().getId());
        dto.setUtilisateur(utilisateurService.toDTO(reservation.getUtilisateur()));
        dto.setPlacesReservees(reservation.getPlacesReservees());
        dto.setStatut(reservation.getStatut());
        dto.setDateReservation(reservation.getDateReservation());
        
        // Fetch seance details from film-service
        try {
            SeanceDTO seance = filmServiceClient.getSeanceById(reservation.getSeanceId());
            dto.setSeance(seance);
        } catch (Exception e) {
            // If film-service is unavailable, seance will be null
        }
        
        return dto;
    }
}
