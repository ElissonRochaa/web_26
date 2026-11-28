import type { LoginResponse } from "../types/Event";
import { apiFetch } from "./api";
import { limparSessao, salvarSessao } from "./sessao";

// POST /api/auth/login -> guarda token e nome no navegador
export async function login(email: string, senha: string): Promise<void> {
  const resposta = await apiFetch<LoginResponse>("/api/auth/login", {
    method: "POST",
    body: JSON.stringify({ email, senha }),
  });
  salvarSessao(resposta);
}

export function logout() {
  limparSessao();
}
