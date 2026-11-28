package br.upe.eventohub.controller;

import br.upe.eventohub.dtos.EventoResponseDTO;
import br.upe.eventohub.entity.Evento;
import br.upe.eventohub.entity.Usuario;
import br.upe.eventohub.service.EventoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/eventos")
@RequiredArgsConstructor
public class EventoController {

    private final EventoService eventoService;

    //cadastrarEvento (só ADMINISTRADOR, ver SecurityConfig)
    //POST
    //api/eventos
    @PostMapping
    public ResponseEntity<EventoResponseDTO> cadastrarEvento(@RequestBody Evento evento,
                                                             @AuthenticationPrincipal Usuario organizador){
        EventoResponseDTO criado = eventoService.cadastrarEvento(evento, organizador);
        return ResponseEntity.status(HttpStatus.CREATED).body(criado);
    }

    //buscarEventoPorID
    //GET
    //api/eventos/{id}
    @GetMapping("/{id}")
    public ResponseEntity<EventoResponseDTO> buscarPorId(@PathVariable("id") Integer id){
        return ResponseEntity.ok(eventoService.buscarEventoPorId(id));
    }

    //buscarTodos
    //GET
    //api/eventos
    @GetMapping
    public ResponseEntity<List<EventoResponseDTO>> buscarTodos(){
        return ResponseEntity.ok(eventoService.buscarTodosEventos());
    }

}
