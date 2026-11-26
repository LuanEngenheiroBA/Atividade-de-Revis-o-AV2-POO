package br.edu.publicacoes;

public class Main {
    public static void main(String[] args) {
        Livro livro = new Livro("Java", "Ana");
        Revista revista = new Revista("Tecnologia", 12);

        System.out.println(livro.descricao());
        System.out.println(revista.descricao());
    }
}