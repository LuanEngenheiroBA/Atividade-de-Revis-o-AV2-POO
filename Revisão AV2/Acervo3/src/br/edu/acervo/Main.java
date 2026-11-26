package br.edu.acervo;

public class Main {
    public static void main(String[] args) {
        // Reutilizando as variáveis 'livro' e 'revista' criadas na questão 6
        Livro livro = new Livro("Clean Code", 2008, "Robert C. Martin");
        Revista revista = new Revista("Ciência Hoje", 2024, 412);

        // Cria o array de 3 posições (todas iniciam com null; 0 instâncias criadas aqui)
        ItemAcervo[] acervo = new ItemAcervo[3];

        // Armazena os dois objetos nas primeiras posições; acervo[2] permanece null
        acervo[0] = livro;
        acervo[1] = revista;

        int quantidadeCadastrada = 0;

        // Único laço: percorre o array, ignora posições vazias, imprime descricao() e conta
        for (int i = 0; i < acervo.length; i++) {
            ItemAcervo item = acervo[i];
            if (item != null) {
                System.out.println(item.descricao());
                quantidadeCadastrada++;
            }
        }

        System.out.println("Total de itens cadastrados no acervo: " + quantidadeCadastrada);
    }
}