package br.edu.biblioteca.servico;

import br.edu.biblioteca.modelo.Emprestavel;
import br.edu.biblioteca.modelo.ItemAcervo;

public class BibliotecaServico {

    public void imprimirDescricao(ItemAcervo item) {
        System.out.println(item.descricao());
    }

    public void imprimirPrazo(Emprestavel emprestavel) {
        System.out.println("Prazo de empréstimo: " + emprestavel.prazoEmprestimo() + " dias");
    }
}