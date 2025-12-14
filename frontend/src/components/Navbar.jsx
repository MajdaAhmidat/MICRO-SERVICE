import { Link, useLocation } from 'react-router-dom';

export default function Navbar() {
    const location = useLocation();

    const isActive = (path) => location.pathname === path ? 'active' : '';

    return (
        <nav className="navbar">
            <div className="navbar-content">
                <Link to="/" className="logo">
                    🎬 CinémaApp
                </Link>
                <ul className="nav-links">
                    <li>
                        <Link to="/" className={isActive('/')}>
                            🎥 Films
                        </Link>
                    </li>
                    <li>
                        <Link to="/reservations" className={isActive('/reservations')}>
                            📋 Réservations
                        </Link>
                    </li>
                </ul>
            </div>
        </nav>
    );
}
