package biblioteca.app;

import biblioteca.modelo.Livro;
import biblioteca.modelo.LivroDigital;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static int maiorPrazo(List<Livro> itens) {
        int maior = 0;
        for (Livro item : itens) {
            int prazo = item.prazoEmprestimo();
            if (prazo > maior) {
                maior = prazo;
            }
        }
        return maior;
    }

    public static void main(String[] args) {
        Livro[] acervo = new Livro[3];
        acervo[0] = new Livro("Java Efetivo", "Joshua");
        acervo[1] = new Livro("Clean Code", "Robert");

        List<Livro> emprestaveis = new ArrayList<>();
        emprestaveis.add(acervo[0]);
        emprestaveis.add(acervo[1]);

        LivroDigital livroDigital = new LivroDigital("Java Digital", "Ana", 3.5);
        acervo[2] = livroDigital;
        emprestaveis.add(livroDigital);

        System.out.println("=== ACERVO ===");
        int quantidadeAcervo = 0;
        for (Livro livro : acervo) {
            if (livro != null) {
                System.out.println(livro.descricao());
                quantidadeAcervo++;
            }
        }

        System.out.println("\n=== PRAZOS ===");
        for (Livro item : emprestaveis) {
            System.out.println(item.descricao() + " -> Prazo: " + item.prazoEmprestimo() + " dias");
        }

        int maior = maiorPrazo(emprestaveis);

        System.out.println("\n=== ANOTAÇÕES ===");
        System.out.println("Descrição do novo objeto: " + livroDigital.descricao());
        System.out.println("Quantidade de itens do acervo: " + quantidadeAcervo);
        System.out.println("Maior prazo obtido: " + maior + " dias");
    }
}