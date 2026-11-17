import { useState } from 'react';
import { X } from 'lucide-react';
import {
  DAYS_OF_WEEK,
  MORNING_SLOTS,
  AFTERNOON_SLOTS,
  SPECIALISTS,
  formatBR,
  getInitials,
} from '../data/salonData';
import './BookingM.css';

export default function BookingModal({ service, onClose, onConfirm, onWarn }) {
  const [dayIndex, setDayIndex] = useState(0);
  const [selectedTime, setSelectedTime] = useState(null);
  const [proIndex, setProIndex] = useState(0);

  const nextDays = Array.from({ length: 7 }, (_, i) => {
    const d = new Date();
    d.setDate(d.getDate() + i);
    return d;
  });

  function handleConfirm() {
    if (!selectedTime) {
      onWarn('Escolha um horário para continuar');
      return;
    }

    const d = nextDays[dayIndex];
    const dayStr = String(d.getDate()).padStart(2, '0');
    const monthStr = String(d.getMonth() + 1).padStart(2, '0');
    const when = `${DAYS_OF_WEEK[d.getDay()]}, ${dayStr}/${monthStr} às ${selectedTime}`;

    onConfirm({
      id: Date.now(),
      name: service.name,
      price: service.price,
      when,
      specialist: SPECIALISTS[proIndex].name,
    });
  }

  return (
    <div
      className="book-overlay"
      onClick={(e) => e.target === e.currentTarget && onClose()}
    >
      <div className="book-sheet" role="dialog" aria-modal="true">
        <div className="book-header">
          <div className="book-header-top">
            <div>
              <p className="book-tag">Agendar</p>
              <h2 className="book-title">{service.name}</h2>
              <p className="book-meta">
                {service.duration} min · {formatBR(service.price)}
              </p>
            </div>
            <button onClick={onClose} aria-label="Fechar" className="book-close">
              <X size={20} />
            </button>
          </div>

          <div className="days-scroll">
            {nextDays.map((d, i) => (
              <button
                key={i}
                onClick={() => setDayIndex(i)}
                className={`day-pill ${dayIndex === i ? 'active' : ''}`}
              >
                <span className="day-name">{DAYS_OF_WEEK[d.getDay()]}</span>
                <span className="day-num">{d.getDate()}</span>
              </button>
            ))}
          </div>
        </div>

        <div className="book-body">
          <h3 className="book-section-title">Manhã</h3>
          <div className="slots-wrap">
            {MORNING_SLOTS.map((time) => (
              <button
                key={time}
                onClick={() => setSelectedTime(time)}
                className={`time-pill ${selectedTime === time ? 'active' : ''}`}
              >
                {time}
              </button>
            ))}
          </div>

          <h3 className="book-section-title spaced">Tarde</h3>
          <div className="slots-wrap">
            {AFTERNOON_SLOTS.map((time) => (
              <button
                key={time}
                onClick={() => setSelectedTime(time)}
                className={`time-pill ${selectedTime === time ? 'active' : ''}`}
              >
                {time}
              </button>
            ))}
          </div>

          <h3 className="book-section-title spaced">Especialista</h3>
          <div className="pros-scroll">
            {SPECIALISTS.map((pro, i) => (
              <button
                key={pro.name}
                onClick={() => setProIndex(i)}
                className={`pro-option ${proIndex === i ? 'active' : ''}`}
              >
                <span className="pro-option-avatar">{getInitials(pro.name)}</span>
                <span className="pro-option-name">{pro.name.split(' ')[0]}</span>
              </button>
            ))}
          </div>
        </div>

        <div className="book-footer">
          <button
            onClick={handleConfirm}
            className={`confirm-btn ${!selectedTime ? 'disabled' : ''}`}
          >
            Confirmar Agendamento
          </button>
        </div>
      </div>
    </div>
  )
}