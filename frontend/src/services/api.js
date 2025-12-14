import axios from 'axios';

// Direct service URLs (no gateway needed)
const FILM_SERVICE_URL = 'http://localhost:8081';
const RESERVATION_SERVICE_URL = 'http://localhost:8082';
const PAYMENT_SERVICE_URL = 'http://localhost:8083';

// Film Service API
export const filmApi = {
    getAllFilms: () => axios.get(`${FILM_SERVICE_URL}/api/films`),
    getFilmById: (id) => axios.get(`${FILM_SERVICE_URL}/api/films/${id}`),
    createFilm: (film) => axios.post(`${FILM_SERVICE_URL}/api/films`, film),
    updateFilm: (id, film) => axios.put(`${FILM_SERVICE_URL}/api/films/${id}`, film),
    deleteFilm: (id) => axios.delete(`${FILM_SERVICE_URL}/api/films/${id}`),
    searchFilms: (titre) => axios.get(`${FILM_SERVICE_URL}/api/films/search?titre=${titre}`),
};

export const salleApi = {
    getAllSalles: () => axios.get(`${FILM_SERVICE_URL}/api/salles`),
    getSalleById: (id) => axios.get(`${FILM_SERVICE_URL}/api/salles/${id}`),
    createSalle: (salle) => axios.post(`${FILM_SERVICE_URL}/api/salles`, salle),
};

export const seanceApi = {
    getAllSeances: () => axios.get(`${FILM_SERVICE_URL}/api/seances`),
    getSeanceById: (id) => axios.get(`${FILM_SERVICE_URL}/api/seances/${id}`),
    getSeancesByFilm: (filmId) => axios.get(`${FILM_SERVICE_URL}/api/seances/film/${filmId}`),
    createSeance: (seance) => axios.post(`${FILM_SERVICE_URL}/api/seances`, seance),
};

// Reservation Service API
export const utilisateurApi = {
    getAllUtilisateurs: () => axios.get(`${RESERVATION_SERVICE_URL}/api/utilisateurs`),
    getUtilisateurById: (id) => axios.get(`${RESERVATION_SERVICE_URL}/api/utilisateurs/${id}`),
    createUtilisateur: (utilisateur) => axios.post(`${RESERVATION_SERVICE_URL}/api/utilisateurs`, utilisateur),
};

export const reservationApi = {
    getAllReservations: () => axios.get(`${RESERVATION_SERVICE_URL}/api/reservations`),
    getReservationById: (id) => axios.get(`${RESERVATION_SERVICE_URL}/api/reservations/${id}`),
    getReservationsByUtilisateur: (utilisateurId) => axios.get(`${RESERVATION_SERVICE_URL}/api/reservations/utilisateur/${utilisateurId}`),
    createReservation: (reservation) => axios.post(`${RESERVATION_SERVICE_URL}/api/reservations`, reservation),
    confirmReservation: (id) => axios.patch(`${RESERVATION_SERVICE_URL}/api/reservations/${id}/confirm`),
    cancelReservation: (id) => axios.patch(`${RESERVATION_SERVICE_URL}/api/reservations/${id}/cancel`),
};

// Payment Service API
export const paiementApi = {
    getAllPaiements: () => axios.get(`${PAYMENT_SERVICE_URL}/api/paiements`),
    getPaiementById: (id) => axios.get(`${PAYMENT_SERVICE_URL}/api/paiements/${id}`),
    getPaiementByReservation: (reservationId) => axios.get(`${PAYMENT_SERVICE_URL}/api/paiements/reservation/${reservationId}`),
    createAndProcessPayment: (paiement) => axios.post(`${PAYMENT_SERVICE_URL}/api/paiements/process`, paiement),
};
