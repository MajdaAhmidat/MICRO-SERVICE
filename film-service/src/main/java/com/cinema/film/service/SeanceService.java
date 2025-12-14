package com.cinema.film.service;

import com.cinema.film.dto.SeanceDTO;
import com.cinema.film.model.Film;
import com.cinema.film.model.Salle;
import com.cinema.film.model.Seance;
import com.cinema.film.repository.FilmRepository;
import com.cinema.film.repository.SalleRepository;
import com.cinema.film.repository.SeanceRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class SeanceService {

    private final SeanceRepository seanceRepository;
    private final FilmRepository filmRepository;
    private final SalleRepository salleRepository;
    private final FilmService filmService;
    private final SalleService salleService;

    public List<SeanceDTO> getAllSeances() {
        return seanceRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public SeanceDTO getSeanceById(Long id) {
        Seance seance = seanceRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Séance non trouvée avec l'id: " + id));
        return toDTO(seance);
    }

    public List<SeanceDTO> getSeancesByFilmId(Long filmId) {
        return seanceRepository.findByFilmId(filmId).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public List<SeanceDTO> getUpcomingSeancesByFilmId(Long filmId) {
        return seanceRepository.findByFilmIdAndHeureDebutAfter(filmId, LocalDateTime.now()).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public SeanceDTO createSeance(SeanceDTO seanceDTO) {
        Film film = filmRepository.findById(seanceDTO.getFilmId())
                .orElseThrow(() -> new EntityNotFoundException("Film non trouvé avec l'id: " + seanceDTO.getFilmId()));
        
        Salle salle = salleRepository.findById(seanceDTO.getSalleId())
                .orElseThrow(() -> new EntityNotFoundException("Salle non trouvée avec l'id: " + seanceDTO.getSalleId()));

        Seance seance = new Seance();
        seance.setFilm(film);
        seance.setSalle(salle);
        seance.setHeureDebut(seanceDTO.getHeureDebut());
        seance.setHeureFin(seanceDTO.getHeureFin());
        seance.setPlacesDisponibles(seanceDTO.getPlacesDisponibles() != null ? 
                seanceDTO.getPlacesDisponibles() : salle.getCapacite());

        seance = seanceRepository.save(seance);
        return toDTO(seance);
    }

    public SeanceDTO updateSeance(Long id, SeanceDTO seanceDTO) {
        Seance existingSeance = seanceRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Séance non trouvée avec l'id: " + id));

        if (seanceDTO.getFilmId() != null) {
            Film film = filmRepository.findById(seanceDTO.getFilmId())
                    .orElseThrow(() -> new EntityNotFoundException("Film non trouvé avec l'id: " + seanceDTO.getFilmId()));
            existingSeance.setFilm(film);
        }

        if (seanceDTO.getSalleId() != null) {
            Salle salle = salleRepository.findById(seanceDTO.getSalleId())
                    .orElseThrow(() -> new EntityNotFoundException("Salle non trouvée avec l'id: " + seanceDTO.getSalleId()));
            existingSeance.setSalle(salle);
        }

        if (seanceDTO.getHeureDebut() != null) {
            existingSeance.setHeureDebut(seanceDTO.getHeureDebut());
        }
        if (seanceDTO.getHeureFin() != null) {
            existingSeance.setHeureFin(seanceDTO.getHeureFin());
        }
        if (seanceDTO.getPlacesDisponibles() != null) {
            existingSeance.setPlacesDisponibles(seanceDTO.getPlacesDisponibles());
        }

        existingSeance = seanceRepository.save(existingSeance);
        return toDTO(existingSeance);
    }

    public void deleteSeance(Long id) {
        if (!seanceRepository.existsById(id)) {
            throw new EntityNotFoundException("Séance non trouvée avec l'id: " + id);
        }
        seanceRepository.deleteById(id);
    }

    public boolean updatePlacesDisponibles(Long seanceId, int placesToReserve) {
        Seance seance = seanceRepository.findById(seanceId)
                .orElseThrow(() -> new EntityNotFoundException("Séance non trouvée avec l'id: " + seanceId));
        
        if (seance.getPlacesDisponibles() >= placesToReserve) {
            seance.setPlacesDisponibles(seance.getPlacesDisponibles() - placesToReserve);
            seanceRepository.save(seance);
            return true;
        }
        return false;
    }

    // Mapper methods
    public SeanceDTO toDTO(Seance seance) {
        SeanceDTO dto = new SeanceDTO();
        dto.setId(seance.getId());
        dto.setFilmId(seance.getFilm().getId());
        dto.setFilm(filmService.toDTO(seance.getFilm()));
        dto.setSalleId(seance.getSalle().getId());
        dto.setSalle(salleService.toDTO(seance.getSalle()));
        dto.setHeureDebut(seance.getHeureDebut());
        dto.setHeureFin(seance.getHeureFin());
        dto.setPlacesDisponibles(seance.getPlacesDisponibles());
        return dto;
    }
}
