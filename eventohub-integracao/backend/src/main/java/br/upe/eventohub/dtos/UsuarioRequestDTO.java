package br.upe.eventohub.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UsuarioRequestDTO(
        @NotBlank(message = "O campo nome é obrigatório")
        String nome,
        @NotBlank(message = "O campo e-mail é obrigatório") @Email(message = "E-mail inválido")
        String email,
        @NotBlank(message = "O campo senha é obrigatório") @Size(min = 6, message = "A senha precisa ter no mínimo 6 caracteres")
        String senha,
        String telefone
) {

}
