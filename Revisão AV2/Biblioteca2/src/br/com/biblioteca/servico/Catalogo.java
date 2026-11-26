package br.com.biblioteca.servico;

import br.com.biblioteca.modelo.Livro;
import br.com.biblioteca.modelo.LivroDigital;

public class Catalogo {
    public void exibirLivroFisico(Livro livro) {
        System.out.println("Físico: " + livro.descricao());
    }

    public void exibirLivroDigital(LivroDigital ebook) {
        System.out.println("Digital: " + ebook.descricaoCompleta());
    }
}