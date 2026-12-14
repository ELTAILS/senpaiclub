package com.senpaiclub.senpaiclub.service;

import com.senpaiclub.senpaiclub.exceptions.tema.TemaJaCadastradoException;
import com.senpaiclub.senpaiclub.exceptions.tema.TemaNotFoundException;
import com.senpaiclub.senpaiclub.model.Tema;
import com.senpaiclub.senpaiclub.repository.TemaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TemaService {

    private final TemaRepository temaRepository;

    public TemaService(TemaRepository temaRepository) {
        this.temaRepository = temaRepository;
    }

    public List<Tema> listarTemas(){
        return temaRepository.findAll();
    }

    public Tema buscarPorId(Long id) {
        return temaRepository.findById(id).orElseThrow(TemaNotFoundException::new);
    }

    public Tema criarTema(String nome) {
        if(temaRepository.existsByNome(nome)) throw new TemaJaCadastradoException();

        return temaRepository.save(new Tema(nome));
    }

    public Tema editarTema(Long id, String nome) {
        Tema tema = buscarPorId(id);

        tema.setNome(nome);

        return temaRepository.save(tema);
    }


}
