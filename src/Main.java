import model.Evento;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Scanner;
import java.time.format.DateTimeFormatter;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        Scanner sc = new Scanner(System.in);
        int escolha;
        boolean continuar = true;

        ArrayList<Evento> eventos = new ArrayList<>();
        while (continuar) {
            System.out.println("=====ASSISTENTE=====");
            System.out.println("=====ESCOLHA UMA DAS OPÇÕES=====");

            System.out.println("1: Criar evento: ");
            System.out.println("2: Listar eventos: ");
            System.out.println("3: Criar anotações: ");
            System.out.println("4: Listar anotações: ");
            System.out.println("5: Ligar dispositivo: ");
            System.out.println("6: Desligar dispositivo: ");
            System.out.println("0: Sair");

            switch (escolha = sc.nextInt()) {
                case 1:
                    System.out.println("Criar evento: ");

                    System.out.println("Digite o ID do evento: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Digite o titulo do evento: ");
                    String titulo = sc.nextLine();

                    System.out.println("Digite a data e hora desejada para o evento: ");
                    LocalDateTime dataHora = LocalDateTime.parse(sc.nextLine(), formatter);

                    System.out.println("Digite o descricao do evento: ");
                    String descricao = sc.nextLine();

                    Evento evento = new Evento(id, titulo, dataHora, descricao);
                    evento.exibirEvento();
                    break;

                case 2:
                    System.out.println("Listar eventos");
                    break;

                case 3:
                    System.out.println("Criar anotação");
                    break;

                case 4:
                    System.out.println("Listar anotações");
                    break;

                case 5:
                    System.out.println("Ligar dispositivo");
                    break;

                case 6:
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
}
