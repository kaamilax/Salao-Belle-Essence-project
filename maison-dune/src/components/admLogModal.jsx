import { X } from 'lucide-react';
import './admLogModal.css';

export default function AdminLoginModal({ onClose, onLoginSuccess }) {
  function handleSubmit(e) {
    e.preventDefault();
    onClose();
    onLoginSuccess('Painel administrativo em breve');
  }

  return (
    <div 
      onClick={(e) => e.target === e.currentTarget && onClose()}
      className="modal-overlay"
    >
      <form 
        onSubmit={handleSubmit}
        className="modal-card" 
        role="dialog" 
        aria-modal="true"
      >
        <div className="modal-header">
          <h2 className="modal-title">Acesso administrativo</h2>
          <button type="button" onClick={onClose} aria-label="Fechar" className="modal-close-btn">
            <X size={20} />
          </button>
        </div>

        <label className="form-label" htmlFor="lu">E-mail ou usuário</label>
        <input id="lu" required className="form-input" />

        <label className="form-label" htmlFor="lp">Senha</label>
        <input id="lp" type="password" required className="form-input last" />

        <button type="submit" className="submit-btn">
          Entrar
        </button>
      </form>
    </div>
  );
}