package br.upe.eventohub.exceptions;

// 400 - uma regra de negócio foi violada (ex.: evento lotado)
public class RegraNegocioException extends RuntimeException {

    public RegraNegocioException(String mensagem){
        super(mensagem);
    }
}
