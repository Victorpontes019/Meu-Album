package com.victor.album_de_figurinhas.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.victor.album_de_figurinhas.R;
import com.victor.album_de_figurinhas.data.BancoException;
import com.victor.album_de_figurinhas.data.FigurinhaDao;
import com.victor.album_de_figurinhas.model.Figurinha;
import com.victor.album_de_figurinhas.regras.RegrasAlbum;
import com.victor.album_de_figurinhas.regras.ResumoAlbum;
import com.victor.album_de_figurinhas.validacao.DadosInvalidosException;

import java.util.List;

public class MainActivity extends AppCompatActivity
        implements FigurinhaAdapter.AoInteragirComFigurinha {

    private FigurinhaDao dao;
    private FigurinhaAdapter adapter;
    private final RegrasAlbum regras = new RegrasAlbum();

    private TextView textoResumo;
    private TextView textoListaVazia;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        MaterialToolbar barra = findViewById(R.id.barra_superior);
        setSupportActionBar(barra);

        dao = new FigurinhaDao(this);

        textoResumo = findViewById(R.id.texto_resumo);
        textoListaVazia = findViewById(R.id.texto_lista_vazia);

        RecyclerView lista = findViewById(R.id.lista_figurinhas);
        lista.setLayoutManager(new LinearLayoutManager(this));

        adapter = new FigurinhaAdapter(this);
        lista.setAdapter(adapter);

        FloatingActionButton botaoNova = findViewById(R.id.botao_nova);
        botaoNova.setOnClickListener(v -> abrirFormulario(FormularioActivity.SEM_ID));
    }

    // Atualiza a lista quando voltar do formulario
    @Override
    protected void onResume() {
        super.onResume();
        carregarLista();
    }

    private void carregarLista() {
        try {
            List<Figurinha> figurinhas = dao.listarTodas();

            adapter.atualizarLista(figurinhas);
            mostrarResumo(regras.calcularResumo(figurinhas));

            textoListaVazia.setVisibility(
                    figurinhas.isEmpty() ? View.VISIBLE : View.GONE);

        } catch (BancoException e) {
            mostrarMensagem(e.getMessage());
        }
    }

    private void mostrarResumo(ResumoAlbum resumo) {
        textoResumo.setText(getString(
                R.string.resumo_album,
                resumo.getColadas(),
                resumo.getFaltando(),
                resumo.getRepetidasParaTroca()));
    }

    @Override
    public void aoClicar(Figurinha figurinha) {
        abrirFormulario(figurinha.getId());
    }

    @Override
    public void aoRegistrarTirada(Figurinha figurinha) {
        try {
            regras.registrarTirada(figurinha);
            dao.atualizar(figurinha);
        } catch (DadosInvalidosException | BancoException e) {
            mostrarMensagem(e.getMessage());
        }

        carregarLista();
    }

    @Override
    public void aoRegistrarTroca(Figurinha figurinha) {
        try {
            regras.registrarTroca(figurinha);
            dao.atualizar(figurinha);

            mostrarMensagem(getString(
                    R.string.msg_troca_registrada, figurinha.getCodigo()));

        } catch (DadosInvalidosException | BancoException e) {
            mostrarMensagem(e.getMessage());
        }

        carregarLista();
    }

    // Abre o formulario usando Intent explicita
    private void abrirFormulario(long id) {
        Intent intent = new Intent(this, FormularioActivity.class);
        intent.putExtra(FormularioActivity.EXTRA_ID_FIGURINHA, id);
        startActivity(intent);
    }

    private void mostrarMensagem(String mensagem) {
        Toast.makeText(this, mensagem, Toast.LENGTH_LONG).show();
    }
}