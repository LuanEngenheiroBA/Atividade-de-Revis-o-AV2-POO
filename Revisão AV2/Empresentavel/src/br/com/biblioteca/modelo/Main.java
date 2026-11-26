package br.com.biblioteca.modelo;

public class Main {

    public static void main(String[] args) {
        Livro livro = new Livro();
        Emprestavel itemEmprestavel = livro;

        System.out.println("Prazo de empréstimo (via Livro): " + livro.prazoEmprestimo() + " dias");
        System.out.println("Prazo de empréstimo (via Emprestavel): " + itemEmprestavel.prazoEmprestimo() + " dias");
    }
}