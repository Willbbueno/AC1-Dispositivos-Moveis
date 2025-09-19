package com.example.exerciciosaula03;

public class Livro {

    private String autor;
    private String titulo;
    private String descricao;

    public Livro(String autor, String titulo, String descricao) {
        this.autor = autor;
        this.titulo = titulo;
        this.descricao = descricao;
    }

    public String getAutor() {
        return autor;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescricao() {
        return descricao;
    }
}
