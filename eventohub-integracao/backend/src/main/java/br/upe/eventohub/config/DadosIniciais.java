package br.upe.eventohub.config;

import br.upe.eventohub.entity.Endereco;
import br.upe.eventohub.entity.Evento;
import br.upe.eventohub.entity.Inscricao;
import br.upe.eventohub.entity.Usuario;
import br.upe.eventohub.entity.enums.Campus;
import br.upe.eventohub.entity.enums.Perfil;
import br.upe.eventohub.entity.enums.StatusInscricao;
import br.upe.eventohub.entity.enums.TipoEvento;
import br.upe.eventohub.repository.EventoRepository;
import br.upe.eventohub.repository.InscricaoRepository;
import br.upe.eventohub.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * Cria usuários e eventos de exemplo na primeira execução, para a aula.
 * Para desligar: APP_DADOS_INICIAIS=false no .env.
 */
@Component
@RequiredArgsConstructor
public class DadosIniciais implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final EventoRepository eventoRepository;
    private final InscricaoRepository inscricaoRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${APP_DADOS_INICIAIS:true}")
    private boolean ativo;

    @Override
    public void run(String... args) {
        if (!ativo || usuarioRepository.existsByEmail("admin@upe.br")) {
            return; // já foi executado antes (ou está desligado)
        }

        Usuario admin = criarUsuario("Administrador", "admin@upe.br", Perfil.ADMINISTRADOR);
        criarUsuario("Maria Eduarda", "maria@upe.br", Perfil.PARTICIPANTE);

        criarEvento("Semana da Computação UPE",
                "Palestras e minicursos sobre tecnologia, inteligência artificial e desenvolvimento de software.",
                10, LocalTime.of(8, 0), LocalTime.of(18, 0), "Auditório Central", Campus.RECIFE, 50, admin);
        criarEvento("Feira de Extensão UPE",
                "Apresentação dos projetos de extensão desenvolvidos pela comunidade acadêmica.",
                15, LocalTime.of(9, 0), LocalTime.of(17, 0), "Praça de Eventos", Campus.GARANHUNS, 40, admin);
        Evento hackathon = criarEvento("Hackathon UPE",
                "Equipes criam soluções inovadoras para desafios propostos pela universidade.",
                20, LocalTime.of(8, 0), LocalTime.of(20, 0), "Laboratório 3", Campus.RECIFE, 1, admin);
        criarEvento("Roda de Conversa: Carreiras em Dados",
                "Conversa com profissionais da área de dados sobre mercado e carreira.",
                25, LocalTime.of(14, 0), LocalTime.of(17, 0), "Auditório Central", Campus.RECIFE, 60, admin);

        // O Hackathon tem 1 vaga e já está ocupada: aparece como "Lotado" no front
        Inscricao inscricao = new Inscricao();
        inscricao.setEvento(hackathon);
        inscricao.setUsuario(admin);
        inscricao.setDataInscricao(LocalDateTime.now());
        inscricao.setStatusInscricao(StatusInscricao.APROVADO);
        inscricaoRepository.save(inscricao);
    }

    private Usuario criarUsuario(String nome, String email, Perfil perfil) {
        Usuario usuario = new Usuario();
        usuario.setNome(nome);
        usuario.setEmail(email);
        usuario.setSenha(passwordEncoder.encode("123456"));
        usuario.setPerfil(perfil);
        return usuarioRepository.save(usuario);
    }

    private Evento criarEvento(String titulo, String descricao, int diasAPartirDeHoje, LocalTime inicio,
                               LocalTime fim, String local, Campus campus, int vagas, Usuario organizador) {
        Endereco endereco = new Endereco();
        endereco.setLogradouro(local);

        Evento evento = new Evento();
        evento.setTitulo(titulo);
        evento.setDescricao(descricao);
        evento.setData(LocalDate.now().plusDays(diasAPartirDeHoje));
        evento.setHora(inicio);
        evento.setHoraFim(fim);
        evento.setLocal(endereco);
        evento.setCampus(campus);
        evento.setCapacidade_max(vagas);
        evento.setTipoEvento(TipoEvento.PRESENCIAL);
        evento.setOrganizador(organizador);
        return eventoRepository.save(evento);
    }
}
