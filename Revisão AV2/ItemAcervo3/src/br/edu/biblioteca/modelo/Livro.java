package br.edu.biblioteca.modelo;

public class Livro extends ItemAcervo implements Emprestavel {
    private final String autor;

    public Livro(String codigo, String titulo, String autor) {
        super(codigo, titulo);
        this.autor = autor;
    }

    @Override
    public String descricao() {
        return "Livro [" + getCodigo() + "]: " + getTitulo() + " - Autor: " + autor;
    }

    @Override
    public int prazoEmprestimo() {
        return 14;
    }
}