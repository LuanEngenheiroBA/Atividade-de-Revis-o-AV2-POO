package acervo;

import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private List<ItemAcervo> itens = new ArrayList<>();

    public void adicionarItem(ItemAcervo item) {
        if (item != null) {
            itens.add(item);
        }
    }

    public ItemAcervo buscarPorTitulo(String titulo) {
        for (ItemAcervo item : itens) {
            if (item.getTitulo().equalsIgnoreCase(titulo)) {
                return item;
            }
        }
        return null;
    }

    public void listarItens() {
        for (ItemAcervo item : itens) {
            System.out.println(item.descricao());
        }
    }

    public boolean emprestarItem(String titulo) {
        ItemAcervo item = buscarPorTitulo(titulo);
        if (item instanceof Emprestavel emprestavel) {
            return emprestavel.emprestar();
        }
        return false;
    }

    public boolean devolverItem(String titulo) {
        ItemAcervo item = buscarPorTitulo(titulo);
        if (item instanceof Emprestavel emprestavel) {
            emprestavel.devolver();
            return true;
        }
        return false;
    }
}