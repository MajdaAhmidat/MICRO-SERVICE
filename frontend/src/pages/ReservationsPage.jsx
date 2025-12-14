import { useState, useEffect } from 'react';
import { reservationApi, paiementApi } from '../services/api';

export default function ReservationsPage() {
    const [reservations, setReservations] = useState([]);
    const [loading, setLoading] = useState(true);

    useEffect(() => {
        loadReservations();
    }, []);

    const loadReservations = async () => {
        try {
            const response = await reservationApi.getAllReservations();
            setReservations(response.data);
        } catch (error) {
            console.error('Error loading reservations:', error);
        } finally {
            setLoading(false);
        }
    };

    const handlePayment = async (reservation) => {
        try {
            const paiement = {
                reservationId: reservation.id,
                montant: reservation.placesReservees * 12.00 // 12€ per ticket
            };
            await paiementApi.createAndProcessPayment(paiement);
            loadReservations(); // Reload to see updated status
            alert('Paiement effectué avec succès!');
        } catch (error) {
            console.error('Error processing payment:', error);
            alert('Erreur lors du paiement');
        }
    };

    const handleCancel = async (reservationId) => {
        try {
            await reservationApi.cancelReservation(reservationId);
            loadReservations();
        } catch (error) {
            console.error('Error canceling reservation:', error);
        }
    };

    const formatDateTime = (dateTime) => {
        if (!dateTime) return '-';
        const date = new Date(dateTime);
        return date.toLocaleString('fr-FR', {
            day: 'numeric',
            month: 'short',
            year: 'numeric',
            hour: '2-digit',
            minute: '2-digit'
        });
    };

    const getStatusClass = (statut) => {
        return `status-badge status-${statut?.toLowerCase()}`;
    };

    if (loading) {
        return (
            <div className="loading">
                <div className="spinner"></div>
            </div>
        );
    }

    return (
        <div className="reservations-page">
            <div className="page-header">
                <h1 className="page-title">📋 Mes Réservations</h1>
                <p className="page-subtitle">Gérez vos réservations et effectuez vos paiements</p>
            </div>

            {reservations.length === 0 ? (
                <div className="empty-state">
                    <div className="empty-state-icon">🎫</div>
                    <p>Aucune réservation pour le moment</p>
                    <p style={{ marginTop: '0.5rem', fontSize: '0.9rem' }}>
                        Parcourez les films et réservez vos places!
                    </p>
                </div>
            ) : (
                <div style={{ overflowX: 'auto' }}>
                    <table className="reservations-table">
                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>Film / Séance</th>
                                <th>Places</th>
                                <th>Date réservation</th>
                                <th>Statut</th>
                                <th>Actions</th>
                            </tr>
                        </thead>
                        <tbody>
                            {reservations.map(reservation => (
                                <tr key={reservation.id}>
                                    <td>#{reservation.id}</td>
                                    <td>
                                        <div>
                                            <strong>{reservation.seance?.film?.titre || 'Film'}</strong>
                                            <br />
                                            <small style={{ color: 'var(--text-secondary)' }}>
                                                {reservation.seance ? formatDateTime(reservation.seance.heureDebut) : '-'}
                                            </small>
                                        </div>
                                    </td>
                                    <td>{reservation.placesReservees}</td>
                                    <td>{formatDateTime(reservation.dateReservation)}</td>
                                    <td>
                                        <span className={getStatusClass(reservation.statut)}>
                                            {reservation.statut}
                                        </span>
                                    </td>
                                    <td>
                                        {reservation.statut === 'EN_ATTENTE' && (
                                            <div style={{ display: 'flex', gap: '0.5rem' }}>
                                                <button
                                                    className="btn btn-success"
                                                    onClick={() => handlePayment(reservation)}
                                                >
                                                    💳 Payer
                                                </button>
                                                <button
                                                    className="btn btn-secondary"
                                                    onClick={() => handleCancel(reservation.id)}
                                                >
                                                    ❌ Annuler
                                                </button>
                                            </div>
                                        )}
                                        {reservation.statut === 'CONFIRMEE' && (
                                            <span style={{ color: 'var(--success-color)' }}>✅ Payé</span>
                                        )}
                                        {reservation.statut === 'ANNULEE' && (
                                            <span style={{ color: 'var(--error-color)' }}>Annulée</span>
                                        )}
                                    </td>
                                </tr>
                            ))}
                        </tbody>
                    </table>
                </div>
            )}
        </div>
    );
}
