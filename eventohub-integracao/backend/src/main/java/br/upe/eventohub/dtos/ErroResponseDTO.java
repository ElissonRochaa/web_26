package br.upe.eventohub.dtos;

import java.time.LocalDateTime;

public record ErroResponseDTO(
        LocalDateTime timestamp,
        int status,
        String erro,
        String mensagem,
        String caminho
) {

    public static ErroResponseDTO of(int status, String erro, String mensagem, String caminho){
        return new ErroResponseDTO(LocalDateTime.now(), status, erro, mensagem, caminho);
    }
}
