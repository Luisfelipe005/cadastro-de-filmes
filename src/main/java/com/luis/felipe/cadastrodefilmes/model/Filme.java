package com.luis.felipe.cadastrodefilmes.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "/Filmes")

public class Filme {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titulo;
    private String diretor;
    private LocalDate data;
    private boolean assitido;

    public Filme(Long id, String titulo, String diretor, LocalDate data) {
        this.id = id;
        this.titulo = titulo;
        this.diretor = diretor;
        this.data = data;
        this.assitido = false;
    }

    public Filme() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDiretor() {
        return diretor;
    }

    public void setDiretor(String diretor) {
        this.diretor = diretor;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public boolean isAssitido() {
        return assitido;
    }

    public void setAssitido(boolean assitido) {
        this.assitido = assitido;
    }
}
