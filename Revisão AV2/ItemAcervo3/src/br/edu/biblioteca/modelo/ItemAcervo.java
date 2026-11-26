package br.edu.biblioteca.modelo;

public abstract class ItemAcervo {
    private final String codigo;
    private final String titulo;

    protected ItemAcervo(String codigo, String titulo) {
        this.codigo = codigo;
        this.titulo = titulo;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public abstract String descricao();
}