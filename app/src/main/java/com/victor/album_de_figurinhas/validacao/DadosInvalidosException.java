package com.victor.album_de_figurinhas.validacao;

// Excecao usada quando algum dado esta incorreto
public class DadosInvalidosException extends Exception {

    public DadosInvalidosException(String mensagem) {
        super(mensagem);
    }
}