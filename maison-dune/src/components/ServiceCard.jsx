import {Clock} from 'lucide-react'
import {formatBR} from '../data/salonData'
import './ServiceCard.css'

export default function ServiceCard({service, onBook}){
    return(

        <article className="service-card">
            <p className="service-category">{service.category}</p>
            <h3 className="service-name">{service.name}</h3>
            <p className="service-desc">{service.desciption}</p>

            <div className="service-duration">
                <Clock size={16} />
                <span>{service.duration} min</span>
            </div>

            <div className="service-footer">
                <span className="service-price">{formatBR(service.price)}</span>
                <button onClick={() => onBook(service)} className="book-btn">Agendar</button>
            </div>
        </article>
    )
}