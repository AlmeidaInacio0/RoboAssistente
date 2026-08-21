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
        if(eventos.isEmpty()){
            System.out.println("Nenhum evento encontrado");
        }else {
            for (Evento evento : eventos) {
                evento.exibirEvento();
            }
        }
    }
    public Evento pesquisarID(int id){
        if(eventos.isEmpty()){
            System.out.println("Não existem eventos cadastrados");
            return null;
        }
        for (Evento evento : eventos) {
            if(evento.getId() == id){
                return evento;
            }
        }
        return null;
    }
    public void editarEvento(Scanner sc){

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        int id;
        Evento evento;

        do {
            System.out.println("Digite o ID do evento: ");

            id = sc.nextInt();
            sc.nextLine();

            evento = pesquisarID(id);

            if (evento == null) {
                System.out.println("Evento não foi encontrado.");
                System.out.println("Digite outro ID: ");
            }
        } while (evento == null) ;
                System.out.println("Evento encontrado! ");

                System.out.println("Digite as novas informações sobre o evento: ");

                System.out.println("titulo do evento: ");
                String titulo = sc.nextLine();

                System.out.println("Informe a data e hora desejada para o evento: ");
                LocalDateTime dataHora = LocalDateTime.parse(sc.nextLine(), formatter);

                System.out.println("Digite o descricao do evento: ");
                String descricao = sc.nextLine();

                evento.setTitulo(titulo);
                evento.setDataHora(dataHora);
                evento.setDescricao(descricao);

        }

        public boolean excluirEvento(int id){
            Evento evento = pesquisarID(id);
            if (evento != null) {
                eventos.remove(evento);
                return true;
            }
            return false;
        }
    }



