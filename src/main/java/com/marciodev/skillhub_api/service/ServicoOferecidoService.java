package com.marciodev.skillhub_api.service;

import com.marciodev.skillhub_api.entity.ServicoOferecido;
import com.marciodev.skillhub_api.repository.ServicoOferecidoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServicoOferecidoService {

    private final ServicoOferecidoRepository servicoOferecidoRepository;

    public ServicoOferecidoService(ServicoOferecidoRepository servicoOferecidoRepository) {
        this.servicoOferecidoRepository = servicoOferecidoRepository;
    }

    public List<ServicoOferecido> findAllServicoOferecido() {
        return servicoOferecidoRepository.findAll();
    }

    public ServicoOferecido findById(Long id) {
        return servicoOferecidoRepository.findById(id).orElse(null);
    }

    public ServicoOferecido create(ServicoOferecido servicoOferecido) {
        return servicoOferecidoRepository.save(servicoOferecido);
    }

    public void delete(Long id) {
        servicoOferecidoRepository.deleteById(id);
    }
}
