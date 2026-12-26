package com.senpaiclub.senpaiclub.entity;

import com.senpaiclub.senpaiclub.entity.TiposEnum.Status;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.OffsetDateTime;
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

    @Column(columnDefinition = "TEXT")
    private String sinopse;

    @Column(name = "ano_lancamento")
    private Integer anoLancamento;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private Status status;

    private Integer episodios;

    @Column(name = "anilist_id", unique = true)
    private Long anilistId;

    @Column(name = "imagem_url", columnDefinition = "TEXT")
    private String imagemUrl;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private OffsetDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private OffsetDateTime updatedAt;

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

    public Anime(String titulo) {
        this.titulo = titulo;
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

    public String getSinopse() {
        return sinopse;
    }

    public void setSinopse(String sinopse) {
        this.sinopse = sinopse;
    }

    public Integer getAnoLancamento() {
        return anoLancamento;
    }

    public void setAnoLancamento(Integer anoLancamento) {
        this.anoLancamento = anoLancamento;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public Integer getEpisodios() {
        return episodios;
    }

    public void setEpisodios(Integer episodios) {
        this.episodios = episodios;
    }

    public Long getAnilistId() {
        return anilistId;
    }

    public void setAnilistId(Long anilistId) {
        this.anilistId = anilistId;
    }

    public String getImagemUrl() {
        return imagemUrl;
    }

    public void setImagemUrl(String imagemUrl) {
        this.imagemUrl = imagemUrl;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public OffsetDateTime getUpdatedAt() {
        return updatedAt;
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
