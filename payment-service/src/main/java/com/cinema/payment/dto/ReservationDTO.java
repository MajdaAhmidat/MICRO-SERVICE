package com.cinema.payment.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReservationDTO {
    private Long id;
    private Long seanceId;
    private Long utilisateurId;
    private Integer placesReservees;
    private String statut;
    private LocalDateTime dateReservation;
}
