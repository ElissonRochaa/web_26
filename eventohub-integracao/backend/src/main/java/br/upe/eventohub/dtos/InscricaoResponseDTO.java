package br.upe.eventohub.dtos;

import br.upe.eventohub.entity.Inscricao;
import br.upe.eventohub.entity.enums.StatusInscricao;

import java.time.LocalDateTime;

public record InscricaoResponseDTO(
        Integer id,
        Integer eventoId,
        String tituloEvento,
        LocalDateTime dataInscricao,
        StatusInscricao status
) {

    public static InscricaoResponseDTO fromEntity(Inscricao inscricao){
        return new InscricaoResponseDTO(
                inscricao.getId(),
                inscricao.getEvento().getID(),
                inscricao.getEvento().getTitulo(),
                inscricao.getDataInscricao(),
                inscricao.getStatusInscricao()
        );
    }
}
