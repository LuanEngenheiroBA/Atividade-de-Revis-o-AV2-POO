import java.util.ArrayList;

public class TesteAcervo {
    public static void main(String[] args) {
        Livro livro = new Livro("Dom Casmurro");
        KitLeitura kit = new KitLeitura("Kit Clássicos");

        ArrayList<Emprestavel> emprestaveis = new ArrayList<>();
        emprestaveis.add(livro);
        emprestaveis.add(kit);

        for (Emprestavel item : emprestaveis) {
            System.out.println("Prazo: " + item.getPrazoDias() + " dias");
        }
    }
}