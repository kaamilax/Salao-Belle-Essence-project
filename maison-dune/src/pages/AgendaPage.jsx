import { Calendar } from 'lucide-react'
import './AgendaPages.css'
import { formatBR } from '../data/salonData';

export default function AgendaPage({ bookings, onGoHome }) {
    return (
        <div>
            <h2 className="agenda-title">Meus agendamentos</h2>
            {bookings.length > 0 ? (
                <div className="agenda-grid">
                    {bookings.map((b) => (
                        <div key={b.id} className="agenda-card">
                            <p className="agenda-service">{b.name}</p>
                            <p className="agenda-when">
                                {b.when} · com {b.specialist}
                            </p>
                            <p className="agenda-price">{formatBRL(b.price)}</p>
                        </div>
                    ))}
                </div>
            ) : (<div className="agenda-empty">
          <Calendar size={32} />
          <p>Você ainda não tem agendamentos.</p>
          <button onClick={onGoHome} className="agenda-empty-btn">
            Escolher um serviço
          </button>
        </div>
      )}
                             
        </div>
    )
}
