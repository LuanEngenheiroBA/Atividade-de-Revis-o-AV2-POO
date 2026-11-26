package br.com.biblioteca.modelo;

public class Livro extends ItemAcervo implements Emprestavel {

    @Override
    public int prazoEmprestimo() {
        return 14;
    }
}