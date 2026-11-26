package br.com.biblioteca.modelo;

public class KitLeitura implements Emprestavel {

    @Override
    public int prazoEmprestimo() {
        return 7;
    }
}