import './PromoV.css'

const PROMOS = [
    { title: 'Combo Spa Capilar', desc: 'Hidratação profunda + escova modeladora + massagem capilar.', off: '20% OFF' },
    { title: 'Dia da Noiva', desc: 'Maquiagem, penteado e manicure em gel com teste prévio.', off: '15% OFF' },
    { title: 'Mãos e Pés', desc: 'Manicure em gel + Pedicure Spa no mesmo horário.', off: 'R$ 150' },
]

export default function PromoV({ onGoHome }) {
    return (
        <div>
            <h2 className="promo-title">Promoções</h2>
            <div className="promo-grid">
                {PROMOS.map((p) => (
                    <div className="promo-card" key={p.title}>
                        <p className="promo-off">{p.off}</p>
                        <h3 className="promo-name">{p.title}</h3>
                        <p className="promo-desc">{p.desc}</p>
                        <button onClick={onGoHome} className="promo-btn">
                            Agendar
                        </button>
                    </div>
                ))}
            </div>
        </div>
    )
}