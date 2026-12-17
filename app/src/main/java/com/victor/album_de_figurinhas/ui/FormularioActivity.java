package com.victor.album_de_figurinhas.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;
import com.victor.album_de_figurinhas.R;
import com.victor.album_de_figurinhas.data.BancoException;
import com.victor.album_de_figurinhas.data.FigurinhaDao;
import com.victor.album_de_figurinhas.model.Figurinha;
import com.victor.album_de_figurinhas.validacao.DadosInvalidosException;
import com.victor.album_de_figurinhas.validacao.FigurinhaValidator;

public class FormularioActivity extends AppCompatActivity {

    public static final String EXTRA_ID_FIGURINHA = "extra_id_figurinha";
    public static final long SEM_ID = -1;

    private FigurinhaDao dao;
    private final FigurinhaValidator validator = new FigurinhaValidator();

    private EditText campoCodigo;
    private EditText campoNome;
    private EditText campoColecao;
    private EditText campoQuantidade;

    private long idFigurinha;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_formulario);

        MaterialToolbar barra = findViewById(R.id.barra_superior);
        setSupportActionBar(barra);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        dao = new FigurinhaDao(this);

        campoCodigo = findViewById(R.id.campo_codigo);
        campoNome = findViewById(R.id.campo_nome);
        campoColecao = findViewById(R.id.campo_colecao);
        campoQuantidade = findViewById(R.id.campo_quantidade);

        Button botaoSalvar = findViewById(R.id.botao_salvar);
        Button botaoExcluir = findViewById(R.id.botao_excluir);

        idFigurinha = getIntent().getLongExtra(EXTRA_ID_FIGURINHA, SEM_ID);

        setTitle(estaEditando() ? R.string.titulo_editar : R.string.titulo_nova);
        botaoExcluir.setVisibility(estaEditando() ? View.VISIBLE : View.GONE);

        botaoSalvar.setOnClickListener(v -> salvar());
        botaoExcluir.setOnClickListener(v -> confirmarExclusao());

        if (estaEditando() && savedInstanceState == null) {
            carregarFigurinha();
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }

    private boolean estaEditando() {
        return idFigurinha != SEM_ID;
    }

    // Busca os dados da figurinha que vai ser editada
    private void carregarFigurinha() {
        try {
            Figurinha f = dao.buscarPorId(idFigurinha);

            if (f == null) {
                mostrarMensagem(getString(R.string.erro_figurinha_nao_encontrada));
                finish();
                return;
            }

            preencherCampos(f);

        } catch (BancoException e) {
            mostrarMensagem(e.getMessage());
            finish();
        }
    }

    private void preencherCampos(Figurinha f) {
        campoCodigo.setText(f.getCodigo());
        campoNome.setText(f.getNome());
        campoColecao.setText(f.getColecao());
        campoQuantidade.setText(String.valueOf(f.getQuantidade()));
    }

    // Valida antes de cadastrar ou atualizar
    private void salvar() {
        try {
            Figurinha f = lerCampos();
            validator.validar(f);

            if (estaEditando()) {
                f.setId(idFigurinha);
                dao.atualizar(f);
            } else {
                dao.inserir(f);
            }

            mostrarMensagem(getString(R.string.msg_salva));
            finish();

        } catch (DadosInvalidosException | BancoException e) {
            mostrarMensagem(e.getMessage());
        }
    }

    private Figurinha lerCampos() throws DadosInvalidosException {
        int quantidade = validator.converterNumero(
                textoDe(campoQuantidade),
                getString(R.string.campo_quantidade));

        return new Figurinha(
                textoDe(campoCodigo),
                textoDe(campoNome),
                textoDe(campoColecao),
                quantidade);
    }

    private String textoDe(EditText campo) {
        return campo.getText().toString().trim();
    }

    // Pergunta antes de excluir do banco
    private void confirmarExclusao() {
        new AlertDialog.Builder(this)
                .setTitle(R.string.titulo_confirmar_exclusao)
                .setMessage(getString(
                        R.string.msg_confirmar_exclusao, textoDe(campoCodigo)))
                .setPositiveButton(R.string.botao_excluir, (dialogo, botao) -> excluir())
                .setNegativeButton(R.string.botao_cancelar, null)
                .show();
    }

    private void excluir() {
        try {
            dao.excluir(idFigurinha);
            mostrarMensagem(getString(R.string.msg_excluida));
            finish();
        } catch (BancoException e) {
            mostrarMensagem(e.getMessage());
        }
    }

    private void mostrarMensagem(String mensagem) {
        Toast.makeText(this, mensagem, Toast.LENGTH_LONG).show();
    }
}