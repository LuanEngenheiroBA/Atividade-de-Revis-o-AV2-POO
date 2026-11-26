package br.edu.acervo;

public class Livro extends ItemAcervo {
    private final String autor;

    public Livro(String titulo, int anoPublicacao, String autor) {
        super(titulo, anoPublicacao);
        this.autor = autor;
    }

    @Override
    public String descricao() {
        return "Livro: \"" + getTitulo() + "\" (" + getAnoPublicacao() + ") - Autor: " + autor;
    }
}