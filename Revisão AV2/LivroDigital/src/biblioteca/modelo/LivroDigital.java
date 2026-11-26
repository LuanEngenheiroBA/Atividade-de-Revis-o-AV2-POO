package biblioteca.modelo;

public class LivroDigital extends Livro {
    private double tamanhoMb;

    public LivroDigital(String titulo, String autor, double tamanhoMb) {
        super(titulo, autor);
        this.tamanhoMb = tamanhoMb;
    }

    public double getTamanhoMb() {
        return tamanhoMb;
    }

    @Override
    public String descricao() {
        return super.descricao() + " | Digital (" + tamanhoMb + " MB)";
    }

    @Override
    public int prazoEmprestimo() {
        return 21;
    }
}