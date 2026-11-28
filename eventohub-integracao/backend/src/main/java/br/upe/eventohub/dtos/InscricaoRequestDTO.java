package br.upe.eventohub.dtos;

import jakarta.validation.constraints.NotNull;

// O usuário vem do token: o front só informa o evento
public record InscricaoRequestDTO(
        @NotNull(message = "O campo eventoId é obrigatório")
        Integer eventoId
) {
}
