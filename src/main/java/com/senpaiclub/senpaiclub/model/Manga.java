package com.senpaiclub.senpaiclub.model;

import jakarta.persistence.*;

@Entity
public class Manga
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    public Manga(){}

    public Manga(String manga) {
        this.nome = manga;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String manga) {
        this.nome = manga;
    }
}
