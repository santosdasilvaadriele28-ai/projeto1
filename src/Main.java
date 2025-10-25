import model.*;
import service.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UsuarioService usuarioService = new UsuarioService();
        EventoService eventoService = new EventoService();

        System.out.println("===== Sistema de Eventos da Cidade =====");
        Usuario usuario = usuarioService.cadastrarUsuario();

        int opcao;
        do {
            System.out.println("\n--- Menu Principal ---");
            System.out.println("1. Cadastrar novo evento");
            System.out.println("2. Listar todos os eventos");
            System.out.println("3. Confirmar presença em um evento");
            System.out.println("4. Cancelar presença");
            System.out.println("5. Ver eventos confirmados");
            System.out.println("6. Ver eventos ocorrendo agora");
            System.out.println("7. Ver eventos passados");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1 -> {
                    System.out.print("Nome do evento: ");
                    String nome = sc.nextLine();
                    System.out.print("Endereço: ");
                    String endereco = sc.nextLine();
                    System.out.println("Categoria (FESTA, SHOW, ESPORTIVO, CULTURAL, OUTROS): ");
                    CategoriaEvento categoria = CategoriaEvento.valueOf(sc.nextLine().toUpperCase());
                    System.out.print("Data e hora (dd/MM/yyyy HH:mm): ");
                    LocalDateTime horario = LocalDateTime.parse(sc.nextLine(),
                            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
                    System.out.print("Descrição: ");
                    String descricao = sc.nextLine();

                    eventoService.cadastrarEvento(new Evento(nome, endereco, categoria, horario, descricao));
                }
                case 2 -> eventoService.listarEventos();
                case 3 -> {
                    System.out.print("Digite o nome do evento: ");
                    String nome = sc.nextLine();
                    Evento evento = eventoService.buscarPorNome(nome);
                    if (evento != null) usuario.confirmarPresenca(evento);
                    else System.out.println("Evento não encontrado.");
                }
                case 4 -> {
                    System.out.print("Digite o nome do evento: ");
                    String nome = sc.nextLine();
                    Evento evento = eventoService.buscarPorNome(nome);
                    if (evento != null) usuario.cancelarPresenca(evento);
                    else System.out.println("Evento não encontrado.");
                }
                case 5 -> usuarioService.listarEventosConfirmados(usuario);
                case 6 -> eventoService.listarEventosOcorrendo();
                case 7 -> eventoService.listarEventosPassados();
                case 0 -> System.out.println("Saindo...");
                default -> System.out.println("Opção inválida!");
            }

        } while (opcao != 0);
    }
}
