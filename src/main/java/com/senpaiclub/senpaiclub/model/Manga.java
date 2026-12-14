package com.senpaiclub.senpaiclub.model;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "manga")
public class Manga
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titulo;

    // 1. Definimos o relacionamento Muitos para Muitos
    @ManyToMany
    // 2. Configuramos a tabela de junção física no banco
    @JoinTable(
            name = "manga_tema", // Nome da tabela intermediária
            joinColumns = @JoinColumn(name = "manga_id"), // FK que aponta para manga (esta classe)
            inverseJoinColumns = @JoinColumn(name = "tema_id")
    )
    private Set<Tema> temas = new HashSet<>();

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

    public void adicionarTema(Tema tema){
        if(temas.add(tema)) tema.adicionarManga(this);
    }

    public void removerTema(Tema tema){
        if(temas.remove(tema)) tema.removerManga(this);
    }

    public Set<Tema> getTemas(){
        return temas;
    }

}
