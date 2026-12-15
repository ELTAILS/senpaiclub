package com.senpaiclub.senpaiclub.service;

import com.senpaiclub.senpaiclub.dto.response.AnimeResponse;
import com.senpaiclub.senpaiclub.dto.response.TemaResponse;
import com.senpaiclub.senpaiclub.exceptions.tema.TemaJaCadastradoException;
import com.senpaiclub.senpaiclub.exceptions.tema.TemaNotFoundException;
import com.senpaiclub.senpaiclub.model.Tema;
import com.senpaiclub.senpaiclub.repository.TemaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TemaService {

    private final TemaRepository temaRepository;

    public TemaService(TemaRepository temaRepository) {
        this.temaRepository = temaRepository;
    }

    private Tema buscarEntidade(Long id){
        return temaRepository.findById(id).orElseThrow(TemaNotFoundException::new);
    }

    @Transactional(readOnly = true)
    public List<TemaResponse> listarTemas(){
        return temaRepository.findAll().stream().map(TemaResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public TemaResponse buscarPorId(Long id) {
        return TemaResponse.from(buscarEntidade(id));
    }

    @Transactional
    public TemaResponse criarTema(String nome) {
        if(temaRepository.existsByNome(nome)) throw new TemaJaCadastradoException();
        Tema tema = temaRepository.save(new Tema(nome));
        return TemaResponse.from(tema);
    }

    @Transactional
    public TemaResponse editarTema(Long id, String nome) {
        Tema tema = buscarEntidade(id);
        tema.setNome(nome);
        return TemaResponse.from(tema);
    }

    @Transactional
    public void deletarTema(Long id){
        Tema tema = buscarEntidade(id);
        temaRepository.delete(tema);
    }


}
