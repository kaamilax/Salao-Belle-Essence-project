import { Scissors, Lock, LayoutGrid, CalendarCheck, Tag, LogOut } from 'lucide-react';
import './Header.css';

const NAV_ITEMS = [
    { id: 'home', label: 'Serviços', icon: LayoutGrid },
    { id: 'agenda', label: 'Agendamentos', icon: CalendarCheck },
    { id: 'promo', label: 'Promoções', icon: Tag },
];

export default function Header({ currentView, onNavigate, onOpenLogin, currentUser, onLogout }) {
    return (
        <header className="header">
            <div className="header-inner">
                <div className="header-avatar">
                    <Scissors size={24} />
                </div>

                <div className="header-info">
                    <h1 className="header-title">
                        {currentUser ? `Olá, ${currentUser.name.split(' ')[0]}!` : 'Olá. Bem-vinda!'}

                    </h1>
                    <p className="header-subtitle">Explore nosso menu de beleza</p>
                </div>

                <nav className="desktop-nav">
                    {NAV_ITEMS.map(({ id, label, icon: Icon }) => (
                        <button key={id}
                            onClick={() => onNavigate(id)}
                            className={`nav-btn ${currentView === id ? 'active' : ''}`}
                        >
                            <Icon size={16} />
                            {label}
                        </button>
                    ))}
                </nav>

                {currentUser ? (
                    <button className="admin-btn" onClick={onLogout}>
                        <LogOut size={16} />
                        <span className="admin-btn-text">Sair</span>
                    </button>

                ) : (
                    <button onClick={onOpenLogin} className="admin-btn" >
                        <Lock size={16} />
                        <span className="admin-btn-text">Entrar</span>
                    </button>
                )}
            </div>
        </header>
    );
}

