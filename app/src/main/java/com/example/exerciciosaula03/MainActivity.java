package com.example.exerciciosaula03;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.List;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText nomeDoAutor;
    private EditText nomeDoTitulo;
    private EditText descricao;
    private List<Livro> listaDeLivros = new ArrayList<>();

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(    Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Vincula as variáveis Java aos componentes XML
        nomeDoAutor = findViewById(R.id.nomeDoAutor);
        nomeDoTitulo = findViewById(R.id.nomeDoTitulo);
        descricao = findViewById(R.id.descricao);
        Button buttaoSalvar = findViewById(R.id.buttonSalvar);

        // Mova a inicialização e o listener do botão "Ver Livros" para fora do outro listener
        Button botaoVerLivros = findViewById(R.id.botaoVerLivros);

        // Listener do botão de SALVAR (lógica de cadastro)
        buttaoSalvar.setOnClickListener(v -> {
            // Pegando valores dos campos
            String autorDigitado = nomeDoAutor.getText().toString();
            String tituloDigitado = nomeDoTitulo.getText().toString();
            String descricaoDigitada = descricao.getText().toString();

            // Validação
            if (autorDigitado.isEmpty() || tituloDigitado.isEmpty() || descricaoDigitada.isEmpty()) {
                Toast.makeText(this, "Por favor, preencha todos os campos.", Toast.LENGTH_SHORT).show();
            } else {
                // Criando objeto
                Livro novoLivro = new Livro(autorDigitado, tituloDigitado, descricaoDigitada);

                listaDeLivros.add(novoLivro);

                // Mensagem de sucesso
                Toast.makeText(this, "Livro '" + tituloDigitado + "' salvo com sucesso!", Toast.LENGTH_SHORT).show();

                // Limpa os campos para um novo cadastro
                nomeDoAutor.setText("");
                nomeDoTitulo.setText("");
                descricao.setText("");
            }
        });

        // Listener do botão para ver os livros
        // Esta lógica deve ser independente da lógica do botão de salvar
        botaoVerLivros.setOnClickListener(f -> {
            Intent intent = new Intent(MainActivity.this, TelaDosLivros.class);
            // Colocando a lista de livros no Intent
            intent.putExtra("listaDeLivros", (ArrayList<Livro>) listaDeLivros);
            startActivity(intent);
        });
    }
}