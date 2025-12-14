package com.cinema.film.config;

import com.cinema.film.model.Film;
import com.cinema.film.model.Salle;
import com.cinema.film.model.Seance;
import com.cinema.film.repository.FilmRepository;
import com.cinema.film.repository.SalleRepository;
import com.cinema.film.repository.SeanceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Configuration
@RequiredArgsConstructor
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(FilmRepository filmRepository, 
                                   SalleRepository salleRepository, 
                                   SeanceRepository seanceRepository) {
        return args -> {
            // Create sample films
            Film film1 = new Film(null, "Inception", 
                    "Un voleur qui s'infiltre dans les rêves des gens pour voler leurs secrets.", 
                    148, "Christopher Nolan", LocalDate.of(2010, 7, 16));
            Film film2 = new Film(null, "The Dark Knight", 
                    "Batman affronte le Joker, un criminel qui sème le chaos à Gotham.", 
                    152, "Christopher Nolan", LocalDate.of(2008, 7, 18));
            Film film3 = new Film(null, "Interstellar", 
                    "Des explorateurs voyagent à travers un trou de ver dans l'espace.", 
                    169, "Christopher Nolan", LocalDate.of(2014, 11, 7));

            film1 = filmRepository.save(film1);
            film2 = filmRepository.save(film2);
            film3 = filmRepository.save(film3);

            // Create sample salles
            Salle salle1 = new Salle(null, "Salle 1", 150);
            Salle salle2 = new Salle(null, "Salle 2", 100);
            Salle salle3 = new Salle(null, "Salle IMAX", 200);

            salle1 = salleRepository.save(salle1);
            salle2 = salleRepository.save(salle2);
            salle3 = salleRepository.save(salle3);

            // Create sample seances
            LocalDateTime now = LocalDateTime.now();
            seanceRepository.save(new Seance(null, film1, salle1, 
                    now.plusHours(2), now.plusHours(4).plusMinutes(28), 150));
            seanceRepository.save(new Seance(null, film1, salle2, 
                    now.plusHours(5), now.plusHours(7).plusMinutes(28), 100));
            seanceRepository.save(new Seance(null, film2, salle3, 
                    now.plusHours(3), now.plusHours(5).plusMinutes(32), 200));
            seanceRepository.save(new Seance(null, film3, salle1, 
                    now.plusDays(1).plusHours(2), now.plusDays(1).plusHours(4).plusMinutes(49), 150));

            System.out.println("✅ Sample data initialized for Film Service");
        };
    }
}
