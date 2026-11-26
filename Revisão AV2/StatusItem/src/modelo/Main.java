// src/principal/Main.java
package principal;

import modelo.Livro;
import modelo.Revista;
import servico.Acervo;

public class Main {
    public static void main(String[] args) {
        Acervo acervo = new Acervo();

        acervo.adicionarItem(new Livro("Dom Casmurro", "Machado de Assis"));
        acervo.adicionarItem(new Livro("1984", "George Orwell"));
        acervo.adicionarItem(new Revista("Ciência Hoje", 380));

        acervo.emprestarItem("1984");
        acervo.listarDescricoes().forEach(System.out::println);
    }
}