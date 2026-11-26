package br.edu.unijorge.biblioteca.modelo;

public class Livro extends ItemAcervo {
    private String autor;

    public Livro(String titulo, String autor) {
        super(titulo);
        this.autor = autor;
    }

    public String getAutor() {
        return autor;
    }

    // Sobrescrita do método abstrato de ItemAcervo
    @Override
    public String descricao() {
        return "Título: " + getTitulo() + " | Autor: " + autor;
    }

    // Sobrecarga adicionada: concatena o prefixo ao retorno de descricao()
    public String descricao(String prefixo) {
        return prefixo + this.descricao();
    }
}