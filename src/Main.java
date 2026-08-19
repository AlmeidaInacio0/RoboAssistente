import model.Evento;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Scanner;
import java.time.format.DateTimeFormatter;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int escolha;
        boolean continuar = true;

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

        int opcao;
        boolean continuar = true;
        while (continuar) {
            System.out.println("=====ASSISTENTE=====");
            System.out.println("=====Ola seja bem vindo ao menu de eventos, escolha uma das opções a baixo===== ");

            System.out.println("1: Criar evento: ");
            System.out.println("2: Listar os eventos: ");
            System.out.println("3: Pesquisar eventos pelo ID: ");
            System.out.println("4: Editar evento: ");
            System.out.println("5: Ordernar evento: ");
            System.out.println("6: Excluir evento: ");
            System.out.println("0: Voltar ao menu principal...");

            switch (opcao = sc.nextInt()) {
                case 1:
                    System.out.println("Criar evento");

                    System.out.println("Digite o ID do evento: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Digite o titulo do evento: ");
                    String titulo = sc.nextLine();

                    System.out.println("Digite a data e hora desejada para o evento: ");
                    LocalDateTime dataHora = LocalDateTime.parse(sc.nextLine(), formatter);

                    System.out.println("Digite o descricao do evento: ");
                    String descricao = sc.nextLine();

                    eventos.add(new Evento(id, titulo, dataHora, descricao));
                    break;
                case 2:
                    System.out.println("Listar eventos");
                    for (Evento evento : eventos) {
                        evento.exibirEvento();
                        }
                    break;
                case 3:
                    System.out.println("Pesquisar evento");
                   break;
                case 4:
                    System.out.println("Editar evento");
                    break;
                case 5:
                    System.out.println("Ordernar evento");
                    break;
                case 6:
                    System.out.println("Excluir evento");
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
