package com.senpaiclub.senpaiclub.model;

import jakarta.persistence.*;

@Entity
@Table(name = "anime")
public class Anime
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titulo;

    public Anime(){}

    public Anime(String anime)
    {
        this.titulo = anime;
    }

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
}
