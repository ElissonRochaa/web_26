package br.upe.eventohub.service.implementation;

import br.upe.eventohub.dtos.UsuarioRequestDTO;
import br.upe.eventohub.dtos.UsuarioResponseDTO;
import br.upe.eventohub.entity.Usuario;
import br.upe.eventohub.entity.enums.Perfil;
import br.upe.eventohub.exceptions.ConflitoException;
import br.upe.eventohub.exceptions.RecursoNaoEncontradoException;
import br.upe.eventohub.repository.UsuarioRepository;
import br.upe.eventohub.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UsuarioResponseDTO cadastrarUsuario(UsuarioRequestDTO dto) {
        if(verificarEmail(dto.email())){
            throw new ConflitoException("E-mail já cadastrado");
        }
        Usuario usuario = new Usuario(dto);
        usuario.setSenha(passwordEncoder.encode(dto.senha()));   // senha com hash (BCrypt)
        usuario.setPerfil(Perfil.PARTICIPANTE);

        return UsuarioResponseDTO.fromEntity(usuarioRepository.save(usuario));
    }

    @Override
    public UsuarioResponseDTO buscarPorEmail(String email) {
        Usuario usuario = usuarioRepository.findByEmail(email);
        if (usuario == null) {
            throw new RecursoNaoEncontradoException("Usuário não encontrado: " + email);
        }
        return UsuarioResponseDTO.fromEntity(usuario);
    }

    @Override
    public Page<UsuarioResponseDTO> buscarTodos(Pageable pageable) {
        return usuarioRepository.findAll(pageable)
                .map(UsuarioResponseDTO::fromEntity);
    }

    public boolean verificarEmail(String email){
        return usuarioRepository.existsByEmail(email);
    }
}
