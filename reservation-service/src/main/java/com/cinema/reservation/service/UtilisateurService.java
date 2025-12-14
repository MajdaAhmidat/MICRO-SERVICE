package com.cinema.reservation.service;

import com.cinema.reservation.dto.UtilisateurDTO;
import com.cinema.reservation.model.Utilisateur;
import com.cinema.reservation.repository.UtilisateurRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class UtilisateurService {

    private final UtilisateurRepository utilisateurRepository;

    public List<UtilisateurDTO> getAllUtilisateurs() {
        return utilisateurRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public UtilisateurDTO getUtilisateurById(Long id) {
        Utilisateur utilisateur = utilisateurRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Utilisateur non trouvé avec l'id: " + id));
        return toDTO(utilisateur);
    }

    public UtilisateurDTO getUtilisateurByEmail(String email) {
        Utilisateur utilisateur = utilisateurRepository.findByEmail(email)
                .orElseThrow(() -> new EntityNotFoundException("Utilisateur non trouvé avec l'email: " + email));
        return toDTO(utilisateur);
    }

    public UtilisateurDTO createUtilisateur(UtilisateurDTO utilisateurDTO) {
        if (utilisateurRepository.existsByEmail(utilisateurDTO.getEmail())) {
            throw new IllegalArgumentException("Un utilisateur avec cet email existe déjà");
        }
        Utilisateur utilisateur = toEntity(utilisateurDTO);
        utilisateur = utilisateurRepository.save(utilisateur);
        return toDTO(utilisateur);
    }

    public UtilisateurDTO updateUtilisateur(Long id, UtilisateurDTO utilisateurDTO) {
        Utilisateur existingUtilisateur = utilisateurRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Utilisateur non trouvé avec l'id: " + id));
        
        existingUtilisateur.setNom(utilisateurDTO.getNom());
        existingUtilisateur.setEmail(utilisateurDTO.getEmail());
        
        existingUtilisateur = utilisateurRepository.save(existingUtilisateur);
        return toDTO(existingUtilisateur);
    }

    public void deleteUtilisateur(Long id) {
        if (!utilisateurRepository.existsById(id)) {
            throw new EntityNotFoundException("Utilisateur non trouvé avec l'id: " + id);
        }
        utilisateurRepository.deleteById(id);
    }

    public UtilisateurDTO getOrCreateUtilisateur(UtilisateurDTO utilisateurDTO) {
        return utilisateurRepository.findByEmail(utilisateurDTO.getEmail())
                .map(this::toDTO)
                .orElseGet(() -> createUtilisateur(utilisateurDTO));
    }

    // Mapper methods
    public UtilisateurDTO toDTO(Utilisateur utilisateur) {
        UtilisateurDTO dto = new UtilisateurDTO();
        dto.setId(utilisateur.getId());
        dto.setNom(utilisateur.getNom());
        dto.setEmail(utilisateur.getEmail());
        return dto;
    }

    public Utilisateur toEntity(UtilisateurDTO dto) {
        Utilisateur utilisateur = new Utilisateur();
        utilisateur.setId(dto.getId());
        utilisateur.setNom(dto.getNom());
        utilisateur.setEmail(dto.getEmail());
        return utilisateur;
    }
}
