// src/modelo/Livro.java
package modelo;

public class Livro extends ItemAcervo implements Emprestavel {
    private String autor;

    public Livro(String titulo, String autor) {
        super(titulo);
        this.autor = autor;
    }

    @Override
    public boolean isDisponivel() {
        return getStatus() == StatusItem.DISPONIVEL;
    }

    @Override
    public void emprestar() {
        if (!isDisponivel()) {
            throw new IllegalStateException("Livro já está emprestado: " + getTitulo());
        }
        setStatus(StatusItem.EMPRESTADO);
    }

    @Override
    public void devolver() {
        setStatus(StatusItem.DISPONIVEL);
    }

    @Override
    public String descricao() {
        return super.descricao() + " - Autor: " + autor;
    }
}
