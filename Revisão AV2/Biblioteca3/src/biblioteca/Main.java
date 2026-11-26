package biblioteca;

public class Main {
    public static void main(String[] args) {
        ItemAcervo item = new Livro("Java", "Ana");
        System.out.println(item.descricao());

        item = new Revista("Tecnologia", 12);
        System.out.println(item.descricao());
    }
}