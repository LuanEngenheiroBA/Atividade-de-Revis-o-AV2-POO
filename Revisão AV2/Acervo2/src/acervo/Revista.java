package acervo;

public class Revista extends ItemAcervo {
    private int edicao;

    public Revista(String titulo, int edicao) {
        super(titulo);
        this.edicao = edicao;
    }

    @Override
    public String descricao() {
        return "Revista: \"" + getTitulo() + "\" - Edição: " + edicao + " [Consulta local]";
    }
}