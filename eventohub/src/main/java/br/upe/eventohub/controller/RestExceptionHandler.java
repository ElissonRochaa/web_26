package br.upe.eventohub.controller;

import br.upe.eventohub.dtos.ErroResponseDTO;
import br.upe.eventohub.exceptions.ConflitoException;
import br.upe.eventohub.exceptions.RecursoNaoEncontradoException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class RestExceptionHandler {

    @ExceptionHandler(ConflitoException.class)
    public ResponseEntity<ErroResponseDTO> conflitoException(
            ConflitoException ex, HttpServletRequest request
    ){
        return montar(HttpStatus.CONFLICT, ex.getMessage(), request);
    }

    @ExceptionHandler(RecursoNaoEncontradoException.class)
    public ResponseEntity<ErroResponseDTO> recursoNaoEncontradoException(
            RecursoNaoEncontradoException ex, HttpServletRequest request
    ){
        return montar(HttpStatus.NOT_FOUND, ex.getMessage(), request);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErroResponseDTO> erroValidacao(
            MethodArgumentNotValidException ex, HttpServletRequest request
    ){
        return montar(HttpStatus.BAD_REQUEST, ex.getBindingResult().getFieldError().getDefaultMessage(), request);
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ErroResponseDTO> runtimeException(
            RuntimeException ex, HttpServletRequest request
    ){
        return montar(HttpStatus.INTERNAL_SERVER_ERROR, ex.getMessage(), request);
    }

    private ResponseEntity<ErroResponseDTO> montar(HttpStatus status, String mensagem,
                                                   HttpServletRequest request){
        ErroResponseDTO erro = ErroResponseDTO.of(status.value(),
                status.getReasonPhrase(), mensagem,
                request.getRequestURI()
        );
        return ResponseEntity.status(status).body(erro);
    }

}
