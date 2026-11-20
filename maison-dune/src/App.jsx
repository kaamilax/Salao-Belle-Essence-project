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

  const [currentUser, setCurrentUser] = useState(null)
  const [isLoginOpen, setIsLoginOpen] = useState(false)
  const [selectedService, setSelectedService] = useState(null)
  const [toastMsg, setToastMsg] = useState('')
  const [bookings, setBookings] = useState([])

  const visibleBookings = !currentUser ? [] : currentUser.role === 'admin' ? bookings : bookings.filter((b) => b.clientEmail === currentUser.email)

  function handleLogout() {
    setCurrentUser(null)
    showToast('Você saiu da conta!')
  }

  function showToast(msg) {
    setToastMsg(msg);
    setTimeout(() => setToastMsg(''), 2800);
  }

  function handleRequestBook(service) {
    if (!currentUser) {
      showToast('Faça login como cliente para agendar um horário')
      setIsLoginOpen(true)
      return;
    }

    if (currentUser.role === 'admin') {
      showToast('Entre com uma conta de cliente para realizar agendamentos')
      return;
    }

    setSelectedService(service)
    showToast(`Selecionado: ${service.name}`)
  }


  function handleConfirmB(newBooking) {
    const bookingWithClient = {
      ...newBooking,
      clientName: currentUser?.name || 'Cliente', clientEmail: currentUser?.email, 
    }
    setBookings([...bookings, bookingWithClient])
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
        currentUser={currentUser}
        onLogout={handleLogout}
      />

      <main className="main-content">
        {view === 'home' && (
          <HomeV
            onBookService={handleRequestBook}
            onGoToPromo={() => setView('promo')}
          />
        )}

        {view === 'agenda' && (<AgendaPage
          bookings={visibleBookings}
          onGoHome={() => setView('home')}
          onDeleteBookings={handleDeleteBooking}
          currentUser={currentUser}
        />
        )}

        {view === 'promo' && (<PromoV onGoHome={() => setView('home')} />)}
      </main>

      <MobileNav
        currentV={view}
        onNavigate={setView}
        onOpenLogin={() => setIsLoginOpen(true)}
        currentUser={currentUser}
        onLogout={handleLogout}
      />

      {isLoginOpen && (
        <AdmLogModal onClose={() => setIsLoginOpen(false)}
          onLoginSuccess={(userData) => {
            setCurrentUser(userData)
            showToast(`Bem-vindo(a), ${userData.name}!`)
          }}

        />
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