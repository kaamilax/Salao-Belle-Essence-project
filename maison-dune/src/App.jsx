import { useState } from "react";
import Header from "./components/Header";
import AdmLogModal from "./components/admLogModal";

export default function App() {
  const [view, setView] = useState('home');
  const [isLoginOpen, setIsLoginOpen] = useState(false);
  const [toastMsg, setToastMsg] = useState('');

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
        <p style={{color: 'var(--color-gold)'}}>Tela atual: <strong>{view}</strong></p>
      </main>

      {isLoginOpen && (
        <AdmLogModal onClose={() => setIsLoginOpen(false)} onLoginSuccess={showToast}/>
      )}

      {toastMsg && (
        <div className="toast">
          {toastMsg}
        </div>
      )}
    </div>
  );

}