package com.cinema.film.service;

import com.cinema.film.dto.FilmDTO;
import com.cinema.film.model.Film;
import com.cinema.film.repository.FilmRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class FilmService {

    private final FilmRepository filmRepository;

    public List<FilmDTO> getAllFilms() {
        return filmRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public FilmDTO getFilmById(Long id) {
        Film film = filmRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Film non trouvé avec l'id: " + id));
        return toDTO(film);
    }

    public FilmDTO createFilm(FilmDTO filmDTO) {
        Film film = toEntity(filmDTO);
        film = filmRepository.save(film);
        return toDTO(film);
    }

    public FilmDTO updateFilm(Long id, FilmDTO filmDTO) {
        Film existingFilm = filmRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Film non trouvé avec l'id: " + id));
        
        existingFilm.setTitre(filmDTO.getTitre());
        existingFilm.setDescription(filmDTO.getDescription());
        existingFilm.setDuree(filmDTO.getDuree());
        existingFilm.setRealisateur(filmDTO.getRealisateur());
        existingFilm.setDateSortie(filmDTO.getDateSortie());
        
        existingFilm = filmRepository.save(existingFilm);
        return toDTO(existingFilm);
    }

    public void deleteFilm(Long id) {
        if (!filmRepository.existsById(id)) {
            throw new EntityNotFoundException("Film non trouvé avec l'id: " + id);
        }
        filmRepository.deleteById(id);
    }

    public List<FilmDTO> searchByTitre(String titre) {
        return filmRepository.findByTitreContainingIgnoreCase(titre).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    // Mapper methods
    public FilmDTO toDTO(Film film) {
        FilmDTO dto = new FilmDTO();
        dto.setId(film.getId());
        dto.setTitre(film.getTitre());
        dto.setDescription(film.getDescription());
        dto.setDuree(film.getDuree());
        dto.setRealisateur(film.getRealisateur());
        dto.setDateSortie(film.getDateSortie());
        return dto;
    }

    public Film toEntity(FilmDTO dto) {
        Film film = new Film();
        film.setId(dto.getId());
        film.setTitre(dto.getTitre());
        film.setDescription(dto.getDescription());
        film.setDuree(dto.getDuree());
        film.setRealisateur(dto.getRealisateur());
        film.setDateSortie(dto.getDateSortie());
        return film;
    }
}
