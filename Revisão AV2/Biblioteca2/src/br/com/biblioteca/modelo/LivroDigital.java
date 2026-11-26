package br.com.biblioteca.modelo;

public class LivroDigital {
    private final Livro livro;
    private final String formato;
    private final double tamanhoMb;

    public LivroDigital(Livro livro, String formato, double tamanhoMb) {
        this.livro = livro;
        this.formato = formato;
        this.tamanhoMb = tamanhoMb;
    }

    public Livro getLivro() {
        return livro;
    }

    public String descricaoCompleta() {
        return livro.descricao() + " [" + formato + ", " + tamanhoMb + " MB]";
    }
}