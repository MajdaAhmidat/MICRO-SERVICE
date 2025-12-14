import { useState, useEffect } from 'react';
import { filmApi, seanceApi } from '../services/api';

export default function FilmsPage({ onSelectSeance }) {
    const [films, setFilms] = useState([]);
    const [seances, setSeances] = useState({});
    const [loading, setLoading] = useState(true);
    const [expandedFilm, setExpandedFilm] = useState(null);

    useEffect(() => {
        loadFilms();
    }, []);

    const loadFilms = async () => {
        try {
            const response = await filmApi.getAllFilms();
            setFilms(response.data);
        } catch (error) {
            console.error('Error loading films:', error);
        } finally {
            setLoading(false);
        }
    };

    const loadSeancesForFilm = async (filmId) => {
        if (seances[filmId]) {
            setExpandedFilm(expandedFilm === filmId ? null : filmId);
            return;
        }
        try {
            const response = await seanceApi.getSeancesByFilm(filmId);
            setSeances(prev => ({ ...prev, [filmId]: response.data }));
            setExpandedFilm(filmId);
        } catch (error) {
            console.error('Error loading seances:', error);
        }
    };

    const formatDateTime = (dateTime) => {
        const date = new Date(dateTime);
        return date.toLocaleString('fr-FR', {
            weekday: 'short',
            day: 'numeric',
            month: 'short',
            hour: '2-digit',
            minute: '2-digit'
        });
    };

    if (loading) {
        return (
            <div className="loading">
                <div className="spinner"></div>
            </div>
        );
    }

    return (
        <div className="films-page">
            <div className="page-header">
                <h1 className="page-title">🎬 Films à l'affiche</h1>
                <p className="page-subtitle">Découvrez notre sélection de films et réservez vos places</p>
            </div>

            {films.length === 0 ? (
                <div className="empty-state">
                    <div className="empty-state-icon">🎭</div>
                    <p>Aucun film disponible pour le moment</p>
                </div>
            ) : (
                <div className="cards-grid">
                    {films.map(film => (
                        <div key={film.id} className="film-card">
                            <div className="film-poster">🎬</div>
                            <div className="film-info">
                                <h3 className="film-title">{film.titre}</h3>
                                <div className="film-meta">
                                    <span>⏱️ {film.duree} min</span>
                                    <span>🎬 {film.realisateur}</span>
                                </div>
                                <p className="film-description">{film.description}</p>

                                <button
                                    className="btn btn-secondary"
                                    style={{ marginTop: '1rem', width: '100%' }}
                                    onClick={() => loadSeancesForFilm(film.id)}
                                >
                                    {expandedFilm === film.id ? '🔼 Masquer les séances' : '🎟️ Voir les séances'}
                                </button>

                                {expandedFilm === film.id && seances[film.id] && (
                                    <div className="seances-section">
                                        {seances[film.id].length === 0 ? (
                                            <p style={{ color: 'var(--text-secondary)', textAlign: 'center', padding: '1rem' }}>
                                                Aucune séance disponible
                                            </p>
                                        ) : (
                                            seances[film.id].map(seance => (
                                                <div key={seance.id} className="seance-card">
                                                    <div className="seance-info">
                                                        <span className="seance-time">{formatDateTime(seance.heureDebut)}</span>
                                                        <span className="seance-salle">📍 {seance.salle?.numero || 'Salle ' + seance.salleId}</span>
                                                    </div>
                                                    <div style={{ display: 'flex', alignItems: 'center', gap: '1rem' }}>
                                                        <span className="places-badge">
                                                            {seance.placesDisponibles} places
                                                        </span>
                                                        <button
                                                            className="btn btn-primary"
                                                            onClick={() => onSelectSeance(seance, film)}
                                                        >
                                                            Réserver
                                                        </button>
                                                    </div>
                                                </div>
                                            ))
                                        )}
                                    </div>
                                )}
                            </div>
                        </div>
                    ))}
                </div>
            )}
        </div>
    );
}
