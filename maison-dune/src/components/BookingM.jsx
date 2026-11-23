import { useState, useEffect } from 'react';
import { X } from 'lucide-react';
import {
  DAYS_OF_WEEK,
  MORNING_SLOTS,
  AFTERNOON_SLOTS,
  formatBR,
  getInitials,
} from '../data/salonData';
import { api } from '../services/api';
import './BookingM.css';

export default function BookingModal({ service, onClose, onConfirm, onWarn }) {
  const [dayIndex, setDayIndex] = useState(0);
  const [selectedTime, setSelectedTime] = useState(null);
  const [proIndex, setProIndex] = useState(0);
  const [specialists, setSpecialists] = useState([]);
  const [loadingPros, setLoadingPros] = useState(true);

  useEffect(() => {
    api
      .listarAdmins()
      .then((lista) => setSpecialists(lista))
      .catch(() => onWarn('Erro ao carregar especialistas da API'))
      .finally(() => setLoadingPros(false));
  }, []);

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

    if (specialists.length === 0) {
      onWarn('Nenhuma especialista cadastrada no sistema');
      return;
    }

    const d = nextDays[dayIndex];
    const year = d.getFullYear();
    const monthStr = String(d.getMonth() + 1).padStart(2, '0');
    const dayStr = String(d.getDate()).padStart(2, '0');
    const dataAgendamento = `${year}-${monthStr}-${dayStr}`; 

    const selectedPro = specialists[proIndex];

    onConfirm({
      adminId: selectedPro.id,
      servico: service.name,
      preco: service.price,
      dataAgendamento,
      horario: selectedTime,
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
          {loadingPros ? (
            <p style={{ fontSize: '0.85rem' }}>Carregando especialistas...</p>
          ) : specialists.length === 0 ? (
            <p style={{ fontSize: '0.85rem', color: '#e11d48' }}>
              Nenhuma especialista cadastrada. Crie uma conta Admin primeiro.
            </p>
          ) : (
            <div className="pros-scroll">
              {specialists.map((pro, i) => (
                <button
                  key={pro.id}
                  onClick={() => setProIndex(i)}
                  className={`pro-option ${proIndex === i ? 'active' : ''}`}
                >
                  <span className="pro-option-avatar">{getInitials(pro.name)}</span>
                  <span className="pro-option-name">{pro.name.split(' ')[0]}</span>
                </button>
              ))}
            </div>
          )}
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
  );
}