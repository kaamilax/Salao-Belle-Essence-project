import { LayoutGrid, CalendarCheck, Tag, Lock, icons } from 'lucide-react'
import './MobileNav.css'

const MOBILE_ITEMS = [
    { id: 'home', label: 'Serviços', icon: LayoutGrid },
    { id: 'agenda', label: 'Agendamentos', icon: CalendarCheck },
    { id: 'promo', label: 'Promoções', icon: Tag },
    { id: 'admin', label: 'Admin', icon: Lock },
]

export default function MobileNav({ currentV, onNavigate, onOpenLogin, currentUser, onLogout }) {
    function handleClick(id) {
        if (id === 'admin') {
            if (currentUser) {
                onLogout()
            } else {
                onOpenLogin()
            }

            return;
        }

        onNavigate(id)
    }

    return (
        <nav className="mobile-nav">
            {MOBILE_ITEMS.map(({ id, label, icon: Icon }) => (
                <button
                    key={id}
                    onClick={() => handleClick(id)}
                    aria-label={label}
                    className={`mobile-nav-btn ${currentV === id ? 'active' : ''}`}
                >
                    <Icon size={20} />
                    <span>{label}</span>
                </button>
            ))}
        </nav>
    )
}