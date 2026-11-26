package br.edu.publicacoes;

public class Revista extends Publicacao {
    private final int edicao;

    public Revista(String titulo, int edicao) {
        super(titulo);
        this.edicao = edicao;
    }

    public int getEdicao() {
        return edicao;
    }

    @Override
    public String descricao() {
        return "Revista - " + getTitulo() + " (edicao " + getEdicao() + ")";
    }
}