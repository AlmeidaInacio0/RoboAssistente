package model;

import java.time.LocalDate;
import java.time.ZoneId;

public class Usuario {
    private String nome;
    private String sobreNome;
    private LocalDate dataNascimento;
    private String cpf;
    private String email;
    private ZoneId fusoHorario = ZoneId.of("America/Sao_Paulo");


    public Usuario(String nome, String sobreNome, LocalDate dataNascimento, String cpf, String email, ZoneId fusoHorario) {
        this.nome = nome;
        this.sobreNome = sobreNome;
        this.dataNascimento = dataNascimento;
        this.cpf = cpf;
        this.email = email;
        this.fusoHorario = fusoHorario;
    }

    //Getters

    public String getNome() {
        return nome;
    }

    public String getSobreNome() {
        return sobreNome;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public String getCpf() {
        return cpf;
    }

    public String getEmail() {
        return email;
    }

    public ZoneId getFusoHorario() {
        return fusoHorario;
    }

    //Setters

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setSobreNome(String sobreNome) {
        this.sobreNome = sobreNome;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setFusoHorario(ZoneId fusoHorario) {
        this.fusoHorario = fusoHorario;
    }
}

