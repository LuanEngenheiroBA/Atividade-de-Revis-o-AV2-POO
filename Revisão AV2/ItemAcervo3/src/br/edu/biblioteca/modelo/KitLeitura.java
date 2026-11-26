package br.edu.biblioteca.modelo;

public class KitLeitura extends ItemAcervo {
    private final int quantidadeItens;

    public KitLeitura(String codigo, String titulo, int quantidadeItens) {
        super(codigo, titulo);
        this.quantidadeItens = quantidadeItens;
    }

    @Override
    public String descricao() {
        return "Kit de Leitura [" + getCodigo() + "]: " + getTitulo()
                + " (" + quantidadeItens + " itens - uso interno)";
    }
}