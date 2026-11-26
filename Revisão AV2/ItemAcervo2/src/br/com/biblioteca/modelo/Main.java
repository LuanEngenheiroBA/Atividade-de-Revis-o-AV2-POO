package br.com.biblioteca.modelo;

public class Main {

    public static void main(String[] args) {
        Livro livro = new Livro();
        livro.setTitulo("Clean Code");

        Emprestavel kit = new KitLeitura();

        System.out.println("Livro: " + livro.getTitulo() + " -> " + livro.prazoEmprestimo() + " dias");
        System.out.println("Kit de Leitura -> " + kit.prazoEmprestimo() + " dias");
    }
}