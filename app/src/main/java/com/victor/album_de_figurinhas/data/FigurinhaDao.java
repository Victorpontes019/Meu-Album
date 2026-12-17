package com.victor.album_de_figurinhas.data;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.util.Log;

import com.victor.album_de_figurinhas.model.Figurinha;

import java.util.ArrayList;
import java.util.List;

/** Cuida do cadastro, consulta, edicao e exclusao das figurinhas. */
public class FigurinhaDao {

    private static final String TAG = "FigurinhaDao";
    private static final String FILTRO_ID = BancoHelper.COLUNA_ID + " = ?";

    private final BancoHelper bancoHelper;

    /**
     * Recebe o contexto para acessar o banco.
     * @param context contexto do aplicativo
     */
    public FigurinhaDao(Context context) {
        bancoHelper = BancoHelper.getInstancia(context);
    }

    /**
     * Cadastra uma figurinha no banco.
     * @param figurinha figurinha que sera cadastrada
     * @return id gerado pelo banco
     * @throws BancoException se ocorrer erro ao cadastrar
     */
    public long inserir(Figurinha figurinha) throws BancoException {
        verificarDuplicada(figurinha, 0);
        try {
            long id = bancoHelper.getWritableDatabase().insertOrThrow(
                    BancoHelper.TABELA_FIGURINHAS, null, criarValores(figurinha));

            figurinha.setId(id);
            return id;
        } catch (SQLException e) {
            throw tratarErro("Nao foi possivel cadastrar a figurinha.", e);
        }
    }

    /**
     * Lista as figurinhas em ordem de codigo.
     * @return lista de figurinhas cadastradas
     * @throws BancoException se ocorrer erro na consulta
     */
    public List<Figurinha> listarTodas() throws BancoException {
        List<Figurinha> lista = new ArrayList<>();

        try (Cursor cursor = bancoHelper.getReadableDatabase().query(
                BancoHelper.TABELA_FIGURINHAS,
                null, null, null, null, null,
                BancoHelper.COLUNA_CODIGO + " COLLATE NOCASE")) {

            while (cursor.moveToNext()) {
                lista.add(montarFigurinha(cursor));
            }

            return lista;
        } catch (SQLException e) {
            throw tratarErro("Nao foi possivel carregar o album.", e);
        }
    }

    /**
     * Busca uma figurinha pelo id.
     * @param id id da figurinha
     * @return figurinha encontrada ou null
     * @throws BancoException se ocorrer erro na busca
     */
    public Figurinha buscarPorId(long id) throws BancoException {
        try (Cursor cursor = bancoHelper.getReadableDatabase().query(
                BancoHelper.TABELA_FIGURINHAS,
                null, FILTRO_ID, argumentosId(id),
                null, null, null)) {

            if (cursor.moveToFirst()) {
                return montarFigurinha(cursor);
            }

            return null;
        } catch (SQLException e) {
            throw tratarErro("Erro ao buscar figurinha.", e);
        }
    }

    /**
     * Atualiza os dados da figurinha.
     * @param figurinha figurinha com os novos dados
     * @throws BancoException se nao conseguir atualizar
     */
    public void atualizar(Figurinha figurinha) throws BancoException {
        verificarDuplicada(figurinha, figurinha.getId());
        int linhasAlteradas;

        try {
            linhasAlteradas = bancoHelper.getWritableDatabase().update(
                    BancoHelper.TABELA_FIGURINHAS,
                    criarValores(figurinha),
                    FILTRO_ID, argumentosId(figurinha.getId()));
        } catch (SQLException e) {
            throw tratarErro("Nao foi possivel atualizar a figurinha.", e);
        }

        if (linhasAlteradas == 0) {
            throw tratarErro("Figurinha nao encontrada.", null);
        }
    }

    /**
     * Exclui uma figurinha pelo id.
     * @param id id da figurinha que sera excluida
     * @throws BancoException se nao conseguir excluir
     */
    public void excluir(long id) throws BancoException {
        int linhasExcluidas;

        try {
            linhasExcluidas = bancoHelper.getWritableDatabase().delete(
                    BancoHelper.TABELA_FIGURINHAS,
                    FILTRO_ID, argumentosId(id));
        } catch (SQLException e) {
            throw tratarErro("Nao foi possivel excluir a figurinha.", e);
        }

        if (linhasExcluidas == 0) {
            throw tratarErro("Figurinha nao encontrada.", null);
        }
    }

    // Prepara os valores para salvar no banco
    private ContentValues criarValores(Figurinha figurinha) {
        ContentValues valores = new ContentValues();

        valores.put(BancoHelper.COLUNA_CODIGO, figurinha.getCodigo());
        valores.put(BancoHelper.COLUNA_NOME, figurinha.getNome());
        valores.put(BancoHelper.COLUNA_COLECAO, figurinha.getColecao());
        valores.put(BancoHelper.COLUNA_QUANTIDADE, figurinha.getQuantidade());

        return valores;
    }

    // Transforma os dados da consulta em uma figurinha
    private Figurinha montarFigurinha(Cursor cursor) {
        Figurinha f = new Figurinha();

        f.setId(cursor.getLong(cursor.getColumnIndexOrThrow(BancoHelper.COLUNA_ID)));
        f.setCodigo(cursor.getString(cursor.getColumnIndexOrThrow(BancoHelper.COLUNA_CODIGO)));
        f.setNome(cursor.getString(cursor.getColumnIndexOrThrow(BancoHelper.COLUNA_NOME)));
        f.setColecao(cursor.getString(cursor.getColumnIndexOrThrow(BancoHelper.COLUNA_COLECAO)));
        f.setQuantidade(cursor.getInt(cursor.getColumnIndexOrThrow(BancoHelper.COLUNA_QUANTIDADE)));

        return f;
    }

    private String[] argumentosId(long id) {
        return new String[]{String.valueOf(id)};
    }

    // Registra o erro no Logcat
    private BancoException tratarErro(String mensagem, Throwable causa) {
        Log.e(TAG, mensagem, causa);
        return new BancoException(mensagem, causa);
    }

    // Impede cadastrar a mesma figurinha duas vezes na mesma colecao
    private void verificarDuplicada(Figurinha figurinha, long idIgnorado)
            throws BancoException {

        String filtro = BancoHelper.COLUNA_CODIGO + " = ? COLLATE NOCASE AND "
                + BancoHelper.COLUNA_COLECAO + " = ? COLLATE NOCASE AND "
                + BancoHelper.COLUNA_ID + " <> ?";

        String[] argumentos = {
                figurinha.getCodigo().trim(),
                figurinha.getColecao().trim(),
                String.valueOf(idIgnorado)
        };

        try (Cursor cursor = bancoHelper.getReadableDatabase().query(
                BancoHelper.TABELA_FIGURINHAS,
                null, filtro, argumentos,
                null, null, null)) {

            if (cursor.moveToFirst()) {
                throw tratarErro(
                        "Esta figurinha ja existe nesta colecao. Altere a quantidade no album.",
                        null);
            }

        } catch (SQLException e) {
            throw tratarErro("Erro ao verificar figurinha duplicada.", e);
        }
    }
}