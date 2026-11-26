package br.edu.acervo;

public abstract class ItemAcervo {
    private final String titulo;
    private final int anoPublicacao;

    public ItemAcervo(String titulo, int anoPublicacao) {
        this.titulo = titulo;
        this.anoPublicacao = anoPublicacao;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getAnoPublicacao() {
        return anoPublicacao;
    }

    public abstract String descricao();
}