package biblioteca;

public class Main {
    public static void main(String[] args) {
        ItemAcervo a = new Livro("Java", "Ana");
        ItemAcervo b = new Revista("Tecnologia", 12);

        // Verificação segura aplicada a 'a'
        if (a instanceof Livro livro) {
            System.out.println(livro.getAutor()); // Imprime: Ana
        } else {
            System.out.println("A referência 'a' não é um Livro.");
        }

        // Verificação segura aplicada a 'b' (reescrita segura da linha C)
        if (b instanceof Livro livro) {
            System.out.println(livro.getAutor());
        } else {
            System.out.println("A referência 'b' não é um Livro."); // Executa este ramo sem ClassCastException
        }
    }
}