package br.edu.acervo;

public class Revista extends ItemAcervo {
    private final int edicao;

    public Revista(String titulo, int anoPublicacao, int edicao) {
        super(titulo, anoPublicacao);
        this.edicao = edicao;
    }

    @Override
    public String descricao() {
        return "Revista: \"" + getTitulo() + "\" (" + getAnoPublicacao() + ") - Edição nº " + edicao;
    }
}