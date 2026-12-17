package com.victor.album_de_figurinhas.regras;

import com.victor.album_de_figurinhas.model.Figurinha;
import com.victor.album_de_figurinhas.validacao.DadosInvalidosException;

import org.junit.Test;
import java.util.Arrays;

import static org.junit.Assert.*;

public class RegrasAlbumTest {

    private final RegrasAlbum regras = new RegrasAlbum();

    private Figurinha criarFigurinha(int quantidade) {
        return new Figurinha("A01", "Leao", "Animais", quantidade);
    }

    @Test
    public void estaRepetida_duasUnidades_retornaTrueEUmaParaTroca() {
        Figurinha f = criarFigurinha(2);
        assertTrue(regras.estaRepetida(f));
        assertEquals(1, regras.repetidasParaTroca(f));
    }

    @Test
    public void estaRepetida_umaUnidade_retornaFalse() {
        assertFalse(regras.estaRepetida(criarFigurinha(1)));
    }

    @Test
    public void estaFaltando_zeroUnidades_retornaTrueESemTroca() {
        Figurinha f = criarFigurinha(0);
        assertTrue(regras.estaFaltando(f));
        assertEquals(0, regras.repetidasParaTroca(f));
    }

    // Confere se os totais do album estao certos
    @Test
    public void calcularResumo_albumMisturado_contaTudoCerto() {
        ResumoAlbum resumo = regras.calcularResumo(Arrays.asList(
                criarFigurinha(0),
                criarFigurinha(1),
                criarFigurinha(3)));

        assertEquals(2, resumo.getColadas());
        assertEquals(1, resumo.getFaltando());
        assertEquals(2, resumo.getRepetidasParaTroca());
    }

    @Test
    public void registrarTroca_comRepetida_diminuiUmaUnidade() throws DadosInvalidosException {
        Figurinha f = criarFigurinha(3);
        regras.registrarTroca(f);
        assertEquals(2, f.getQuantidade());
    }

    // A ultima figurinha nao pode ser trocada
    @Test
    public void registrarTroca_semRepetida_lancaExcecaoENaoAltera() {
        Figurinha f = criarFigurinha(1);

        assertThrows(DadosInvalidosException.class,
                () -> regras.registrarTroca(f));

        assertEquals(1, f.getQuantidade());
    }

    @Test
    public void registrarTirada_abaixoDoLimite_somaUmaUnidade() throws DadosInvalidosException {
        Figurinha f = criarFigurinha(0);
        regras.registrarTirada(f);
        assertEquals(1, f.getQuantidade());
    }

    @Test
    public void registrarTirada_noLimite_lancaExcecao() {
        Figurinha f = criarFigurinha(99);

        assertThrows(DadosInvalidosException.class,
                () -> regras.registrarTirada(f));

        assertEquals(99, f.getQuantidade());
    }

    @Test
    public void registrarTirada_quantidadeNegativa_lancaExcecao() {
        Figurinha f = criarFigurinha(-1);

        assertThrows(DadosInvalidosException.class,
                () -> regras.registrarTirada(f));

        assertEquals(-1, f.getQuantidade());
    }
}