package service;

import model.Evento;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class EventoService {
    ArrayList<Evento> eventos = new ArrayList<>();
    public  Evento criarEvento(Scanner sc) {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");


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
        Evento evento = new Evento(id, titulo, dataHora, descricao);
        eventos.add(evento);
        return evento;
    }

    public void exibirEventos(){
        for (Evento evento : eventos) {
            evento.exibirEvento();
        }
    }
}
