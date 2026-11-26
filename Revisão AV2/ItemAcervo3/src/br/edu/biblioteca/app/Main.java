package br.edu.biblioteca.app;

import br.edu.biblioteca.modelo.Emprestavel;
import br.edu.biblioteca.modelo.ItemAcervo;
import br.edu.biblioteca.modelo.KitLeitura;
import br.edu.biblioteca.modelo.Livro;
import br.edu.biblioteca.modelo.Revista;
import br.edu.biblioteca.servico.BibliotecaServico;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Livro livro = new Livro("L01", "Clean Code", "Robert C. Martin");
        Revista revista = new Revista("R01", "Ciência Hoje", 380);
        KitLeitura kit = new KitLeitura("K01", "Kit Alfabetização", 5);

        ItemAcervo[] acervo = { livro, revista, kit };
        List<Emprestavel> emprestaveis = new ArrayList<>();
        emprestaveis.add(livro);
        emprestaveis.add(revista);
        // emprestaveis.add(kit); // Não compila se KitLeitura não implementar Emprestavel

        BibliotecaServico servico = new BibliotecaServico();

        for (ItemAcervo item : acervo) {
            servico.imprimirDescricao(item);
        }

        for (Emprestavel item : emprestaveis) {
            servico.imprimirPrazo(item);
        }
    }
}