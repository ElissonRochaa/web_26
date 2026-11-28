// Formato usado pelos componentes da tela
export interface Event {
  id: number;
  title: string;
  day: number;
  month: string;
  location: string;
  campus: "Recife" | "Garanhuns";
  availableSeats: number;
  description?: string;
  registered?: boolean;
  // Novos: agora vêm da API
  startTime?: string;
  endTime?: string;
  totalSeats?: number;
}

// ---------- Formatos que a API devolve (DTOs do back-end) ----------

// EventoResponseDTO
export interface EventoAPI {
  id: number;
  titulo: string;
  descricao: string;
  data: string;            // "2026-12-10"
  horaInicio: string;      // "08:00"
  horaFim: string | null;
  local: string;
  campus: "Recife" | "Garanhuns";
  totalVagas: number;
  vagasDisponiveis: number;
}

// InscricaoResponseDTO
export interface InscricaoAPI {
  id: number;
  eventoId: number;
  tituloEvento: string;
  dataInscricao: string;
  status: string;
}

// LoginResponseDTO
export interface LoginResponse {
  token: string;
  nome: string;
  perfil: string;
}

// ErroResponseDTO (aula de tratamento de erros)
export interface ErroAPI {
  timestamp: string;
  status: number;
  erro: string;
  mensagem: string;
  caminho: string;
}
