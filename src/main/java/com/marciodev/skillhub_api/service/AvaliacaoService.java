package com.marciodev.skillhub_api.service;

import com.marciodev.skillhub_api.entity.Avaliacao;
import com.marciodev.skillhub_api.repository.AvaliacaoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AvaliacaoService {

    private final AvaliacaoRepository avaliacaoRepository;


    public List<Avaliacao> findAll() {
        return avaliacaoRepository.findAll();
    }

    public Avaliacao findById(Long id) {
        return avaliacaoRepository.findById(id).orElse(null);
    }

    public Avaliacao save(Avaliacao avaliacao){
    return avaliacaoRepository.save(avaliacao);
    }

    public Avaliacao update(Avaliacao avaliacao){
        return avaliacaoRepository.save(avaliacao);
    }

    public void deleteById(Long id){
        avaliacaoRepository.deleteById(id);
    }
}
