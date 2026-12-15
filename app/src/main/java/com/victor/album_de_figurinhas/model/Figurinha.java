package com.victor.album_de_figurinhas.model;

public class Figurinha {
    private long id;
    private String codgio;
    private String nome;
    private String colecao;
    private int quantidade;

    public Figurinha() {

    }

    public Figurinha(String codigo, String nome, String colecao, int quantidade) {
        this.codigo = codigo;
        this.nome = nome;
        this.colecao = colecao;
        this.quantidade = quantidade;
    }

    public long getId() {
        return id;
    }

    public void setID(long id) {
        this.id = id;
    }

    public String getCodgio() {
        return codgio;
    }

    public void setCodgio(String codigo) {
        this.codgio =  codgio;
    }

    public String getNome(){
        return nome;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public String getColecao() {
        return colecao;
    }

    public void setColecao(String colecao) {
        this.colecao = colecao;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade =  quantidade;
    }

}
