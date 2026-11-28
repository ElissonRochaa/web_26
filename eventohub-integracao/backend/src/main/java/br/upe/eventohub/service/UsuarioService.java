package br.upe.eventohub.service;

import br.upe.eventohub.dtos.UsuarioRequestDTO;
import br.upe.eventohub.dtos.UsuarioResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UsuarioService {
    public UsuarioResponseDTO cadastrarUsuario(UsuarioRequestDTO dto);
    public UsuarioResponseDTO buscarPorEmail(String email);
    public Page<UsuarioResponseDTO> buscarTodos(Pageable pageable);
}
