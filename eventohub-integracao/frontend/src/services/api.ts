import type { ErroAPI } from "../types/Event";
import { getToken, limparSessao } from "./sessao";

// Endereço da API: vem do .env (VITE_API_URL)
const API_URL = import.meta.env.VITE_API_URL ?? "http://localhost:8080";

// Erro devolvido pela API: guarda o status e a mensagem do ErroResponseDTO
export class ApiError extends Error {
  status: number;

  constructor(status: number, mensagem: string) {
    super(mensagem);
    this.status = status;
  }
}

// Um único lugar para chamar a API: URL base, JSON, token e erros
export async function apiFetch<T>(caminho: string, opcoes: RequestInit = {}): Promise<T> {
  const token = getToken();

  const headers = new Headers(opcoes.headers);
  headers.set("Content-Type", "application/json");
  if (token) {
    headers.set("Authorization", `Bearer ${token}`);
  }

  const resposta = await fetch(`${API_URL}${caminho}`, { ...opcoes, headers });

  // Tinha token e mesmo assim deu 401: o token expirou ou é inválido
  if (resposta.status === 401 && token) {
    limparSessao();
    window.location.href = "/login";
  }

  if (!resposta.ok) {
    const erro = (await resposta.json().catch(() => null)) as ErroAPI | null;
    throw new ApiError(resposta.status, erro?.mensagem ?? `Erro ${resposta.status} ao chamar a API`);
  }

  if (resposta.status === 204) {
    return undefined as T; // resposta sem corpo
  }
  return (await resposta.json()) as T;
}

// Texto amigável para mostrar na tela
export function mensagemDeErro(err: unknown): string {
  if (err instanceof ApiError) {
    return err.message;
  }
  return "Não foi possível conectar ao servidor.";
}
