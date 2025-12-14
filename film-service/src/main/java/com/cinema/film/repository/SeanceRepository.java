package com.cinema.film.repository;

import com.cinema.film.model.Seance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface SeanceRepository extends JpaRepository<Seance, Long> {
    List<Seance> findByFilmId(Long filmId);
    List<Seance> findBySalleId(Long salleId);
    List<Seance> findByHeureDebutBetween(LocalDateTime start, LocalDateTime end);
    List<Seance> findByFilmIdAndHeureDebutAfter(Long filmId, LocalDateTime dateTime);
}
