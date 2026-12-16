package com.victor.album_de_figurinhas.regras;

// Guarda os totais do album
public class ResumoAlbum {

    private final int coladas;
    private final int faltando;
    private final int repetidasParaTroca;

    public ResumoAlbum(int coladas, int faltando, int repetidasParaTroca) {
        this.coladas = coladas;
        this.faltando = faltando;
        this.repetidasParaTroca = repetidasParaTroca;
    }

    public int getColadas() {
        return coladas;
    }

    public int getFaltando() {
        return faltando;
    }

    public int getRepetidasParaTroca() {
        return repetidasParaTroca;
    }
}