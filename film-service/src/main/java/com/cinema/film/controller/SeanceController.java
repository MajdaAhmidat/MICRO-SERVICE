package com.cinema.film.controller;

import com.cinema.film.dto.SeanceDTO;
import com.cinema.film.service.SeanceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/seances")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class SeanceController {

    private final SeanceService seanceService;

    @GetMapping
    public ResponseEntity<List<SeanceDTO>> getAllSeances() {
        return ResponseEntity.ok(seanceService.getAllSeances());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SeanceDTO> getSeanceById(@PathVariable Long id) {
        return ResponseEntity.ok(seanceService.getSeanceById(id));
    }

    @GetMapping("/film/{filmId}")
    public ResponseEntity<List<SeanceDTO>> getSeancesByFilmId(@PathVariable Long filmId) {
        return ResponseEntity.ok(seanceService.getSeancesByFilmId(filmId));
    }

    @GetMapping("/film/{filmId}/upcoming")
    public ResponseEntity<List<SeanceDTO>> getUpcomingSeancesByFilmId(@PathVariable Long filmId) {
        return ResponseEntity.ok(seanceService.getUpcomingSeancesByFilmId(filmId));
    }

    @PostMapping
    public ResponseEntity<SeanceDTO> createSeance(@Valid @RequestBody SeanceDTO seanceDTO) {
        SeanceDTO created = seanceService.createSeance(seanceDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SeanceDTO> updateSeance(@PathVariable Long id, @Valid @RequestBody SeanceDTO seanceDTO) {
        return ResponseEntity.ok(seanceService.updateSeance(id, seanceDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSeance(@PathVariable Long id) {
        seanceService.deleteSeance(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/reserve")
    public ResponseEntity<Map<String, Object>> reservePlaces(
            @PathVariable Long id,
            @RequestParam int places) {
        boolean success = seanceService.updatePlacesDisponibles(id, places);
        if (success) {
            return ResponseEntity.ok(Map.of("success", true, "message", "Places réservées avec succès"));
        } else {
            return ResponseEntity.badRequest().body(Map.of("success", false, "message", "Pas assez de places disponibles"));
        }
    }
}
