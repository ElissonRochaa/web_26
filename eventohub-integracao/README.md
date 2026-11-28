# EventoHub UPE: integração Back-end + Front-end

Projeto da disciplina **Programação para WEB** (UPE).
Back-end em **Spring Boot** + front-end em **React**, conectados por uma API REST com login **JWT**.

```
eventohub-integracao/
├── backend/    API Spring Boot (Java 21)  -> http://localhost:8080
└── frontend/   React + Vite + TypeScript  -> http://localhost:5173
```

## 1. Rodando o back-end

1. Crie o arquivo `backend/.env` a partir do `backend/.env.example` e preencha os dados do seu PostgreSQL:

   ```properties
   DB_URL=jdbc:postgresql://localhost:5432/eventohub
   DB_USERNAME=postgres
   DB_PASSWORD=sua-senha
   JWT_SECRET=um-texto-longo-e-aleatorio
   CORS_ORIGEM=http://localhost:5173
   ```

2. Abra a pasta `backend` no IntelliJ e rode `EventohubApplication` (ou `./mvnw spring-boot:run` dentro de `backend`).

> O `.env` **não vai para o GitHub** (está no `.gitignore`). Nunca coloque senha direto no `application.properties`.

Na primeira execução, a classe `DadosIniciais` cria dados de exemplo:

| Usuário | E-mail | Senha | Perfil |
|---|---|---|---|
| Administrador | `admin@upe.br` | `123456` | ADMINISTRADOR |
| Maria Eduarda | `maria@upe.br` | `123456` | PARTICIPANTE |

Além de 4 eventos (o *Hackathon UPE* já começa lotado). Para desligar: `APP_DADOS_INICIAIS=false` no `.env`.

## 2. Rodando o front-end

```bash
cd frontend
cp .env.example .env     # VITE_API_URL=http://localhost:8080
npm install
npm run dev
```

Acesse http://localhost:5173 e entre com `maria@upe.br` / `123456`.

## 3. Contrato da API usado pelo front

| Método | URI | Corpo | Resposta | Acesso |
|---|---|---|---|---|
| POST | `/api/auth/login` | `{ email, senha }` | `{ token, nome, perfil }` | público |
| POST | `/api/usuarios` | `{ nome, email, senha, telefone }` | `UsuarioResponseDTO` (201) | público |
| GET | `/api/eventos` | — | `EventoResponseDTO[]` | logado |
| GET | `/api/eventos/{id}` | — | `EventoResponseDTO` | logado |
| POST | `/api/eventos` | `Evento` | `EventoResponseDTO` (201) | ADMINISTRADOR |
| POST | `/api/inscricoes` | `{ eventoId }` | `InscricaoResponseDTO` (201) | logado |
| GET | `/api/inscricoes/minhas` | — | `InscricaoResponseDTO[]` | logado |

Todas as rotas "logado" exigem o cabeçalho `Authorization: Bearer <token>`.
Os erros seguem o `ErroResponseDTO`: `{ timestamp, status, erro, mensagem, caminho }`.

## 4. O que foi feito para integrar (passo a passo da aula)

**Back-end**

1. **CORS** liberando o front em `security/SecurityConfig.java` (`.cors(...)` + `corsConfigurationSource()`).
2. **EventoResponseDTO**: o JSON pensado para a tela, com `campus` e `horaFim` novos em `Evento` e vagas calculadas.
3. **Inscrições**: `InscricaoController` e `InscricaoServiceImpl` (`POST /api/inscricoes`, `GET /api/inscricoes/minhas`), com o usuário vindo do token (`@AuthenticationPrincipal`).
4. **Login** devolvendo `token`, `nome` e `perfil` (`AuthController`).
5. Segurança com JWT (aula 06), tratamento de erros completo (aula 05) e configuração via `.env`.

**Front-end**

6. `services/api.ts`: um `fetch` central (URL do `.env`, token e erros da API).
7. `pages/LoginPage.tsx` + `services/authService.ts` + `services/sessao.ts`.
8. `react-router-dom` com `components/ProtectedRoute.tsx` e `pages/AreaLogada.tsx`.
9. `services/eventoService.ts`: busca eventos e inscrições e converte o JSON para o formato dos componentes.
10. Inscrição pela API, mensagens de erro do back na tela, logout e sessão expirada (401).

## 5. Exercícios sugeridos

- Criar a tela **Criar conta** usando `POST /api/usuarios`.
- Permitir **cancelar** uma inscrição (novo endpoint no back + botão no front).
- Mostrar um menu de **cadastro de eventos** apenas para `perfil === "ADMINISTRADOR"`.
