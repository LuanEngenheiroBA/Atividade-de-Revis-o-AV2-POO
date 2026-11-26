package biblioteca;

public abstract class ItemAcervo {
    private final String titulo;

    protected ItemAcervo(String titulo) {
        this.titulo = titulo;
    }

    public String getTitulo() {
        return titulo;
    }

    public abstract String descricao();
}