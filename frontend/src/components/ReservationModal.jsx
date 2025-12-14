import { useState, useEffect } from 'react';
import { utilisateurApi, reservationApi } from '../services/api';

export default function ReservationModal({ seance, film, onClose, onSuccess }) {
    const [utilisateurs, setUtilisateurs] = useState([]);
    const [selectedUtilisateur, setSelectedUtilisateur] = useState('');
    const [placesReservees, setPlacesReservees] = useState(1);
    const [newUser, setNewUser] = useState({ nom: '', email: '' });
    const [isNewUser, setIsNewUser] = useState(false);
    const [loading, setLoading] = useState(false);

    const pricePerTicket = 12.00;

    useEffect(() => {
        loadUtilisateurs();
    }, []);

    const loadUtilisateurs = async () => {
        try {
            const response = await utilisateurApi.getAllUtilisateurs();
            setUtilisateurs(response.data);
            if (response.data.length > 0) {
                setSelectedUtilisateur(response.data[0].id.toString());
            }
        } catch (error) {
            console.error('Error loading utilisateurs:', error);
        }
    };

    const handleSubmit = async (e) => {
        e.preventDefault();
        setLoading(true);

        try {
            let utilisateurId = selectedUtilisateur;

            if (isNewUser) {
                const response = await utilisateurApi.createUtilisateur(newUser);
                utilisateurId = response.data.id;
            }

            const reservation = {
                seanceId: seance.id,
                utilisateurId: parseInt(utilisateurId),
                placesReservees: parseInt(placesReservees)
            };

            await reservationApi.createReservation(reservation);
            onSuccess();
            onClose();
        } catch (error) {
            console.error('Error creating reservation:', error);
            alert(error.response?.data?.message || 'Erreur lors de la réservation');
        } finally {
            setLoading(false);
        }
    };

    const formatDateTime = (dateTime) => {
        const date = new Date(dateTime);
        return date.toLocaleString('fr-FR', {
            weekday: 'long',
            day: 'numeric',
            month: 'long',
            hour: '2-digit',
            minute: '2-digit'
        });
    };

    return (
        <div className="modal-overlay" onClick={onClose}>
            <div className="modal" onClick={(e) => e.stopPropagation()}>
                <div className="modal-header">
                    <h2 className="modal-title">🎟️ Réserver des places</h2>
                    <button className="modal-close" onClick={onClose}>×</button>
                </div>

                <div className="reservation-summary">
                    <div className="summary-row">
                        <span>Film</span>
                        <strong>{film.titre}</strong>
                    </div>
                    <div className="summary-row">
                        <span>Séance</span>
                        <span>{formatDateTime(seance.heureDebut)}</span>
                    </div>
                    <div className="summary-row">
                        <span>Salle</span>
                        <span>{seance.salle?.numero || 'Salle ' + seance.salleId}</span>
                    </div>
                    <div className="summary-row">
                        <span>Places disponibles</span>
                        <span className="places-badge">{seance.placesDisponibles}</span>
                    </div>
                </div>

                <form onSubmit={handleSubmit}>
                    <div className="form-group">
                        <label className="form-label">Nombre de places</label>
                        <select
                            className="form-select"
                            value={placesReservees}
                            onChange={(e) => setPlacesReservees(e.target.value)}
                        >
                            {[...Array(Math.min(10, seance.placesDisponibles))].map((_, i) => (
                                <option key={i + 1} value={i + 1}>{i + 1}</option>
                            ))}
                        </select>
                    </div>

                    <div className="form-group">
                        <label style={{ display: 'flex', alignItems: 'center', gap: '0.5rem', cursor: 'pointer' }}>
                            <input
                                type="checkbox"
                                checked={isNewUser}
                                onChange={(e) => setIsNewUser(e.target.checked)}
                            />
                            Nouvel utilisateur
                        </label>
                    </div>

                    {!isNewUser ? (
                        <div className="form-group">
                            <label className="form-label">Sélectionner un utilisateur</label>
                            <select
                                className="form-select"
                                value={selectedUtilisateur}
                                onChange={(e) => setSelectedUtilisateur(e.target.value)}
                                required
                            >
                                {utilisateurs.map(user => (
                                    <option key={user.id} value={user.id}>
                                        {user.nom} ({user.email})
                                    </option>
                                ))}
                            </select>
                        </div>
                    ) : (
                        <>
                            <div className="form-group">
                                <label className="form-label">Nom</label>
                                <input
                                    type="text"
                                    className="form-input"
                                    value={newUser.nom}
                                    onChange={(e) => setNewUser({ ...newUser, nom: e.target.value })}
                                    required
                                />
                            </div>
                            <div className="form-group">
                                <label className="form-label">Email</label>
                                <input
                                    type="email"
                                    className="form-input"
                                    value={newUser.email}
                                    onChange={(e) => setNewUser({ ...newUser, email: e.target.value })}
                                    required
                                />
                            </div>
                        </>
                    )}

                    <div className="reservation-summary" style={{ marginTop: '1.5rem' }}>
                        <div className="summary-row">
                            <span>Prix unitaire</span>
                            <span>{pricePerTicket.toFixed(2)} €</span>
                        </div>
                        <div className="summary-row">
                            <span>Total</span>
                            <span>{(pricePerTicket * placesReservees).toFixed(2)} €</span>
                        </div>
                    </div>

                    <button
                        type="submit"
                        className="btn btn-primary"
                        style={{ width: '100%', justifyContent: 'center' }}
                        disabled={loading}
                    >
                        {loading ? 'Réservation en cours...' : '✨ Confirmer la réservation'}
                    </button>
                </form>
            </div>
        </div>
    );
}
