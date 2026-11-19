import { useState } from "react";
import Header from "./components/Header";
import AdmLogModal from "./components/admLogModal";
import HomeV from "./pages/HomeV";
import MobileNav from "./components/MobileNav";
import AgendaPage from "./pages/AgendaPage";
import PromoV from "./pages/PromoV";
import BookingModal from "./components/BookingM";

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

  function handleConfirmB(newBooking) {
    setBookings([...bookings, newBooking])
    setSelectedService(null)
    showToast(`Agendamento confirmado: ${newBooking.when}`)
  }

  function handleDeleteBooking(idsToRemove) {
    setBookings((prev) => prev.filter((b) => !idsToRemove.includes(b.id)))
    // setSelectedIds?.([])
    showToast(
      idsToRemove.length === 1 ? 'Agendamento cancelado' : `${idsToRemove.length} agendamentos cancelados`
    )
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
          onGoHome={() => setView('home')}
          onDeleteBookings={handleDeleteBooking}
        />
        )}

        {view === 'promo' && (<PromoV onGoHome={() => setView('home')} />)}
      </main>

      <MobileNav
        currentV={view}
        onNavigate={setView}
        onOpenLogin={() => setIsLoginOpen(true)}
      />

      {isLoginOpen && (
        <AdmLogModal onClose={() => setIsLoginOpen(false)} onLoginSuccess={showToast} />
      )}

      {selectedService && (
        <BookingModal
          service={selectedService}
          onClose={() => setSelectedService(null)}
          onConfirm={handleConfirmB}
          onWarn={showToast}
        />
      )}

      {toastMsg && (
        <div className="toast">
          {toastMsg}
        </div>
      )}
    </div>
  );

}