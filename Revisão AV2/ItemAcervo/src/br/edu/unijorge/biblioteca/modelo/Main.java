package br.edu.unijorge.biblioteca.app;

import br.edu.unijorge.biblioteca.modelo.Livro;

public class Main {
    public static void main(String[] args) {
        // Substitua pelos dados da questão 6 quando tiver o enunciado em mãos
        Livro livro = new Livro("Título da Questão 6", "Autor da Questão 6");

        System.out.println(livro.descricao());
        System.out.println(livro.descricao("Destaque: "));
    }
}