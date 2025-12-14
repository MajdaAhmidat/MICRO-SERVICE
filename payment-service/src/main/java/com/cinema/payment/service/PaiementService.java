package com.cinema.payment.service;

import com.cinema.payment.client.ReservationServiceClient;
import com.cinema.payment.dto.PaiementDTO;
import com.cinema.payment.dto.ReservationDTO;
import com.cinema.payment.model.Paiement;
import com.cinema.payment.model.StatutPaiement;
import com.cinema.payment.repository.PaiementRepository;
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
public class PaiementService {

    private final PaiementRepository paiementRepository;
    private final ReservationServiceClient reservationServiceClient;

    public List<PaiementDTO> getAllPaiements() {
        return paiementRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public PaiementDTO getPaiementById(Long id) {
        Paiement paiement = paiementRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Paiement non trouvé avec l'id: " + id));
        return toDTO(paiement);
    }

    public PaiementDTO getPaiementByReservationId(Long reservationId) {
        Paiement paiement = paiementRepository.findByReservationId(reservationId)
                .orElseThrow(() -> new EntityNotFoundException("Paiement non trouvé pour la réservation: " + reservationId));
        return toDTO(paiement);
    }

    public PaiementDTO createPaiement(PaiementDTO paiementDTO) {
        // Check if payment already exists for this reservation
        if (paiementRepository.existsByReservationId(paiementDTO.getReservationId())) {
            throw new IllegalArgumentException("Un paiement existe déjà pour cette réservation");
        }

        // Verify reservation exists
        ReservationDTO reservation = reservationServiceClient.getReservationById(paiementDTO.getReservationId());
        if (reservation == null) {
            throw new EntityNotFoundException("Réservation non trouvée avec l'id: " + paiementDTO.getReservationId());
        }

        // Create payment
        Paiement paiement = new Paiement();
        paiement.setReservationId(paiementDTO.getReservationId());
        paiement.setMontant(paiementDTO.getMontant());
        paiement.setStatut(StatutPaiement.EN_COURS);
        paiement.setDatePaiement(LocalDateTime.now());

        paiement = paiementRepository.save(paiement);
        return toDTO(paiement);
    }

    public PaiementDTO processPayment(Long paiementId) {
        Paiement paiement = paiementRepository.findById(paiementId)
                .orElseThrow(() -> new EntityNotFoundException("Paiement non trouvé avec l'id: " + paiementId));

        if (paiement.getStatut() != StatutPaiement.EN_COURS) {
            throw new IllegalStateException("Ce paiement a déjà été traité");
        }

        // Simulate payment processing (in real app, integrate with payment gateway)
        boolean paymentSuccess = simulatePaymentProcessing(paiement);

        if (paymentSuccess) {
            paiement.setStatut(StatutPaiement.REUSSI);
            // Confirm reservation in reservation-service
            try {
                reservationServiceClient.confirmReservation(paiement.getReservationId());
            } catch (Exception e) {
                // Log error but don't fail the payment
                System.err.println("Failed to confirm reservation: " + e.getMessage());
            }
        } else {
            paiement.setStatut(StatutPaiement.ECHOUE);
        }

        paiement = paiementRepository.save(paiement);
        return toDTO(paiement);
    }

    public PaiementDTO createAndProcessPayment(PaiementDTO paiementDTO) {
        PaiementDTO created = createPaiement(paiementDTO);
        return processPayment(created.getId());
    }

    private boolean simulatePaymentProcessing(Paiement paiement) {
        // Simulate payment processing - in real app, this would call a payment gateway
        // For demo, payments always succeed
        return true;
    }

    public void deletePaiement(Long id) {
        if (!paiementRepository.existsById(id)) {
            throw new EntityNotFoundException("Paiement non trouvé avec l'id: " + id);
        }
        paiementRepository.deleteById(id);
    }

    // Mapper methods
    public PaiementDTO toDTO(Paiement paiement) {
        PaiementDTO dto = new PaiementDTO();
        dto.setId(paiement.getId());
        dto.setReservationId(paiement.getReservationId());
        dto.setMontant(paiement.getMontant());
        dto.setStatut(paiement.getStatut());
        dto.setDatePaiement(paiement.getDatePaiement());

        // Fetch reservation details from reservation-service
        try {
            ReservationDTO reservation = reservationServiceClient.getReservationById(paiement.getReservationId());
            dto.setReservation(reservation);
        } catch (Exception e) {
            // If reservation-service is unavailable, reservation will be null
        }

        return dto;
    }
}
