package com.victor.album_de_figurinhas.regras;

import com.victor.album_de_figurinhas.model.Figurinha;
import com.victor.album_de_figurinhas.validacao.DadosInvalidosException;
import com.victor.album_de_figurinhas.validacao.FigurinhaValidator;

import java.util.List;

public class RegrasAlbum {

    // Se a quantidade for zero ainda falta no album
    public boolean estaFaltando(Figurinha figurinha) {
        return figurinha.getQuantidade() == 0;
    }

    // Mais de uma unidade significa que tem repetida
    public boolean estaRepetida(Figurinha figurinha) {
        return figurinha.getQuantidade() > 1;
    }

    public int repetidasParaTroca(Figurinha figurinha) {
        return Math.max(figurinha.getQuantidade() - 1, 0);
    }

    // Adiciona uma figurinha sem passar do limite
    public void registrarTirada(Figurinha figurinha) throws DadosInvalidosException {
        if (figurinha.getQuantidade() < 0) {
            throw new DadosInvalidosException("Quantidade nao pode ser negativa.");
        }
        if (figurinha.getQuantidade() >= FigurinhaValidator.QUANTIDADE_MAXIMA) {
            throw new DadosInvalidosException("Limite de figurinhas atingido.");
        }

        figurinha.setQuantidade(figurinha.getQuantidade() + 1);
    }

    // Nao pode trocar a unica figurinha que esta no album
    public void registrarTroca(Figurinha figurinha) throws DadosInvalidosException {
        if (!estaRepetida(figurinha)) {
            throw new DadosInvalidosException("Voce nao tem repetidas para trocar.");
        }

        figurinha.setQuantidade(figurinha.getQuantidade() - 1);
    }

    // Percorre todas as figurinhas e calcula o resumo
    public ResumoAlbum calcularResumo(List<Figurinha> figurinhas) {
        int coladas = 0;
        int faltando = 0;
        int repetidas = 0;

        for (Figurinha figurinha : figurinhas) {
            if (estaFaltando(figurinha)) {
                faltando++;
            } else {
                coladas++;
            }

            repetidas += repetidasParaTroca(figurinha);
        }

        return new ResumoAlbum(coladas, faltando, repetidas);
    }
}