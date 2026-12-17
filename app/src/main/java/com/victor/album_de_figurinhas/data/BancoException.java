package com.victor.album_de_figurinhas.data;

/** Excecao usada para tratar falhas do banco. */
public class BancoException extends Exception {

    public BancoException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}