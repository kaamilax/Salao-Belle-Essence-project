const BASE_URL = "http://localhost:8080/api";

async function request(endpoint, options = {}) {
  const response = await fetch(`${BASE_URL}${endpoint}`, {
    headers: {
      "Content-Type": "application/json",
      ...options.headers,
    },
    ...options,
  });

  if (response.status === 204) return null;

  const data = await response.json();

   if (!response.ok) {
    throw new Error(data.erro || data.message || `Erro ${response.status} (${response.statusText})`);
  }

  return data;
}

export const api = {
  
  cadastrarCliente: (dados) =>
    request("/clientes/cadastro", { method: "POST", body: JSON.stringify(dados) }),
  loginCliente: (dados) =>
    request("/clientes/login", { method: "POST", body: JSON.stringify(dados) }),

  
  cadastrarAdmin: (dados) =>
    request("/admins/cadastro", { method: "POST", body: JSON.stringify(dados) }),
  loginAdmin: (dados) =>
    request("/admins/login", { method: "POST", body: JSON.stringify(dados) }),
  listarAdmins: () => request("/admins"),

 
  criarAgendamento: (dados) =>
    request("/agendamentos", { method: "POST", body: JSON.stringify(dados) }),
  listarPorCliente: (clienteId) =>
    request(`/agendamentos/cliente/${clienteId}`),
  listarPorAdmin: (adminId) =>
    request(`/agendamentos/admin/${adminId}`),
  cancelarPorAdmin: (agendamentoId, adminId) =>
    request(`/agendamentos/${agendamentoId}/admin/${adminId}`, { method: "DELETE" }),
  cancelarPorCliente: (agendamentoId, clienteId) =>
    request(`/agendamentos/${agendamentoId}/cliente/${clienteId}`, { method: "DELETE" }),


};