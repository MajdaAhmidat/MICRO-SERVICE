import { useState } from 'react';
import { BrowserRouter as Router, Routes, Route } from 'react-router-dom';
import Navbar from './components/Navbar';
import FilmsPage from './pages/FilmsPage';
import ReservationsPage from './pages/ReservationsPage';
import ReservationModal from './components/ReservationModal';
import './index.css';

function App() {
  const [showModal, setShowModal] = useState(false);
  const [selectedSeance, setSelectedSeance] = useState(null);
  const [selectedFilm, setSelectedFilm] = useState(null);

  const handleSelectSeance = (seance, film) => {
    setSelectedSeance(seance);
    setSelectedFilm(film);
    setShowModal(true);
  };

  const handleCloseModal = () => {
    setShowModal(false);
    setSelectedSeance(null);
    setSelectedFilm(null);
  };

  const handleReservationSuccess = () => {
    alert('🎉 Réservation effectuée avec succès!');
  };

  return (
    <Router>
      <div className="app">
        <Navbar />
        <main className="main-content">
          <Routes>
            <Route path="/" element={<FilmsPage onSelectSeance={handleSelectSeance} />} />
            <Route path="/reservations" element={<ReservationsPage />} />
          </Routes>
        </main>

        {showModal && selectedSeance && selectedFilm && (
          <ReservationModal
            seance={selectedSeance}
            film={selectedFilm}
            onClose={handleCloseModal}
            onSuccess={handleReservationSuccess}
          />
        )}
      </div>
    </Router>
  );
}

export default App;
