package com.victor.album_de_figurinhas.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.victor.album_de_figurinhas.R;
import com.victor.album_de_figurinhas.model.Figurinha;
import com.victor.album_de_figurinhas.regras.RegrasAlbum;

import java.util.ArrayList;
import java.util.List;

public class FigurinhaAdapter extends RecyclerView.Adapter<FigurinhaAdapter.FigurinhaViewHolder> {

    public interface AoInteragirComFigurinha {
        void aoClicar(Figurinha figurinha);
        void aoRegistrarTirada(Figurinha figurinha);
        void aoRegistrarTroca(Figurinha figurinha);
    }

    private final List<Figurinha> figurinhas = new ArrayList<>();
    private final AoInteragirComFigurinha ouvinte;
    private final RegrasAlbum regras = new RegrasAlbum();

    public FigurinhaAdapter(AoInteragirComFigurinha ouvinte) {
        this.ouvinte = ouvinte;
    }

    // Atualiza os dados que aparecem na lista
    public void atualizarLista(List<Figurinha> novaLista) {
        figurinhas.clear();
        figurinhas.addAll(novaLista);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public FigurinhaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View item = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_figurinha, parent, false);

        return new FigurinhaViewHolder(item);
    }

    @Override
    public void onBindViewHolder(@NonNull FigurinhaViewHolder holder, int position) {
        holder.mostrar(figurinhas.get(position));
    }

    @Override
    public int getItemCount() {
        return figurinhas.size();
    }

    class FigurinhaViewHolder extends RecyclerView.ViewHolder {

        private final TextView codigo;
        private final TextView nome;
        private final TextView colecao;
        private final TextView quantidade;
        private final TextView seloRepetida;
        private final TextView seloFalta;
        private final Button botaoTrocar;
        private final Button botaoMaisUma;

        FigurinhaViewHolder(View item) {
            super(item);

            codigo = item.findViewById(R.id.texto_codigo);
            nome = item.findViewById(R.id.texto_nome);
            colecao = item.findViewById(R.id.texto_colecao);
            quantidade = item.findViewById(R.id.texto_quantidade);
            seloRepetida = item.findViewById(R.id.selo_repetida);
            seloFalta = item.findViewById(R.id.selo_falta);
            botaoTrocar = item.findViewById(R.id.botao_trocar);
            botaoMaisUma = item.findViewById(R.id.botao_mais_uma);
        }

        // Mostra os dados de cada figurinha no card
        void mostrar(Figurinha figurinha) {
            codigo.setText(figurinha.getCodigo());
            nome.setText(figurinha.getNome());
            colecao.setText(figurinha.getColecao());

            quantidade.setText(itemView.getContext().getString(
                    R.string.item_quantidade, figurinha.getQuantidade()));

            boolean repetida = regras.estaRepetida(figurinha);

            seloRepetida.setVisibility(repetida ? View.VISIBLE : View.GONE);

            if (repetida) {
                seloRepetida.setText(itemView.getContext().getString(
                        R.string.selo_repetida, regras.repetidasParaTroca(figurinha)));
            }

            seloFalta.setVisibility(
                    regras.estaFaltando(figurinha) ? View.VISIBLE : View.GONE);

            botaoTrocar.setEnabled(repetida);

            itemView.setOnClickListener(v -> ouvinte.aoClicar(figurinha));
            botaoMaisUma.setOnClickListener(v -> ouvinte.aoRegistrarTirada(figurinha));
            botaoTrocar.setOnClickListener(v -> ouvinte.aoRegistrarTroca(figurinha));
        }
    }
}