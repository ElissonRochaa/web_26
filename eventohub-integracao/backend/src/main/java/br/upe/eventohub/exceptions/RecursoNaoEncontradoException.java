package br.upe.eventohub.exceptions;

// 404 - o recurso procurado não existe
public class RecursoNaoEncontradoException extends RuntimeException {

    public RecursoNaoEncontradoException(String mensagem){
        super(mensagem);
    }

}
