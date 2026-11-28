package br.upe.eventohub.dtos;

import br.upe.eventohub.entity.Evento;

import java.time.LocalDate;
import java.time.LocalTime;

// O que a tela de eventos precisa. Nada de entidade inteira (sem senha do organizador, sem loop no JSON).
public record EventoResponseDTO(
        Integer id,
        String titulo,
        String descricao,
        LocalDate data,
        LocalTime horaInicio,
        LocalTime horaFim,
        String local,
        String campus,
        int totalVagas,
        long vagasDisponiveis
) {

    public static EventoResponseDTO fromEntity(Evento evento, long vagasOcupadas){
        return new EventoResponseDTO(
                evento.getID(),
                evento.getTitulo(),
                evento.getDescricao(),
                evento.getData(),
                evento.getHora(),
                evento.getHoraFim(),
                evento.getLocal() != null ? evento.getLocal().getLogradouro() : "Online",
                evento.getCampus() != null ? evento.getCampus().getNome() : null,
                evento.getCapacidade_max(),
                Math.max(0, evento.getCapacidade_max() - vagasOcupadas)
        );
    }
}
