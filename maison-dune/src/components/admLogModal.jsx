import { X, User, ShieldCheck } from 'lucide-react';
import './admLogModal.css';
import { useState } from 'react';
import { api } from '../services/api';

export default function AdminLoginModal({ onClose, onLoginSuccess }) {
  const [mode, setMode] = useState('login'); 
  const [role, setRole] = useState('client'); 
  const [name, setName] = useState('');
  const [email, setEmail] = useState('');
  const [passw, setPassw] = useState('');
  const [error, setError] = useState('');
  const [loading, setLoading] = useState(false);

  async function handleSubmit(e) {
    e.preventDefault();
    setError('');
    setLoading(true);

    try {
      let userResponse;

      if (mode === 'register') {
        const payload = { name: name.trim(), email: email.trim(), passw };
        userResponse =
          role === 'admin'
            ? await api.cadastrarAdmin(payload)
            : await api.cadastrarCliente(payload);
      } else {
        const payload = { email: email.trim(), passw };
        userResponse =
          role === 'admin'
            ? await api.loginAdmin(payload)
            : await api.loginCliente(payload);
      }

      onLoginSuccess({
        id: userResponse.id,
        name: userResponse.name,
        email: userResponse.email,
        role: userResponse.perfil === 'ADMIN' ? 'admin' : 'client',
      });

      onClose();
    } catch (err) {
      setError(err.message);
    } finally {
      setLoading(false);
    }
  }

  return (
    <div
      onClick={(e) => e.target === e.currentTarget && onClose()}
      className="modal-overlay"
    >
      <div className="modal-card" role="dialog" aria-modal="true">
        <div className="modal-header">
          <h2 className="modal-title">
            {mode === 'login' ? 'Entrar na conta' : 'Criar nova conta'}
          </h2>
          <button onClick={onClose} aria-label="Fechar" className="modal-close">
            <X size={20} />
          </button>
        </div>

        <div className="role-tabs">
          <button
            onClick={() => { setRole('client'); setError(''); }}
            type="button"
            className={`role-tab ${role === 'client' ? 'active' : ''}`}
          >
            <User size={16} />
            <span>Cliente</span>
          </button>

          <button
            onClick={() => { setRole('admin'); setError(''); }}
            type="button"
            className={`role-tab ${role === 'admin' ? 'active' : ''}`}
          >
            <ShieldCheck size={16} />
            <span>Especialista (Admin)</span>
          </button>
        </div>

        <form onSubmit={handleSubmit} className="modal-form">
          {mode === 'register' && (
            <div className="form-group">
              <label>Nome completo</label>
              <input
                type="text"
                placeholder={role === 'admin' ? 'Ex: Camila Silva' : 'Ex: Valdete'}
                value={name}
                onChange={(e) => setName(e.target.value)}
                required
              />
            </div>
          )}

          <div className="form-group">
            <label>E-mail</label>
            <input
              type="email"
              placeholder={role === 'admin' ? 'admin@belleessence.com' : 'seuNome@gmail.com'}
              value={email}
              onChange={(e) => setEmail(e.target.value)}
              required
            />
          </div>

          <div className="form-group">
            <label>Senha (mín. 6 caracteres)</label>
            <input
              type="password"
              placeholder="********"
              value={passw}
              onChange={(e) => setPassw(e.target.value)}
              required
            />
          </div>

          {error && (
            <p style={{ color: '#e11d48', fontSize: '0.85rem', margin: '4px 0' }}>
              {error}
            </p>
          )}

          <button type="submit" className="modal-submit" disabled={loading}>
            {loading
              ? 'Carregando...'
              : mode === 'login'
              ? role === 'client'
                ? 'Entrar como Cliente'
                : 'Acessar Painel Admin'
              : 'Cadastrar e Entrar'}
          </button>

          <button
            type="button"
            onClick={() => {
              setMode(mode === 'login' ? 'register' : 'login');
              setError('');
            }}
            style={{
              background: 'none',
              border: 'none',
              marginTop: '10px',
              cursor: 'pointer',
              textDecoration: 'underline',
              fontSize: '0.85rem',
              width: '100%',
            }}
          >
            {mode === 'login'
              ? 'Não tem conta? Cadastre-se agora'
              : 'Já possui conta? Fazer login'}
          </button>
        </form>
      </div>
    </div>
  );
}