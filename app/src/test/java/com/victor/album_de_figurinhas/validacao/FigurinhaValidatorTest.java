package com.victor.album_de_figurinhas.validacao;

import com.victor.album_de_figurinhas.model.Figurinha;
import org.junit.Test;

import static org.junit.Assert.*;

public class FigurinhaValidatorTest {

    private final FigurinhaValidator validator = new FigurinhaValidator();

    @Test
    public void validar_figurinhaCompleta_naoLancaExcecao() throws DadosInvalidosException {
        validator.validar(new Figurinha("A01", "Leao", "Animais", 3));
    }

    // Testando campos invalidos
    @Test
    public void validar_codigoVazio_lancaExcecao() {
        assertThrows(DadosInvalidosException.class,
                () -> validator.validar(new Figurinha("", "Leao", "Animais", 1)));
    }

    @Test
    public void validar_codigoLongoDemais_lancaExcecao() {
        assertThrows(DadosInvalidosException.class,
                () -> validator.validar(new Figurinha("12345678901", "Leao", "Animais", 1)));
    }

    @Test
    public void validar_quantidadeNegativa_lancaExcecao() {
        assertThrows(DadosInvalidosException.class,
                () -> validator.validar(new Figurinha("A01", "Leao", "Animais", -1)));
    }

    @Test
    public void converterNumero_textoNaoNumerico_lancaExcecao() {
        assertThrows(DadosInvalidosException.class,
                () -> validator.converterNumero("abc", "Quantidade"));
    }

    @Test
    public void converterNumero_numeroComEspacos_converte() throws DadosInvalidosException {
        assertEquals(3, validator.converterNumero(" 3 ", "Quantidade"));
    }
}