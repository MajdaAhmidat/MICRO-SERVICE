package com.cinema.reservation.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FilmDTO {
    private Long id;
    private String titre;
    private String description;
    private Integer duree;
    private String realisateur;
    private LocalDate dateSortie;
}
