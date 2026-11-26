package acervo;

public abstract class ItemAcervo {
    protected String titulo;

    public ItemAcervo(String titulo) {
        this.titulo = titulo;
    }

    public String getTitulo() {
        return titulo;
    }

    public abstract String descricao();
}