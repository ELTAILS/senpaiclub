package com.senpaiclub.senpaiclub.entity;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "tema")
public class Tema
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String nome;

    @ManyToMany(mappedBy = "temas")
    private Set<Anime> animes = new HashSet<>();

    @ManyToMany(mappedBy = "temas")
    private Set<Manga> mangas = new HashSet<>();

    public Tema(){}

    public Tema(String nome)
    {
        this.nome = nome;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    void adicionarAnime(Anime anime) {
        animes.add(anime);
    }

    void removerAnime(Anime anime) {
        animes.remove(anime);
    }

    void adicionarManga(Manga manga) {
        mangas.add(manga);
    }

    void removerManga(Manga manga) {
        mangas.remove(manga);
    }
}
