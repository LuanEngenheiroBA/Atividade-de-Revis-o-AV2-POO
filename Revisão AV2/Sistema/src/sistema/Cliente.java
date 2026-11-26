package sistema;

public class Cliente extends Usuario implements Autenticavel {
    private String senhaEsperada;

    public Cliente(String nome, String senhaEsperada) {
        super(nome);
        this.senhaEsperada = senhaEsperada;
    }

    @Override
    public String getPerfil() {
        return "Cliente";
    }

    @Override
    public boolean autenticar(String senha) {
        return this.senhaEsperada.equals(senha);
    }
}
