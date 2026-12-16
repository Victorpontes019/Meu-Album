package com.victor.album_de_figurinhas.validacao;

import com.victor.album_de_figurinhas.model.Figurinha;

/** Valida os dados da figurinha antes de salvar. */
public class FigurinhaValidator {
    public static final int TAMANHO_MAXIMO_CODIGO = 10;
    public static final int TAMANHO_MAXIMO_NOME = 40;
    public static final int QUANTIDADE_MAXIMA = 99;

    /**
     * Confere os campos e a quantidade.
     * @param figurinha figurinha que sera validada
     * @throws DadosInvalidosException quando algum dado estiver invalido
     */
    public void validar(Figurinha figurinha) throws DadosInvalidosException {
        if (figurinha == null) {
            throw new DadosInvalidosException("Nenhuma figurinha foi informada.");
        }

        exigirTexto(figurinha.getCodigo(), "Código", TAMANHO_MAXIMO_CODIGO);
        exigirTexto(figurinha.getNome(), "Nome", TAMANHO_MAXIMO_NOME);
        exigirTexto(figurinha.getColecao(), "Coleção", TAMANHO_MAXIMO_NOME);

        if (figurinha.getQuantidade() < 0) {
            throw new DadosInvalidosException("Quantidade não pode ser negativa.");
        }

        if (figurinha.getQuantidade() > QUANTIDADE_MAXIMA) {
            throw new DadosInvalidosException("Quantidade deve ser no máximo " + QUANTIDADE_MAXIMA + ".");
        }
    }

    /**
     * Converte o texto digitado em numero inteiro.
     * @param texto valor digitado
     * @param nomeCampo nome do campo
     * @return numero convertido
     * @throws DadosInvalidosException quando o valor for invalido
     */
    public int converterNumero(String texto, String nomeCampo) throws DadosInvalidosException {
        if (texto == null || texto.trim().isEmpty()) {
            throw new DadosInvalidosException(nomeCampo + " é obrigatório.");
        }

        try {
            return Integer.parseInt(texto.trim());
        } catch (NumberFormatException e) {
            throw new DadosInvalidosException(nomeCampo + " deve ser um número inteiro.");
        }
    }

    // Verifica se o campo esta vazio ou passou do limite
    private void exigirTexto(String valor, String nomeCampo, int tamanhoMaximo) throws DadosInvalidosException {
        if (valor == null || valor.trim().isEmpty()) {
            throw new DadosInvalidosException(nomeCampo + " é obrigatório.");
        }

        if (valor.trim().length() > tamanhoMaximo) {
            throw new DadosInvalidosException(nomeCampo + " deve ter no máximo " + tamanhoMaximo + " caracteres.");
        }
    }
}