package model;

import javax.xml.crypto.Data;

public class Anotacoes {
    private int id;
    private String titulo;
    private String conteudo;
    private Data dataCriacao;

    public Anotacoes(int id, String titulo, String conteudo, Data dataCriacao) {
        this.id = id;
        this.titulo = titulo;
        this.conteudo = conteudo;
        this.dataCriacao = dataCriacao;
    }
}
