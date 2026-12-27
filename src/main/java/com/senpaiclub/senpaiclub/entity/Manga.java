package com.senpaiclub.senpaiclub.entity;

import com.senpaiclub.senpaiclub.entity.TiposEnum.Status;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.OffsetDateTime;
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

    @Column(columnDefinition = "TEXT")
    private String sinopse;

    @Column(name = "ano_lancamento")
    private Integer anoLancamento;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private Status status;

    private Integer capitulos;

    @Column(name = "anilist_id", unique = true)
    private Long anilistId;

    @Column(name = "imagem_url", columnDefinition = "TEXT")
    private String imagemUrl;

    @Column(name = "volumes")
    private Integer volumes;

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

    public Integer getCapitulos() {
        return capitulos;
    }

    public void setCapitulos(Integer capitulos) {
        this.capitulos = capitulos;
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

    public Integer getVolumes() {
        return volumes;
    }

    public void setVolumes(Integer volumes) {
        this.volumes = volumes;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public OffsetDateTime getUpdatedAt() {
        return updatedAt;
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
