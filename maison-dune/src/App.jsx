import { useState, useEffect } from "react";
import Header from "./components/Header";
import AdmLogModal from "./components/admLogModal";
import HomeV from "./pages/HomeV";
import MobileNav from "./components/MobileNav";
import AgendaPage from "./pages/AgendaPage";
import PromoV from "./pages/PromoV";
import BookingModal from "./components/BookingM";
import { DAYS_OF_WEEK } from "./data/salonData";
import { api } from "./services/api";

function formatBookingFromApi(dto) {
  const [year, month, day] = dto.dataAgendamento.split("-").map(Number);
  const dateObj = new Date(year, month - 1, day);
  const dayName = DAYS_OF_WEEK[dateObj.getDay()];
  const dayStr = String(day).padStart(2, "0");
  const monthStr = String(month).padStart(2, "0");
  const timeStr = dto.horario.slice(0, 5); 

  return {
    id: dto.id,
    name: dto.servico,
    price: dto.preco,
    when: `${dayName}, ${dayStr}/${monthStr} às ${timeStr} (${dto.turno})`,
    specialist: dto.nomeAdmin,
    clientName: dto.nomeCliente,
    clientId: dto.clienteId,
    adminId: dto.adminId,
  };
}

export default function App() {
  const [view, setView] = useState("home");
  const [currentUser, setCurrentUser] = useState(null);
  const [isLoginOpen, setIsLoginOpen] = useState(false);
  const [selectedService, setSelectedService] = useState(null);
  const [toastMsg, setToastMsg] = useState("");
  const [bookings, setBookings] = useState([]);

  useEffect(() => {
    if (!currentUser) {
      setBookings([]);
      return;
    }

    const fetchBookings =
      currentUser.role === "admin"
        ? api.listarPorAdmin(currentUser.id)
        : api.listarPorCliente(currentUser.id);

    fetchBookings
      .then((lista) => setBookings(lista.map(formatBookingFromApi)))
      .catch((err) => showToast(err.message));
  }, [currentUser]);

  function handleLogout() {
    setCurrentUser(null);
    setBookings([]);
    showToast("Você saiu da conta!");
  }

  function showToast(msg) {
    setToastMsg(msg);
    setTimeout(() => setToastMsg(""), 3200);
  }

  function handleRequestBook(service) {
    if (!currentUser) {
      showToast("Faça login como cliente para agendar um horário");
      setIsLoginOpen(true);
      return;
    }

    if (currentUser.role === "admin") {
      showToast("Entre com uma conta de cliente para realizar agendamentos");
      return;
    }

    setSelectedService(service);
    showToast(`Selecionado: ${service.name}`);
  }

  async function handleConfirmB(bookingPayload) {
    try {
      const created = await api.criarAgendamento({
        ...bookingPayload,
        clientId: currentUser.id,
      });

      const formatted = formatBookingFromApi(created);
      setBookings((prev) => [...prev, formatted]);
      setSelectedService(null);
      showToast(`Agendamento confirmado: ${formatted.when}`);
    } catch (err) {
      showToast(err.message);
    }
  }

  async function handleDeleteBooking(idsToRemove) {
    try {
      await Promise.all(
        idsToRemove.map((id) =>
          currentUser.role === "admin"
            ? api.cancelarPorAdmin(id, currentUser.id)
            : api.cancelarPorCliente(id, currentUser.id)
        )
      );

      setBookings((prev) => prev.filter((b) => !idsToRemove.includes(b.id)));
      showToast(
        idsToRemove.length === 1
          ? "Agendamento cancelado"
          : `${idsToRemove.length} agendamentos cancelados`
      );
    } catch (err) {
      showToast(err.message);
    }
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
        {view === "home" && (
          <HomeV
            onBookService={handleRequestBook}
            onGoToPromo={() => setView("promo")}
          />
        )}

        {view === "agenda" && (
          <AgendaPage
            bookings={bookings}
            onGoHome={() => setView("home")}
            onDeleteBookings={handleDeleteBooking}
            currentUser={currentUser}
          />
        )}

        {view === "promo" && <PromoV onGoHome={() => setView("home")} />}
      </main>

      <MobileNav
        currentV={view}
        onNavigate={setView}
        onOpenLogin={() => setIsLoginOpen(true)}
        currentUser={currentUser}
        onLogout={handleLogout}
      />

      {isLoginOpen && (
        <AdmLogModal
          onClose={() => setIsLoginOpen(false)}
          onLoginSuccess={(userData) => {
            setCurrentUser(userData);
            showToast(`Bem-vindo(a), ${userData.name}!`);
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

      {toastMsg && <div className="toast">{toastMsg}</div>}
    </div>
  );
}