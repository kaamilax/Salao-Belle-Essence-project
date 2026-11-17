import { useState } from "react";
import { Search, Sparkles, SearchX, Star } from 'lucide-react';
import { CATEGORIES, SERVICES, SPECIALISTS, getInitials } from '../data/salonData'
import ServiceCard from "../components/ServiceCard";
import './HomeV.css';

export default function HomeV({ onBookService, onGoToPromo }) {
    const [search, setSearch] = useState('')
    const [selectedCategory, setSelectedCategory] = useState('Todos');

    const filterServices = SERVICES.filter((service) => {
        const matchesCat = selectedCategory === 'Todos' || service.category === selectedCategory
        const query = search.trim().toLowerCase()
        const matchesSearch = !query || (service.name + service.description + service.category).toLowerCase().includes(query)

        return matchesCat && matchesSearch
    })


    return (
        <div>
            <label className="search-wrapper">
                <span className="search-icon">
                    <Search size={20} />
                </span>
                <input type="text" value={search} onChange={(e) => setSearch(e.target.value)}

                    placeholder="Buscar serviços (ex: corte, unhas)..."
                    className="search-input"

                />
            </label>

            <section className="promo-banner">
                <div>
                    <p className="banner-tag">Pacote especial</p>
                    <h2 className="bannner-title">Combo Spa Capilar <br />20% OFF</h2>
                    <button onClick={onGoToPromo} className="banner-btn">Ver detalhes</button>
                </div>
                <div className="banner-icon-circle">
                    <Sparkles size={48} />
                </div>
            </section>

            <div className="horizontal-scroll">
                {CATEGORIES.map(({ name, icon: Icon }) => (
                    <button key={name} onClick={() => setSelectedCategory(name)} className={`cat-btn ${selectedCategory === name ? 'active' : ''}`}>

                        <Icon size={24} />
                        <span>{name}</span>
                    </button>
                ))}
            </div>

            <h2 className="section-heading">Nossos serviços</h2>
            <div className="services-grid">
                {filterServices.length > 0 ? (filterServices.map((service) => (
                    <ServiceCard key={service.id}
                        service={service}
                        onBook={onBookService} />
                ))
                ) : (
                    <div className="empty-state">
                        <Search size={32} />
                        <p>Nenhum serviço encontrado. Tente outro termo ou categoria.</p>
                    </div>
                )}
            </div>

            <h2 className="section-heading spaced">Nossas Especialidades</h2>
            <div className="horizontal-scroll">{SPECIALISTS.map((pro) => (
                <div key={pro.name} className="specialist-card">
                    <div className="specialist-avatar">{getInitials(pro.name)}
                    </div>
                    <p className="specialist-name"></p>
                    <p className="specialist-role"></p>
                    <p className="specialist-rating">
                        <Star size={16} fill="currentColor" />
                        <span>{pro.rating.toFixed(1)}</span>
                    </p>
                </div>
            ))}

            </div>
        </div>
    )

}