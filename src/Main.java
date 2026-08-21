import model.Evento;
import model.Usuario;
import service.EventoService;
import service.UsuarioService;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Scanner;
import java.time.format.DateTimeFormatter;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int escolha;
        boolean continuar = true;

       //  Usuario usuario =  UsuarioService.configurarUsuario(sc);

        while (continuar) {
            System.out.println("=====ASSISTENTE=====");
            System.out.println("=====ESCOLHA UMA DAS OPÇÕES=====");
            System.out.println("1: Eventos: ");
            System.out.println("2: Anotações ");
            System.out.println("3: Ligar dispositivo: ");
            System.out.println("4: Desligar dispositivo: ");
            System.out.println("0: Sair");

            switch (escolha = sc.nextInt()) {
                case 1:
                    Eventos();
                    break;
                case 2:
                    Anotacoes();
                    break;
                case 3:
                    System.out.println("Ligar dispositivo");
                    break;
                case 4:
                    System.out.println("Desligar dispositivo");
                    break;

                case 0:
                    System.out.println("Encerrando o assistente...");
                    continuar = false;
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        }
        sc.close();
    }

    public static void Eventos(){
        Scanner sc = new Scanner(System.in);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        ArrayList<Evento> eventos = new ArrayList<>();
        EventoService eventoService = new EventoService();

        int opcao;
        boolean continuar = true;
        while (continuar) {
            System.out.println("=====ASSISTENTE=====");
            System.out.println("=====Ola seja bem vindo ao menu de eventos, escolha uma das opções a baixo===== ");

            System.out.println("1: Criar evento: ");
            System.out.println("2: Mostrar os eventos: ");
            System.out.println("3: Pesquisar eventos pelo ID: ");
            System.out.println("4: Editar evento: ");
            System.out.println("5: Excluir evento: ");
            System.out.println("0: Voltar ao menu principal...");

            switch (opcao = sc.nextInt()) {
                case 1:
                   eventoService.criarEvento(sc);
                    break;
                case 2:
                    eventoService.exibirEventos();


                    break;
                case 3:
                    System.out.println("Digite o ID do evento: ");
                    int id = sc.nextInt();

                    Evento evento = eventoService.pesquisarID(id);

                    if (evento != null) {
                        evento.exibirEvento();
                    } else {
                        System.out.println("Evento não encontrado!");
                    }
                   break;
                case 4:
                    eventoService.editarEvento(sc);
                    break;

                case 5:

                    System.out.println("Digite o ID do evento: ");
                    int idExcluir = sc.nextInt();
                    sc.nextLine();

                    Evento eventoExcluir = eventoService.pesquisarID(idExcluir);
                    if (eventoExcluir != null) {
                        eventoExcluir.exibirEvento();

                        System.out.println("TEM CERTEZA QUE DESEJA REMOVER ESSE EVENTO? ");
                        System.out.println("1- SIM ");
                        System.out.println("2- NãO ");

                        int escolha = sc.nextInt();

                        if (escolha == 1) {
                           boolean excluido = eventoService.excluirEvento(idExcluir);

                           if (excluido) {
                               System.out.println("Evento excluido com sucesso!");
                           }
                        }else if (escolha == 2) {
                            System.out.println("Exclusão cancelada!");
                        }
                    }else
                        System.out.println("Evento não encontrado!");
                    break;
                case 0:
                    continuar = false;
                    break;
            }//Switch
     } //While

    }//Eventos

    public static void Anotacoes(){
        Scanner sc = new Scanner(System.in);
    }
}
