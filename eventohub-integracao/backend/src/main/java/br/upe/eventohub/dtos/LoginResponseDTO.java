package br.upe.eventohub.dtos;

// Além do token, o front precisa do nome (cabeçalho) e do perfil
public record LoginResponseDTO(
        String token,
        String nome,
        String perfil
) {
}
