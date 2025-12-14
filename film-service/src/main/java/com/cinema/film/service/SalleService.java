package com.cinema.film.service;

import com.cinema.film.dto.SalleDTO;
import com.cinema.film.model.Salle;
import com.cinema.film.repository.SalleRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class SalleService {

    private final SalleRepository salleRepository;

    public List<SalleDTO> getAllSalles() {
        return salleRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public SalleDTO getSalleById(Long id) {
        Salle salle = salleRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Salle non trouvée avec l'id: " + id));
        return toDTO(salle);
    }

    public SalleDTO createSalle(SalleDTO salleDTO) {
        if (salleRepository.existsByNumero(salleDTO.getNumero())) {
            throw new IllegalArgumentException("Une salle avec ce numéro existe déjà");
        }
        Salle salle = toEntity(salleDTO);
        salle = salleRepository.save(salle);
        return toDTO(salle);
    }

    public SalleDTO updateSalle(Long id, SalleDTO salleDTO) {
        Salle existingSalle = salleRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Salle non trouvée avec l'id: " + id));
        
        existingSalle.setNumero(salleDTO.getNumero());
        existingSalle.setCapacite(salleDTO.getCapacite());
        
        existingSalle = salleRepository.save(existingSalle);
        return toDTO(existingSalle);
    }

    public void deleteSalle(Long id) {
        if (!salleRepository.existsById(id)) {
            throw new EntityNotFoundException("Salle non trouvée avec l'id: " + id);
        }
        salleRepository.deleteById(id);
    }

    // Mapper methods
    public SalleDTO toDTO(Salle salle) {
        SalleDTO dto = new SalleDTO();
        dto.setId(salle.getId());
        dto.setNumero(salle.getNumero());
        dto.setCapacite(salle.getCapacite());
        return dto;
    }

    public Salle toEntity(SalleDTO dto) {
        Salle salle = new Salle();
        salle.setId(dto.getId());
        salle.setNumero(dto.getNumero());
        salle.setCapacite(dto.getCapacite());
        return salle;
    }
}
