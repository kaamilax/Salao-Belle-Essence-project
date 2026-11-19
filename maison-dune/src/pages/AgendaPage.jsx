import { useState } from 'react'
import { Calendar, Trash2, Check } from 'lucide-react'
import { formatBR } from '../data/salonData'
import './AgendaPages.css'

export default function AgendaPage({ bookings, onGoHome, onDeleteBookings }) {
    const [selectedIds, setSelectedIds] = useState([])

    function toggleSelect(id) {
        setSelectedIds((prev) =>
            prev.includes(id) ? prev.filter((item) => item !== id) : [...prev, id]
        );
    }

    function handleDeleteClick() {
        const message =
            selectedIds.length === 1
                ? 'Tem certeza que deseja cancelar este agendamento?'
                : `Tem certeza que deseja cancelar os ${selectedIds.length} agendamentos selecionados?`;

        if (window.confirm(message)) {
            onDeleteBookings(selectedIds);
            setSelectedIds([]);
        }
    }

    return (
        <div>
            <div className="agenda-header">
                <h2 className="agenda-title">Meus agendamentos</h2>

                {selectedIds.length > 0 && (
                    <button
                        onClick={handleDeleteClick}
                        className="delete-selected-btn"
                        aria-label="Cancelar agendamentos selecionados"
                    >
                        <Trash2 size={18} />
                        <span>Cancelar ({selectedIds.length})</span>
                    </button>
                )}
            </div>

            {bookings.length > 0 ? (
                <div className="agenda-grid">
                    {bookings.map((b) => {
                        const isSelected = selectedIds.includes(b.id);

                        return (
                            <div
                                key={b.id}
                                className={`agenda-card ${isSelected ? 'selected' : ''}`}
                            >
                                <div className="agenda-card-top">
                                    <p className="agenda-service">{b.name}</p>

                                    <button
                                        type="button"
                                        onClick={() => toggleSelect(b.id)}
                                        className={`select-btn ${isSelected ? 'active' : ''}`}
                                        aria-pressed={isSelected}
                                    >
                                        {isSelected && <Check size={14} />}
                                        <span>{isSelected ? 'Selecionado' : 'Selecionar'}</span>
                                    </button>
                                </div>

                                <p className="agenda-when">
                                    {b.when} · com {b.specialist}
                                </p>
                                <p className="agenda-price">{formatBR(b.price)}</p>
                            </div>
                        );
                    })}
                </div>
            ) : (
                <div className="agenda-empty">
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