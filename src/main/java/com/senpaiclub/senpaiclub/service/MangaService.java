package com.senpaiclub.senpaiclub.service;
import com.senpaiclub.senpaiclub.dto.request.MangaRequest;
import com.senpaiclub.senpaiclub.dto.response.MangaResponse;
import com.senpaiclub.senpaiclub.exceptions.manga.MangaJaCadastradoException;
import com.senpaiclub.senpaiclub.exceptions.manga.MangaNotFoundException;
import com.senpaiclub.senpaiclub.exceptions.tema.TemaNotFoundException;
import com.senpaiclub.senpaiclub.entity.Manga;
import com.senpaiclub.senpaiclub.entity.Tema;
import com.senpaiclub.senpaiclub.repository.MangaRepository;
import com.senpaiclub.senpaiclub.repository.TemaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MangaService {
    private final MangaRepository mangaRepository;
    private final TemaRepository temaRepository;

    public MangaService(MangaRepository mangaRepository, TemaRepository temaRepository) {
        this.mangaRepository = mangaRepository;
        this.temaRepository = temaRepository;
    }

    private void validarAnilistIdDisponivel(Long anilistId, Long idAtual) {
        if (anilistId == null) return;
        boolean existe = (idAtual == null) ? mangaRepository.existsByAnilistId(anilistId)
                : mangaRepository.existsByAnilistIdAndIdNot(anilistId, idAtual);
        if (existe) throw new MangaJaCadastradoException();
    }

    private void aplicarDados(Manga manga, MangaRequest request){
        manga.setTitulo(request.titulo());
        manga.setSinopse(request.sinopse());
        manga.setAnoLancamento(request.anoLancamento());
        manga.setStatus(request.status());
        manga.setCapitulos(request.capitulos());
        manga.setAnilistId(request.anilistId());
        manga.setImagemUrl(request.imagemUrl());
        manga.setVolumes(request.volumes());
    }

    private Manga buscarEntidade(Long id) {
        return mangaRepository.findById(id).orElseThrow(MangaNotFoundException::new);
    }

    @Transactional(readOnly = true)
    public Page<MangaResponse> listarMangas(Pageable pageable) {
        return mangaRepository.findAll(pageable).map(MangaResponse::from);
    }

    @Transactional(readOnly = true)
    public MangaResponse buscarPorId(Long id) {
        return MangaResponse.from(buscarEntidade(id));
    }

    @Transactional
    public MangaResponse criarManga(MangaRequest request) {
        validarAnilistIdDisponivel(request.anilistId(), null);
        Manga manga = new Manga(request.titulo());
        aplicarDados(manga, request);
        return MangaResponse.from(mangaRepository.save(manga));
    }

    @Transactional
    public MangaResponse atualizarManga(Long id, MangaRequest request) {
        Manga manga = buscarEntidade(id);
        validarAnilistIdDisponivel(request.anilistId(), id);
        aplicarDados(manga, request);
        return MangaResponse.from(manga);
    }

    @Transactional
    public void deletarManga(Long id) {
        Manga manga = buscarEntidade(id);
        mangaRepository.delete(manga);
    }

    @Transactional
    public MangaResponse vincularTema(Long mangaId, Long temaId) {
        Manga manga = buscarEntidade(mangaId);
        Tema tema = temaRepository.findById(temaId).orElseThrow(TemaNotFoundException::new);
        manga.adicionarTema(tema);
        return MangaResponse.from(manga);
    }

    @Transactional(readOnly = true)
    public Page<MangaResponse> buscarPorTema(String tema, Pageable pageable){
        return mangaRepository.buscarPorTema(tema,pageable).map(MangaResponse::from);
    }

}
