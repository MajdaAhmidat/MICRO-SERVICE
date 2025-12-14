package com.cinema.payment.dto;

import com.cinema.payment.model.StatutPaiement;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaiementDTO {
    private Long id;
    
    @NotNull(message = "L'ID de la réservation est obligatoire")
    private Long reservationId;
    
    private ReservationDTO reservation;
    
    @NotNull(message = "Le montant est obligatoire")
    @Positive(message = "Le montant doit être positif")
    private Double montant;
    
    private StatutPaiement statut;
    
    private LocalDateTime datePaiement;
}
