package com.senpaiclub.senpaiclub.model;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "anime")
public class Anime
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
            name = "anime_tema", // Nome da tabela intermediária
            joinColumns = @JoinColumn(name = "anime_id"), // FK que aponta para anime (esta classe)
            inverseJoinColumns = @JoinColumn(name = "tema_id")
    )
    private Set<Tema> temas = new HashSet<>();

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

    // 3. METODO AUXILIAR (Crucial para manter os dois lados sincronizados em memória!)

    public void adicionarTema(Tema tema) {
        if (temas.add(tema)) tema.adicionarAnime(this);
    }

    public void removerTema(Tema tema) {
        if (temas.remove(tema)) tema.removerAnime(this);
    }

    public Set<Tema> getTemas(){
        return temas;
    }

}
