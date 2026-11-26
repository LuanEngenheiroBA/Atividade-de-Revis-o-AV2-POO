package biblioteca;

public class Revista extends ItemAcervo {
    private final int edicao;

    public Revista(String titulo, int edicao) {
        super(titulo);
        this.edicao = edicao;
    }

    @Override
    public String descricao() {
        return "Revista: " + getTitulo() + " - Edicao: " + edicao;
    }
}