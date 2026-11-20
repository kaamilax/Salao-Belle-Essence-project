import { X, User, ShieldCheck } from 'lucide-react';
import './admLogModal.css';
import { useState } from 'react';

export default function AdminLoginModal({ onClose, onLoginSuccess }) {

  const [role, setRole] = useState('client')
  const [name, setName] = useState('')
  const [email, setEmail] = useState('')
  const [passw, setPassw] = useState('')

  function handleSubmit(e) {
    e.preventDefault();

    if (!email || !passw || (role === 'client' && !name.trim())) {
      return;
    }

    onLoginSuccess({
      name: role === 'admin' ? 'Administrador' : name.trim(),
      email,
      role,
    })

    onClose()

  }

  return (
    <div
      onClick={(e) => e.target === e.currentTarget && onClose()}
      className="modal-overlay"
    >
      <div className="modal-card" role="dialog" aria-modal="true">
        <div className="modal-header">
          <h2 className="modal-title">Entrar na conta</h2>
          <button onClick={onClose} aria-label="Fechar" className="modal-close">
            <X size={20} />
          </button>
        </div>

        <div className="role-tabs">
          <button onClick={() => setRole('client')} type="button" className={`role-tab ${role === 'client' ? 'active' : ''}`}>
            <User size={16} />
            <span>Cliente</span>
          </button>

          <button onClick={() => setRole('admin')} type="button" className={`role-tab ${role === 'admin' ? 'active' : ''}`}>
            <ShieldCheck size={16} />
            <span>Administrador</span>
          </button>
        </div>

        <form onSubmit={handleSubmit} className="modal-form">
          {role === 'client' && (
            <div className="form-group">
              <label>Seu nome</label>
              <input type="text" placeholder="Ex: Valdete" value={name} onChange={(e) => setName(e.target.value)} required/>
            </div>
          )}

          <div className="form-group">
            <label >E-mail</label>
            <input type="text" placeholder={role === 'admin' ? 'admin@gmail.com' : 'seuNome@gmail.com'} value={email} onChange={(e)=> setEmail(e.target.value)} required/>
          </div>

          <div className="form-group">
            <label>Senha</label>
            <input type="password" placeholder="********" value={passw} onChange={(e) => setPassw(e.target.value)} required/>
          </div>

          <button type="submit" className="modal-submit">
            {role === 'client' ? 'Entrar como Cliente' : 'Acessar Painel Admin'}
          </button>
        </form>
      </div>
    </div>
  );
}