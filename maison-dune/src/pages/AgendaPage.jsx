import { Calendar } from 'lucide-react'
import './AgendaPages.css'
import { formatBR } from '../data/salonData';

export default function AgendaPage({ bookings, onGoHome }) {
    return (
        <div>
            <h2 className="h2">Meus agendamentos</h2>
            <div className="divP">
                <Calendar size={30}/>
                <p>Você ainda não tem agendamentos</p>
                <div className="btnD">
                    <button className="btn">Escolher um serviço</button>
                </div>
            </div>



        </div>
    )
}
