package com.cinema.film.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "seances")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Seance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "film_id", nullable = false)
    @NotNull(message = "Le film est obligatoire")
    private Film film;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "salle_id", nullable = false)
    @NotNull(message = "La salle est obligatoire")
    private Salle salle;

    @NotNull(message = "L'heure de début est obligatoire")
    @Column(nullable = false)
    private LocalDateTime heureDebut;

    @NotNull(message = "L'heure de fin est obligatoire")
    @Column(nullable = false)
    private LocalDateTime heureFin;

    @NotNull(message = "Le nombre de places disponibles est obligatoire")
    @Positive(message = "Le nombre de places doit être positif")
    private Integer placesDisponibles;
}
