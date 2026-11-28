package br.upe.eventohub.controller;

import br.upe.eventohub.dtos.ErroResponseDTO;
import br.upe.eventohub.exceptions.ConflitoException;
import br.upe.eventohub.exceptions.RecursoNaoEncontradoException;
import br.upe.eventohub.exceptions.RegraNegocioException;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

@Slf4j
@RestControllerAdvice
public class RestExceptionHandler {

    // ---------- Exceções do EventoHub ----------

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

    @ExceptionHandler(RegraNegocioException.class)
    public ResponseEntity<ErroResponseDTO> regraNegocioException(
            RegraNegocioException ex, HttpServletRequest request
    ){
        return montar(HttpStatus.BAD_REQUEST, ex.getMessage(), request);
    }

    // ---------- Exceções do Spring ----------

    // @Valid falhou: devolve a mensagem do primeiro campo inválido
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErroResponseDTO> erroValidacao(
            MethodArgumentNotValidException ex, HttpServletRequest request
    ){
        FieldError campo = ex.getBindingResult().getFieldError();
        String mensagem = campo != null ? campo.getDefaultMessage() : "Dados inválidos";
        return montar(HttpStatus.BAD_REQUEST, mensagem, request);
    }

    // JSON malformado ou valor inválido (ex.: campus "CARUARU")
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErroResponseDTO> jsonInvalido(
            HttpMessageNotReadableException ex, HttpServletRequest request
    ){
        return montar(HttpStatus.BAD_REQUEST, "JSON inválido ou com valores não reconhecidos", request);
    }

    // Login com e-mail ou senha errados
    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ErroResponseDTO> credenciaisInvalidas(
            BadCredentialsException ex, HttpServletRequest request
    ){
        return montar(HttpStatus.UNAUTHORIZED, "E-mail ou senha inválidos", request);
    }

    // URL que não existe
    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<ErroResponseDTO> rotaNaoEncontrada(
            NoResourceFoundException ex, HttpServletRequest request
    ){
        return montar(HttpStatus.NOT_FOUND, "Rota não encontrada", request);
    }

    // Método HTTP errado (ex.: DELETE onde só existe GET)
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<ErroResponseDTO> metodoNaoSuportado(
            HttpRequestMethodNotSupportedException ex, HttpServletRequest request
    ){
        return montar(HttpStatus.METHOD_NOT_ALLOWED, "Método HTTP não suportado nesta rota", request);
    }

    // ---------- Rede de segurança: qualquer outro erro ----------

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErroResponseDTO> erroInesperado(
            Exception ex, HttpServletRequest request
    ){
        log.error("Erro inesperado em {}", request.getRequestURI(), ex);   // detalhes só no log
        return montar(HttpStatus.INTERNAL_SERVER_ERROR,
                "Erro interno no servidor. Tente novamente mais tarde.", request);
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
