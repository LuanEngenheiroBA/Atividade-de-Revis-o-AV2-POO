// Arquivo: src/servico/Acervo.java
package servico;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import modelo.Emprestavel;
import modelo.ItemAcervo;

public class Acervo {
    private final List<ItemAcervo> itens = new ArrayList<>();

    public void adicionarItem(ItemAcervo item) {
        if (item != null) {
            itens.add(item);
        }
    }

    public List<ItemAcervo> buscarPorTitulo(String titulo) {
        List<ItemAcervo> encontrados = new ArrayList<>();
        if (titulo == null) {
            return encontrados;
        }
        for (ItemAcervo item : itens) {
            if (item.getTitulo().equalsIgnoreCase(titulo)) {
                encontrados.add(item);
            }
        }
        return encontrados;
    }

    public <T extends ItemAcervo> List<T> filtrarPorTipo(Class<T> tipo) {
        List<T> filtrados = new ArrayList<>();
        if (tipo == null) {
            return filtrados;
        }
        for (ItemAcervo item : itens) {
            if (tipo.isInstance(item)) {
                filtrados.add(tipo.cast(item));
            }
        }
        return filtrados;
    }

    public void emprestarItem(String titulo) {
        ItemAcervo item = localizarUnicoPorTitulo(titulo);
        if (item instanceof Emprestavel emprestavel) {
            emprestavel.emprestar();
            return;
        }
        throw new UnsupportedOperationException("Este item não pode ser emprestado: " + titulo);
    }

    public void devolverItem(String titulo) {
        ItemAcervo item = localizarUnicoPorTitulo(titulo);
        if (item instanceof Emprestavel emprestavel) {
            emprestavel.devolver();
            return;
        }
        throw new UnsupportedOperationException("Este item não pode ser devolvido: " + titulo);
    }

    public List<String> listarDescricoes() {
        List<String> descricoes = new ArrayList<>();
        for (ItemAcervo item : itens) {
            descricoes.add(item.descricao());
        }
        return descricoes;
    }

    public List<ItemAcervo> getItens() {
        return Collections.unmodifiableList(itens);
    }

    private ItemAcervo localizarUnicoPorTitulo(String titulo) {
        List<ItemAcervo> encontrados = buscarPorTitulo(titulo);
        if (encontrados.isEmpty()) {
            throw new IllegalArgumentException("Item não encontrado: " + titulo);
        }
        return encontrados.get(0);
    }
}