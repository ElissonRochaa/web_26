package br.upe.eventohub.controller;

import br.upe.eventohub.dtos.InscricaoRequestDTO;
import br.upe.eventohub.dtos.InscricaoResponseDTO;
import br.upe.eventohub.entity.Usuario;
import br.upe.eventohub.service.InscricaoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inscricoes")
@RequiredArgsConstructor
public class InscricaoController {

    private final InscricaoService inscricaoService;

    //inscrever (o usuário vem do token)
    //POST
    //api/inscricoes     body: { "eventoId": 1 }
    @PostMapping
    public ResponseEntity<InscricaoResponseDTO> inscrever(@RequestBody @Valid InscricaoRequestDTO dto,
                                                          @AuthenticationPrincipal Usuario usuario){
        InscricaoResponseDTO inscricao = inscricaoService.inscrever(dto.eventoId(), usuario);
        return ResponseEntity.status(HttpStatus.CREATED).body(inscricao);
    }

    //minhasInscricoes
    //GET
    //api/inscricoes/minhas
    @GetMapping("/minhas")
    public ResponseEntity<List<InscricaoResponseDTO>> minhasInscricoes(@AuthenticationPrincipal Usuario usuario){
        return ResponseEntity.ok(inscricaoService.buscarMinhasInscricoes(usuario));
    }
}
