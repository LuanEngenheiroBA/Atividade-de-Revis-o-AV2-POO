// src/modelo/Revista.java
package modelo;

public class Revista extends ItemAcervo {
    private int edicao;

    public Revista(String titulo, int edicao) {
        super(titulo);
        this.edicao = edicao;
    }

    @Override
    public String descricao() {
        return super.descricao() + " (Edição nº " + edicao + ")";
    }
}
