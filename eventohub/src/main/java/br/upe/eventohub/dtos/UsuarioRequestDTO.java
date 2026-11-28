package br.upe.eventohub.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UsuarioRequestDTO(
        @NotBlank
        String nome,
        @NotBlank @Email
        String email,
        @NotBlank(message = "O campo senha é obrigatorio") @Size(min=6, message = "O campo precisa ter no minimo 6 caracteres")
        String senha,
        String telefone
) {

}
