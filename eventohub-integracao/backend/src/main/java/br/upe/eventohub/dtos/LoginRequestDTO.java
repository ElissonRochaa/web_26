package br.upe.eventohub.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record LoginRequestDTO(
        @NotBlank(message = "O campo e-mail é obrigatório") @Email(message = "E-mail inválido")
        String email,
        @NotBlank(message = "O campo senha é obrigatório")
        String senha
) {
}
