package br.upe.eventohub.service;

import br.upe.eventohub.dtos.InscricaoResponseDTO;
import br.upe.eventohub.entity.Usuario;

import java.util.List;

public interface InscricaoService {

    // inscreve o usuário logado em um evento
    public InscricaoResponseDTO inscrever(Integer eventoId, Usuario usuario);
    // inscrições do usuário logado
    public List<InscricaoResponseDTO> buscarMinhasInscricoes(Usuario usuario);
}
