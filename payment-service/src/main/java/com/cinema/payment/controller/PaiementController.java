package com.cinema.payment.controller;

import com.cinema.payment.dto.PaiementDTO;
import com.cinema.payment.service.PaiementService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/paiements")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class PaiementController {

    private final PaiementService paiementService;

    @GetMapping
    public ResponseEntity<List<PaiementDTO>> getAllPaiements() {
        return ResponseEntity.ok(paiementService.getAllPaiements());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PaiementDTO> getPaiementById(@PathVariable Long id) {
        return ResponseEntity.ok(paiementService.getPaiementById(id));
    }

    @GetMapping("/reservation/{reservationId}")
    public ResponseEntity<PaiementDTO> getPaiementByReservation(@PathVariable Long reservationId) {
        return ResponseEntity.ok(paiementService.getPaiementByReservationId(reservationId));
    }

    @PostMapping
    public ResponseEntity<PaiementDTO> createPaiement(@Valid @RequestBody PaiementDTO paiementDTO) {
        PaiementDTO created = paiementService.createPaiement(paiementDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PostMapping("/process")
    public ResponseEntity<PaiementDTO> createAndProcessPayment(@Valid @RequestBody PaiementDTO paiementDTO) {
        PaiementDTO processed = paiementService.createAndProcessPayment(paiementDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(processed);
    }

    @PatchMapping("/{id}/process")
    public ResponseEntity<PaiementDTO> processPayment(@PathVariable Long id) {
        return ResponseEntity.ok(paiementService.processPayment(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePaiement(@PathVariable Long id) {
        paiementService.deletePaiement(id);
        return ResponseEntity.noContent().build();
    }
}
