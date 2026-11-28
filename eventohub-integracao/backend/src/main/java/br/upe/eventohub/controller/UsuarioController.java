package br.upe.eventohub.controller;

import br.upe.eventohub.dtos.UsuarioRequestDTO;
import br.upe.eventohub.dtos.UsuarioResponseDTO;
import br.upe.eventohub.service.UsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    //cadastrarUsuario (rota pública: é o "criar conta")
    //POST
    //api/usuarios
    @PostMapping
    public ResponseEntity<UsuarioResponseDTO> cadastrarUsuario(@RequestBody @Valid UsuarioRequestDTO dto){
        UsuarioResponseDTO usuarioCadastrado = usuarioService.cadastrarUsuario(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(usuarioCadastrado);
    }

    //buscarTodos (paginado: ?page=0&size=10)
    //GET
    //api/usuarios
    @GetMapping
    public ResponseEntity<Page<UsuarioResponseDTO>> buscarTodos(Pageable pageable){
        return ResponseEntity.ok(usuarioService.buscarTodos(pageable));
    }

}
