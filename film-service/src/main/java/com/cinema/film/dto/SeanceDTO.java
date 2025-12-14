package com.cinema.film.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SeanceDTO {
    private Long id;
    
    @NotNull(message = "L'ID du film est obligatoire")
    private Long filmId;
    
    private FilmDTO film;
    
    @NotNull(message = "L'ID de la salle est obligatoire")
    private Long salleId;
    
    private SalleDTO salle;
    
    @NotNull(message = "L'heure de début est obligatoire")
    private LocalDateTime heureDebut;
    
    @NotNull(message = "L'heure de fin est obligatoire")
    private LocalDateTime heureFin;
    
    @NotNull(message = "Le nombre de places disponibles est obligatoire")
    @Positive(message = "Le nombre de places doit être positif")
    private Integer placesDisponibles;
}
