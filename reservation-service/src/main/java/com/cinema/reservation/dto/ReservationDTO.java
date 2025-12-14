package com.cinema.reservation.dto;

import com.cinema.reservation.model.StatutReservation;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReservationDTO {
    private Long id;
    
    @NotNull(message = "L'ID de la séance est obligatoire")
    private Long seanceId;
    
    private SeanceDTO seance;
    
    @NotNull(message = "L'ID de l'utilisateur est obligatoire")
    private Long utilisateurId;
    
    private UtilisateurDTO utilisateur;
    
    @NotNull(message = "Le nombre de places est obligatoire")
    @Positive(message = "Le nombre de places doit être positif")
    private Integer placesReservees;
    
    private StatutReservation statut;
    
    private LocalDateTime dateReservation;
}
