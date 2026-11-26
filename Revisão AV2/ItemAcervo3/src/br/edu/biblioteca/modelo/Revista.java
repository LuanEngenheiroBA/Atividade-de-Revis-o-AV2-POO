package br.edu.biblioteca.modelo;

public class Revista extends ItemAcervo implements Emprestavel {
    private final int edicao;

    public Revista(String codigo, String titulo, int edicao) {
        super(codigo, titulo);
        this.edicao = edicao;
    }

    @Override
    public String descricao() {
        return "Revista [" + getCodigo() + "]: " + getTitulo() + " - Edição " + edicao;
    }

    @Override
    public int prazoEmprestimo() {
        return 7;
    }
}