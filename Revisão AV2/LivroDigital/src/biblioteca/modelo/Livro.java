package biblioteca.modelo;

public class Livro {
    private String titulo;
    private String autor;

    public Livro(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public String descricao() {
        return titulo + " - " + autor;
    }

    public int prazoEmprestimo() {
        return 7;
    }
}