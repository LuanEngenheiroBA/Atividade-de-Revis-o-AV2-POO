package acervo;

public class Principal {
    public static void main(String[] args) {
        Revista revista = new Revista("Ciência Hoje", 342);

        System.out.println("Título: " + revista.getTitulo());
        System.out.println("Edição: " + revista.getEdicao());
    }
}