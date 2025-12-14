package com.cinema.reservation.client;

import com.cinema.reservation.dto.SeanceDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Component
public class FilmServiceClient {

    private final RestTemplate restTemplate;
    private final String filmServiceUrl;

    public FilmServiceClient(RestTemplate restTemplate, @Value("${film.service.url}") String filmServiceUrl) {
        this.restTemplate = restTemplate;
        this.filmServiceUrl = filmServiceUrl;
    }

    public SeanceDTO getSeanceById(Long seanceId) {
        String url = filmServiceUrl + "/api/seances/" + seanceId;
        return restTemplate.getForObject(url, SeanceDTO.class);
    }

    public boolean reservePlaces(Long seanceId, int places) {
        String url = filmServiceUrl + "/api/seances/" + seanceId + "/reserve?places=" + places;
        try {
            @SuppressWarnings("unchecked")
            Map<String, Object> response = restTemplate.patchForObject(url, null, Map.class);
            return response != null && Boolean.TRUE.equals(response.get("success"));
        } catch (Exception e) {
            System.err.println("Error calling film-service: " + e.getMessage());
            return false;
        }
    }
}
