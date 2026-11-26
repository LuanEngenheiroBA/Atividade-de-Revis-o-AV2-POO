package acervo;

public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();

        // Instanciação direta de ItemAcervo removida; apenas subclasses concretas
        ItemAcervo b = new Livro("Java", "Ana");
        biblioteca.adicionarItem(b);
        biblioteca.adicionarItem(new Livro("POO na Prática", "Carlos"));
        biblioteca.adicionarItem(new Revista("Ciência Hoje", 342));

        biblioteca.listarItens();

        System.out.println("Emprestando 'Java': " + biblioteca.emprestarItem("Java"));
        System.out.println("Emprestando 'Java' novamente: " + biblioteca.emprestarItem("Java"));
        System.out.println("Emprestando 'Ciência Hoje': " + biblioteca.emprestarItem("Ciência Hoje"));

        biblioteca.listarItens();

        biblioteca.devolverItem("Java");
        biblioteca.listarItens();
    }
}