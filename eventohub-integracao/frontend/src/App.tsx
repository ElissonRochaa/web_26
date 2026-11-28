import { BrowserRouter, Route, Routes } from "react-router-dom";

import LoginPage from "./pages/LoginPage";
import AreaLogada from "./pages/AreaLogada";
import ProtectedRoute from "./components/ProtectedRoute";

function App() {
  return (
    <BrowserRouter>
      <Routes>
        {/* Rota pública */}
        <Route path="/login" element={<LoginPage />} />

        {/* Rotas protegidas: só com token */}
        <Route element={<ProtectedRoute />}>
          <Route path="/*" element={<AreaLogada />} />
        </Route>
      </Routes>
    </BrowserRouter>
  );
}

export default App;
