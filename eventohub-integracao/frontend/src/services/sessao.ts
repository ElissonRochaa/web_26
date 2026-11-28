import type { LoginResponse } from "../types/Event";

// Chaves usadas no localStorage
const TOKEN_KEY = "eventohub_token";
const NOME_KEY = "eventohub_nome";

export function salvarSessao(login: LoginResponse) {
  localStorage.setItem(TOKEN_KEY, login.token);
  localStorage.setItem(NOME_KEY, login.nome);
}

export function getToken(): string | null {
  return localStorage.getItem(TOKEN_KEY);
}

export function getNome(): string {
  return localStorage.getItem(NOME_KEY) ?? "";
}

export function estaLogado(): boolean {
  return getToken() !== null;
}

export function limparSessao() {
  localStorage.removeItem(TOKEN_KEY);
  localStorage.removeItem(NOME_KEY);
}
