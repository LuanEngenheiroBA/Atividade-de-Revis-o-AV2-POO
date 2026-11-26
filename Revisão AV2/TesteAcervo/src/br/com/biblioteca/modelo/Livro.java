public class Livro implements Emprestavel {
    private String titulo;

    public Livro(String titulo) {
        this.titulo = titulo;
    }

    @Override
    public int getPrazoDias() {
        return 14;
    }
}