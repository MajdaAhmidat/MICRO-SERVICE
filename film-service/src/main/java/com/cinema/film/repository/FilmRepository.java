package com.cinema.film.repository;

import com.cinema.film.model.Film;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FilmRepository extends JpaRepository<Film, Long> {
    List<Film> findByTitreContainingIgnoreCase(String titre);
    List<Film> findByRealisateurContainingIgnoreCase(String realisateur);
}
