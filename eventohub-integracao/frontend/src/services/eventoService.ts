import type { Event, EventoAPI, InscricaoAPI } from "../types/Event";
import { apiFetch } from "./api";

const MESES = ["JAN", "FEV", "MAR", "ABR", "MAI", "JUN",
               "JUL", "AGO", "SET", "OUT", "NOV", "DEZ"];

// Converte o JSON da API (EventoAPI) para o formato dos componentes (Event)
function paraEvent(api: EventoAPI, inscrito: boolean): Event {
  const [, mes, dia] = api.data.split("-");   // "2026-12-10"
  return {
    id: api.id,
    title: api.titulo,
    day: Number(dia),
    month: MESES[Number(mes) - 1],
    location: api.local,
    campus: api.campus,
    availableSeats: api.vagasDisponiveis,
    description: api.descricao,
    registered: inscrito,
    startTime: api.horaInicio.slice(0, 5),
    endTime: api.horaFim?.slice(0, 5),
    totalSeats: api.totalVagas,
  };
}

// GET /api/eventos + GET /api/inscricoes/minhas (em paralelo)
export async function listarEventos(): Promise<Event[]> {
  const [eventos, inscricoes] = await Promise.all([
    apiFetch<EventoAPI[]>("/api/eventos"),
    apiFetch<InscricaoAPI[]>("/api/inscricoes/minhas"),
  ]);
  const idsInscritos = inscricoes.map((i) => i.eventoId);
  return eventos.map((e) => paraEvent(e, idsInscritos.includes(e.id)));
}

// POST /api/inscricoes
export async function inscrever(eventoId: number): Promise<void> {
  await apiFetch<InscricaoAPI>("/api/inscricoes", {
    method: "POST",
    body: JSON.stringify({ eventoId }),
  });
}
