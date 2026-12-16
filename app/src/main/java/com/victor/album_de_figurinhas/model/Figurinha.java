package com.victor.album_de_figurinhas.model;

// Guarda os dados de cada figurinha do album
public class Figurinha {
    private long id;
    private String codigo;
    private String nome;
    private String colecao;
    private int quantidade;

    public Figurinha() {
    }

    // Construtor usado para cadastrar uma figurinha
    public Figurinha(String codigo, String nome, String colecao, int quantidade) {
        this.codigo = codigo;
        this.nome = nome;
        this.colecao = colecao;
        this.quantidade = quantidade;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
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
        this.quantidade = quantidade;
    }
}