import { NavLink } from "react-router-dom";
import { getNome } from "../services/sessao";

interface HeaderProps {
  onLogout: () => void;
}

export default function Header({ onLogout }: HeaderProps) {
  return (
    <header className="header">
      <div className="header-content">
        <div className="brand-area">
          <h1 className="logo">
            Evento<span>Hub</span> UPE
          </h1>

          <p>
            Olá, {getNome()} — veja o que está rolando nos campi.
          </p>
        </div>

        <nav className="main-menu">
          <NavLink
            to="/eventos"
            className={({ isActive }) => (isActive ? "menu-active" : "")}
          >
            Eventos
          </NavLink>

          <NavLink
            to="/inscricoes"
            className={({ isActive }) => (isActive ? "menu-active" : "")}
          >
            Minhas inscrições
          </NavLink>

          <button className="logout-button" onClick={onLogout}>
            Sair
          </button>
        </nav>
      </div>
    </header>
  );
}
