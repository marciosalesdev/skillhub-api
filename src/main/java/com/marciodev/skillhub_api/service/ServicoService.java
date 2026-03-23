package com.marciodev.skillhub_api.service;

import com.marciodev.skillhub_api.entity.Servico;
import com.marciodev.skillhub_api.repository.AvaliacaoRepository;
import com.marciodev.skillhub_api.repository.ServicoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ServicoService {

    private final ServicoRepository servicoRepository;
    private final AvaliacaoRepository avaliacaoRepository;

    public List<Servico> findAll() {
        return servicoRepository.findAll();
    }

    public Servico findById(Long id) {
        return servicoRepository.findById(id).orElse(null);
    }

    public Servico save(Servico servico) {
        return servicoRepository.save(servico);
    }

    public Servico update(Servico servico) {
        return servicoRepository.save(servico);
    }

    public void deleteAvaliacao(Long id) {
        avaliacaoRepository.deleteById(id);
    }
}

