package br.upe.eventohub.service;

import br.upe.eventohub.dtos.EventoResponseDTO;
import br.upe.eventohub.entity.Evento;
import br.upe.eventohub.entity.Usuario;

import java.util.List;

public interface EventoService {

    //cadastrarEvento (o organizador é o usuário logado)
    public EventoResponseDTO cadastrarEvento(Evento evento, Usuario organizador);
    //BuscarEventoPorID
    public EventoResponseDTO buscarEventoPorId(Integer id);
    //BuscarTodosEventos
    public List<EventoResponseDTO> buscarTodosEventos();

}
