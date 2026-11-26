package br.com.biblioteca;

import br.com.biblioteca.modelo.Livro;
import br.com.biblioteca.modelo.LivroDigital;
import br.com.biblioteca.servico.Catalogo;

public class Main {
    public static void main(String[] args) {
        Livro livro = new Livro("Dom Casmurro", "Machado de Assis");
        LivroDigital ebook = new LivroDigital(livro, "EPUB", 1.8);

        Catalogo catalogo = new Catalogo();
        catalogo.exibirLivroFisico(livro);
        catalogo.exibirLivroDigital(ebook);
    }
}