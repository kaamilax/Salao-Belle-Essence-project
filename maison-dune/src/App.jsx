import { useState } from "react";
import Header from "./components/Header";
import AdmLogModal from "./components/admLogModal";
import HomeV from "./pages/HomeV";
import MobileNav from "./components/MobileNav";
import AgendaPage from "./pages/AgendaPage";

export default function App() {
  const [view, setView] = useState('home');

  const [isLoginOpen, setIsLoginOpen] = useState(false);
  const [selectedService, setSelectedService] = useState(null);
  const [toastMsg, setToastMsg] = useState('');
  const [bookings, setBookings] = useState([]);

  function showToast(msg) {
    setToastMsg(msg);
    setTimeout(() => setToastMsg(''), 2800);
  }

  return (
    <div className="app-container">
      <Header
        currentView={view}
        onNavigate={setView}
        onOpenLogin={() => setIsLoginOpen(true)}
      />

      <main className="main-content">
        {view === 'home' && (
          <HomeV
          onBookService={(service) => {
            setSelectedService(service)
            showToast(`Selecionado: ${service.name}`)
          }}
          onGoToPromo={() => setView('promo')}
          />
        )}

        {view === 'agenda' && (<AgendaPage
        bookings={bookings}
        onGoHome={()=> setView('home')}
        />
        )}

        {view === 'promo' && <p>Tela de Promoções (próximo passo)</p>}

      </main>

      <MobileNav 
      currentV={view}
      onNavigate={setView}
      onOpenLogin={() => setIsLoginOpen(true)}
      />

      {isLoginOpen && (
        <AdmLogModal onClose={() => setIsLoginOpen(false)} onLoginSuccess={showToast} />
      )}

      {toastMsg && (
        <div className="toast">
          {toastMsg}
        </div>
      )}
    </div>
  );

}