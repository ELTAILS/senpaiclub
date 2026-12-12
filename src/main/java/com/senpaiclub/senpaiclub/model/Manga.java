package com.senpaiclub.senpaiclub.model;

import jakarta.persistence.*;

@Entity
@Table(name = "manga")
public class Manga
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titulo;

    public Manga(){}

    public Manga(String manga) {
        this.titulo = manga;
    }

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String manga) {
        this.titulo = manga;
    }
}
