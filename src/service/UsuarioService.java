package service;

import model.Usuario;
import model.Evento;

public class UsuarioService {

    public Usuario cadastrarUsuario() {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.print("Digite seu nome: ");
        String nome = sc.nextLine();
        System.out.print("Digite seu email: ");
        String email = sc.nextLine();
        System.out.print("Digite sua cidade: ");
        String cidade = sc.nextLine();

        return new Usuario(nome, email, cidade);
    }

    public void listarEventosConfirmados(Usuario usuario) {
        if (usuario.getEventosConfirmados().isEmpty()) {
            System.out.println("Você ainda não confirmou presença em nenhum evento.");
            return;
        }

        System.out.println("\nEventos confirmados:");
        usuario.getEventosConfirmados().forEach(System.out::println);
    }
}
