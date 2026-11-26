package sistema;

public class Administrador extends Usuario implements Autenticavel, Registravel {
    private String senhaEsperada;

    public Administrador(String nome, String senhaEsperada) {
        super(nome);
        this.senhaEsperada = senhaEsperada;
    }

    @Override
    public String getPerfil() {
        return "Administrador";
    }

    @Override
    public boolean autenticar(String senha) {
        return this.senhaEsperada.equals(senha);
    }

    @Override
    public void registrarAcesso() {
        System.out.println("[LOG] Administrador " + getNome() + " acessou o painel.");
    }
}