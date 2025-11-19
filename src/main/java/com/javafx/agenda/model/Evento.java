package com.javafx.agenda.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Evento {
    private int id;
    private String titulo;
    private String descricao;
    private LocalDateTime dataHora;
    private String local;

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public Evento(int id, String titulo, String descricao, LocalDateTime dataHora, String local) {
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.dataHora = dataHora;
        this.local = local;
    }

    public Evento(String titulo, String descricao, LocalDateTime dataHora, String local) {
        this(-1, titulo, descricao, dataHora, local);
    }

    // Getters e Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    // Métodos auxiliares para persistência (String)
    public String getDataHoraString() {
        return dataHora.format(FORMATTER);
    }

    public static LocalDateTime parseDataHora(String dataHoraStr) {
        return LocalDateTime.parse(dataHoraStr, FORMATTER);
    }

    @Override
    public String toString() {
        return "Evento{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", dataHora=" + getDataHoraString() +
                '}';
    }
}
