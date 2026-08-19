package model;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Evento {
  private   int id;
  private   String titulo;
  private  LocalDateTime dataHora;
  private   String descricao;

    public Evento(int id, String titulo, LocalDateTime dataHora, String descricao) {
        this.id = id;
        this.titulo = titulo;
        this.dataHora = dataHora;
        this.descricao = descricao;
    }
        //GETTERS
    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public String getDescricao() {
        return descricao;
    }

    //SETTERS
    public void setId(int id) {
        this.id = id;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void exibirEvento() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        System.out.println("ID: \n" + this.id);
        System.out.println("Titulo: \n" + this.titulo);
        System.out.println("Data hora: \n" + this.dataHora.format(formatter));
        System.out.println("Descricao: \n" + this.descricao);
    }
}
