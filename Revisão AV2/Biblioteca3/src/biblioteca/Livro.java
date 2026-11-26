package biblioteca;

public class Livro extends ItemAcervo {
    private final String autor;

    public Livro(String titulo, String autor) {
        super(titulo);
        this.autor = autor;
    }

    @Override
    public String descricao() {
        return "Livro: " + getTitulo() + " - Autor: " + autor;
    }
}