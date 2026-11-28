package br.upe.eventohub.service.implementation;

import br.upe.eventohub.dtos.EventoResponseDTO;
import br.upe.eventohub.entity.Evento;
import br.upe.eventohub.entity.Usuario;
import br.upe.eventohub.entity.enums.StatusInscricao;
import br.upe.eventohub.exceptions.RecursoNaoEncontradoException;
import br.upe.eventohub.repository.EventoRepository;
import br.upe.eventohub.repository.InscricaoRepository;
import br.upe.eventohub.service.EventoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EventoServiceImpl implements EventoService {

    private final EventoRepository eventoRepository;
    private final InscricaoRepository inscricaoRepository;

    @Override
    @Transactional
    public EventoResponseDTO cadastrarEvento(Evento evento, Usuario organizador) {
        evento.setOrganizador(organizador);
        return paraDTO(eventoRepository.save(evento));
    }

    @Override
    public EventoResponseDTO buscarEventoPorId(Integer id) {
        Evento evento = eventoRepository.findById(id).orElseThrow(
                () -> new RecursoNaoEncontradoException("Evento não encontrado: id " + id)
        );
        return paraDTO(evento);
    }

    @Override
    public List<EventoResponseDTO> buscarTodosEventos() {
        return eventoRepository.findAll().stream()
                .map(this::paraDTO)
                .toList();
    }

    // Calcula as vagas ocupadas e monta o DTO que vai para o front
    private EventoResponseDTO paraDTO(Evento evento) {
        long ocupadas = inscricaoRepository
                .countByEventoAndStatusInscricaoNot(evento, StatusInscricao.CANCELADO);
        return EventoResponseDTO.fromEntity(evento, ocupadas);
    }
}
