package com.cinema.payment.client;

import com.cinema.payment.dto.ReservationDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class ReservationServiceClient {

    private final RestTemplate restTemplate;
    private final String reservationServiceUrl;

    public ReservationServiceClient(RestTemplate restTemplate, @Value("${reservation.service.url}") String reservationServiceUrl) {
        this.restTemplate = restTemplate;
        this.reservationServiceUrl = reservationServiceUrl;
    }

    public ReservationDTO getReservationById(Long reservationId) {
        String url = reservationServiceUrl + "/api/reservations/" + reservationId;
        return restTemplate.getForObject(url, ReservationDTO.class);
    }

    public void confirmReservation(Long reservationId) {
        String url = reservationServiceUrl + "/api/reservations/" + reservationId + "/confirm";
        restTemplate.patchForObject(url, null, ReservationDTO.class);
    }
}
