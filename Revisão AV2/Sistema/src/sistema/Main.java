package sistema;

import java.util.List;

public class Main {
    public static boolean tentarLogin(Autenticavel conta, String senha) {
        return conta.autenticar(senha);
    }

    public static void auditar(Registravel entidade) {
        entidade.registrarAcesso();
    }

    public static void main(String[] args) {
        Administrador admin = new Administrador("Marina", "admin123");
        Cliente cliente = new Cliente("Carlos", "cli456");

        List<Usuario> usuarios = List.of(admin, cliente);
        for (Usuario u : usuarios) {
            System.out.println("Usuário: " + u.getNome() + " | Perfil: " + u.getPerfil());
        }

        if (tentarLogin(admin, "admin123")) {
            auditar(admin);
        }

        if (tentarLogin(cliente, "cli456")) {
            System.out.println("Cliente " + cliente.getNome() + " autenticado.");
        }
    }
}