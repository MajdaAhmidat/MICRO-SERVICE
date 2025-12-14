package com.cinema.reservation.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SeanceDTO {
    private Long id;
    private Long filmId;
    private FilmDTO film;
    private Long salleId;
    private SalleDTO salle;
    private LocalDateTime heureDebut;
    private LocalDateTime heureFin;
    private Integer placesDisponibles;
}
