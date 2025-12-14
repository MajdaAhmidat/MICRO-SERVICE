package com.cinema.film.repository;

import com.cinema.film.model.Salle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SalleRepository extends JpaRepository<Salle, Long> {
    Optional<Salle> findByNumero(String numero);
    boolean existsByNumero(String numero);
}
