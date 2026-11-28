import { useEffect, useState } from "react";
import { Navigate, Route, Routes, useNavigate } from "react-router-dom";

import Header from "../components/Header";
import ListagemEventos from "./ListagemEventos";
import MinhasInscricoes from "./MinhasInscricoes";

import { inscrever, listarEventos } from "../services/eventoService";
import { logout } from "../services/authService";
import { mensagemDeErro } from "../services/api";

import type { Event } from "../types/Event";

// Tudo que só aparece para quem está logado
export default function AreaLogada() {
  const navigate = useNavigate();

  const [events, setEvents] = useState<Event[]>([]);
  const [carregando, setCarregando] = useState(true);
  const [erro, setErro] = useState<string | null>(null);

  // Busca eventos (e quais o usuário já está inscrito) na API
  async function carregarEventos() {
    try {
      setEvents(await listarEventos());
    } catch (err) {
      setErro(mensagemDeErro(err));
    }
  }

  // Executa uma vez, quando a tela abre
  useEffect(() => {
    let ativo = true; // evita atualizar a tela depois que o usuário saiu dela

    listarEventos()
      .then((lista) => { if (ativo) setEvents(lista); })
      .catch((err) => { if (ativo) setErro(mensagemDeErro(err)); })
      .finally(() => { if (ativo) setCarregando(false); });

    return () => { ativo = false; };
  }, []);

  const handleRegister = async (eventId: number) => {
    setErro(null);
    try {
      await inscrever(eventId);    // POST /api/inscricoes
      await carregarEventos();     // atualiza vagas e "Inscrito"
    } catch (err) {
      setErro(mensagemDeErro(err)); // ex.: "Evento lotado"
    }
  };

  const handleLogout = () => {
    logout();
    navigate("/login", { replace: true });
  };

  return (
    <div className="app">
      <Header onLogout={handleLogout} />

      {erro && (
        <div className="events-container">
          <div className="error-message" onClick={() => setErro(null)}>
            {erro} <span className="error-close">×</span>
          </div>
        </div>
      )}

      {carregando ? (
        <div className="events-container">
          <div className="empty-state">Carregando eventos...</div>
        </div>
      ) : (
        <Routes>
          <Route
            path="eventos"
            element={<ListagemEventos events={events} onRegister={handleRegister} />}
          />
          <Route
            path="inscricoes"
            element={<MinhasInscricoes events={events} />}
          />
          <Route path="*" element={<Navigate to="/eventos" replace />} />
        </Routes>
      )}
    </div>
  );
}
