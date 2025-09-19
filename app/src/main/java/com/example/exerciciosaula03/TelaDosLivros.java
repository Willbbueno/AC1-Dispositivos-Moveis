package com.example.exerciciosaula03;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class TelaDosLivros extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tela_dos_livros);

        // Pega a referência do contêiner do XML
        LinearLayout containerLivros = findViewById(R.id.containerLivrosExibir);

        // Recupera a lista de livros do Intent
        Intent intent = getIntent();

        @SuppressWarnings("unchecked")
        List<Livro> listaDeLivros = (List<Livro>) intent.getSerializableExtra("listaDeLivros");

        // Lógica para exibir a lista
        if (listaDeLivros != null && !listaDeLivros.isEmpty()) {
            for (Livro livro : listaDeLivros) {
                TextView textViewLivro = new TextView(this);
                String textoLivro = "Título: " + livro.getTitulo() + "\nAutor: " + livro.getAutor() + "\nDescrição: " + livro.getDescricao();
                textViewLivro.setText(textoLivro);
                textViewLivro.setTextSize(16);
                textViewLivro.setPadding(0, 10, 0, 10);
                containerLivros.addView(textViewLivro);
            }
        } else {
            // Se a lista estiver vazia ou nula, exibe uma mensagem
            TextView textViewVazio = new TextView(this);
            textViewVazio.setText("Nenhum livro cadastrado.");
            containerLivros.addView(textViewVazio);
        }
    }
}