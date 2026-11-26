package br.edu.publicacoes;

public class Publicacao {
    private final String titulo;

    public Publicacao(String titulo) {
        this.titulo = titulo;
    }

    public String getTitulo() {
        return titulo;
    }

    public String descricao() {
        return "Publicacao - " + getTitulo();
    }
}