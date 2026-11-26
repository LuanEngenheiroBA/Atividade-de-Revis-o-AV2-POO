public class KitLeitura implements Emprestavel {
    private String nome;

    public KitLeitura(String nome) {
        this.nome = nome;
    }

    @Override
    public int getPrazoDias() {
        return 7;
    }
}