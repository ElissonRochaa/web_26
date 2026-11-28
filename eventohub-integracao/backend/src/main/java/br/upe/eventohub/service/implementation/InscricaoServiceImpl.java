package br.upe.eventohub.service.implementation;

import br.upe.eventohub.dtos.InscricaoResponseDTO;
import br.upe.eventohub.entity.Evento;
import br.upe.eventohub.entity.Inscricao;
import br.upe.eventohub.entity.Usuario;
import br.upe.eventohub.entity.enums.StatusInscricao;
import br.upe.eventohub.exceptions.ConflitoException;
import br.upe.eventohub.exceptions.RecursoNaoEncontradoException;
import br.upe.eventohub.exceptions.RegraNegocioException;
import br.upe.eventohub.repository.EventoRepository;
import br.upe.eventohub.repository.InscricaoRepository;
import br.upe.eventohub.service.InscricaoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class InscricaoServiceImpl implements InscricaoService {

    private final InscricaoRepository inscricaoRepository;
    private final EventoRepository eventoRepository;

    @Override
    @Transactional
    public InscricaoResponseDTO inscrever(Integer eventoId, Usuario usuario) {
        Evento evento = eventoRepository.findById(eventoId).orElseThrow(
                () -> new RecursoNaoEncontradoException("Evento não encontrado: id " + eventoId)  // 404
        );

        if (inscricaoRepository.existsByEventoAndUsuario(evento, usuario)) {
            throw new ConflitoException("Você já está inscrito neste evento");                  // 409
        }

        long ocupadas = inscricaoRepository
                .countByEventoAndStatusInscricaoNot(evento, StatusInscricao.CANCELADO);
        if (ocupadas >= evento.getCapacidade_max()) {
            throw new RegraNegocioException("Evento lotado");                                  // 400
        }

        Inscricao inscricao = new Inscricao();
        inscricao.setEvento(evento);
        inscricao.setUsuario(usuario);
        inscricao.setDataInscricao(LocalDateTime.now());
        inscricao.setStatusInscricao(StatusInscricao.APROVADO);
        return InscricaoResponseDTO.fromEntity(inscricaoRepository.save(inscricao));
    }

    @Override
    public List<InscricaoResponseDTO> buscarMinhasInscricoes(Usuario usuario) {
        return inscricaoRepository.findByUsuario(usuario).stream()
                .map(InscricaoResponseDTO::fromEntity)
                .toList();
    }
}
