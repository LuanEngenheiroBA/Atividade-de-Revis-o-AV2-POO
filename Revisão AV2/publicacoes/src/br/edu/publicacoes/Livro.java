package br.edu.publicacoes;

public class Livro extends Publicacao {
    private final String autor;

    public Livro(String titulo, String autor) {
        super(titulo);
        this.autor = autor;
    }

    public String getAutor() {
        return autor;
    }

    @Override
    public String descricao() {
        return "Livro - " + getTitulo() + " / " + getAutor();
    }
}