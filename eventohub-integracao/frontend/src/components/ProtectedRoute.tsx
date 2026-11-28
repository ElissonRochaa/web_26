import { Navigate, Outlet } from "react-router-dom";
import { estaLogado } from "../services/sessao";

// "Porteiro": com token, mostra as rotas filhas; sem token, vai para o login
export default function ProtectedRoute() {
  return estaLogado() ? <Outlet /> : <Navigate to="/login" replace />;
}
