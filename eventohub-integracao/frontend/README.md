# EventoHub UPE: front-end

React + Vite + TypeScript. Consome a API do `../backend`.

```bash
cp .env.example .env   # VITE_API_URL=http://localhost:8080
npm install
npm run dev            # http://localhost:5173
```

Estrutura principal:

```
src/
├── services/
│   ├── api.ts            fetch central: URL, token e erros da API
│   ├── sessao.ts         token e nome no localStorage
│   ├── authService.ts    login / logout
│   └── eventoService.ts  eventos e inscrições (GET/POST)
├── components/
│   └── ProtectedRoute.tsx  só deixa passar quem tem token
├── pages/
│   ├── LoginPage.tsx
│   ├── AreaLogada.tsx      carrega os dados e define as rotas internas
│   ├── ListagemEventos.tsx
│   └── MinhasInscricoes.tsx
└── types/Event.ts          tipos da tela e dos DTOs da API
```

Veja o `README.md` na raiz do projeto para rodar o back-end.
