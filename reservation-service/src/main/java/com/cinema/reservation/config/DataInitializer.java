package com.cinema.reservation.config;

import com.cinema.reservation.model.Utilisateur;
import com.cinema.reservation.repository.UtilisateurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(UtilisateurRepository utilisateurRepository) {
        return args -> {
            // Create sample users
            utilisateurRepository.save(new Utilisateur(null, "Jean Dupont", "jean.dupont@email.com"));
            utilisateurRepository.save(new Utilisateur(null, "Marie Martin", "marie.martin@email.com"));
            utilisateurRepository.save(new Utilisateur(null, "Pierre Bernard", "pierre.bernard@email.com"));

            System.out.println("✅ Sample data initialized for Reservation Service");
        };
    }
}
