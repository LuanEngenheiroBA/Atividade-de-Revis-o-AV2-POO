package app;

import biblioteca.itens.Livro;

public class Main {
    public static void main(String[] args) {
        Livro livro = new Livro("Clean Code", "Robert C. Martin", "Estante B-12");

        System.out.println("Título: " + livro.getTitulo());
        System.out.println("Autor: " + livro.getAutor());
        System.out.println("Localização: " + livro.getLocalizacao());
        System.out.println("Disponível: " + livro.disponivel);
    }
}