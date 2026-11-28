import { useState, type FormEvent } from "react";
import { useNavigate } from "react-router-dom";
import { login } from "../services/authService";
import { mensagemDeErro } from "../services/api";

export default function LoginPage() {
  const navigate = useNavigate();

  const [email, setEmail] = useState("");
  const [senha, setSenha] = useState("");
  const [erro, setErro] = useState<string | null>(null);
  const [carregando, setCarregando] = useState(false);

  async function handleSubmit(e: FormEvent<HTMLFormElement>) {
    e.preventDefault();            // não recarrega a página
    setErro(null);
    setCarregando(true);
    try {
      await login(email, senha);   // POST /api/auth/login
      navigate("/eventos", { replace: true });
    } catch (err) {
      setErro(mensagemDeErro(err)); // ex.: "E-mail ou senha inválidos"
    } finally {
      setCarregando(false);
    }
  }

  return (
    <main className="login-page">
      <form className="login-card" onSubmit={handleSubmit}>
        <h1 className="login-logo">
          Evento<span>Hub</span> UPE
        </h1>
        <p className="login-subtitle">Entre para ver os eventos dos campi.</p>

        <label>
          E-mail
          <input
            type="email"
            value={email}
            required
            onChange={(e) => setEmail(e.target.value)}
          />
        </label>

        <label>
          Senha
          <input
            type="password"
            value={senha}
            required
            onChange={(e) => setSenha(e.target.value)}
          />
        </label>

        {erro && <p className="error-message">{erro}</p>}

        <button className="details-register-button" disabled={carregando}>
          {carregando ? "Entrando..." : "Entrar"}
        </button>
      </form>
    </main>
  );
}
