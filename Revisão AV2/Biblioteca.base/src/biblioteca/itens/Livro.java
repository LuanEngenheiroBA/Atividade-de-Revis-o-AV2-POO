package biblioteca.itens;

import biblioteca.base.ItemAcervo;

public class Livro extends ItemAcervo {
    private String autor;

    public Livro(String titulo, String autor, String localizacao) {
        super(titulo);
        this.autor = autor;
        this.localizacao = localizacao;
    }

    public String getAutor() {
        return autor;
    }

    public String getLocalizacao() {
        return localizacao;
    }
}