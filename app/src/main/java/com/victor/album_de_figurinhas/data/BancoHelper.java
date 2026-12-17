package com.victor.album_de_figurinhas.data;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/** Responsavel pela criacao do banco de dados. */
public class BancoHelper extends SQLiteOpenHelper {

    private static final String NOME_BANCO = "album_figurinhas.db";
    private static final int VERSAO_BANCO = 1;

    public static final String TABELA_FIGURINHAS = "figurinhas";
    public static final String COLUNA_ID = "id";
    public static final String COLUNA_CODIGO = "codigo";
    public static final String COLUNA_NOME = "nome";
    public static final String COLUNA_COLECAO = "colecao";
    public static final String COLUNA_QUANTIDADE = "quantidade";

    private static BancoHelper instancia;

    private BancoHelper(Context context) {
        super(context, NOME_BANCO, null, VERSAO_BANCO);
    }

    /** Retorna a instancia do banco. */
    public static synchronized BancoHelper getInstancia(Context context) {
        if (instancia == null) {
            instancia = new BancoHelper(context.getApplicationContext());
        }
        return instancia;
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABELA_FIGURINHAS + " ("
                + COLUNA_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COLUNA_CODIGO + " TEXT NOT NULL, "
                + COLUNA_NOME + " TEXT NOT NULL, "
                + COLUNA_COLECAO + " TEXT NOT NULL, "
                + COLUNA_QUANTIDADE + " INTEGER NOT NULL)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int versaoAntiga, int versaoNova) {
        // Recria a tabela quando mudar a versao do banco
        db.execSQL("DROP TABLE IF EXISTS " + TABELA_FIGURINHAS);
        onCreate(db);
    }
}