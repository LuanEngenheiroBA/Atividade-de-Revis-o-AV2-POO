package biblioteca.base;

public class ItemAcervo {
    private String titulo;
    protected String localizacao;
    public boolean disponivel;

    public ItemAcervo(String titulo) {
        this.titulo = titulo;
        this.disponivel = true;
    }

    public String getTitulo() {
        return titulo;
    }
}