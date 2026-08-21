package service;

import model.Usuario;
import util.FusoHorario;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class UsuarioService {
      public static Usuario configurarUsuario(Scanner sc) {


        System.out.println("===== Olá, seja bem-vindo à criação de usuário =====");
        System.out.println("===== Para iniciar, preencha as informações abaixo =====");

        System.out.println("Digite seu nome: ");
        String nome = sc.nextLine();

        System.out.println("Digite seu sobrenome: ");
        String sobreNome = sc.nextLine();

        // Data de nascimento
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.println("Digite sua data de nascimento (dd/MM/yyyy): ");
        LocalDate dataNascimento = LocalDate.parse(sc.nextLine(), formatter);

        System.out.println("Digite seu CPF: ");
        String cpf = sc.nextLine();

        System.out.println("Digite seu e-mail: ");
        String email = sc.nextLine();

        // Fuso horário
        System.out.println("\n===== ESCOLHA SEU FUSO HORÁRIO =====");
        FusoHorario[] fusos = FusoHorario.values();

        for (int i = 0; i < fusos.length; i++) {
          System.out.println((i + 1) + " - " + fusos[i].getNome());
        }
        System.out.println("Escolha uma opção: ");
        int opcaoFuso =  sc.nextInt();

        FusoHorario fusoEscolhido = fusos[opcaoFuso - 1];

        ZoneId zoneId = fusoEscolhido.getFusoHorario();

        Usuario usuario = new Usuario(
                nome,
                sobreNome,
                dataNascimento,
                cpf,
                email,
                zoneId
        );

        return usuario;
      }

}

