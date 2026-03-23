package com.marciodev.skillhub_api.service;

import com.marciodev.skillhub_api.entity.SolicitacaoServico;
import com.marciodev.skillhub_api.repository.SolicitacaoServicoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SolicitacaoServicoService {

    private final SolicitacaoServicoRepository solicitacaoServicoRepository;

    public SolicitacaoServicoService(SolicitacaoServicoRepository solicitacaoServicoRepository) {
        this.solicitacaoServicoRepository = solicitacaoServicoRepository;
    }

    public List<SolicitacaoServico> findAll() {
        return solicitacaoServicoRepository.findAll();
    }

    public SolicitacaoServico findById(Long id) {
        return solicitacaoServicoRepository.findById(id).get();
    }

    public SolicitacaoServico save(SolicitacaoServico solicitacaoServico) {
        return solicitacaoServicoRepository.save(solicitacaoServico);
    }

    public void deleteById(Long id) {
        solicitacaoServicoRepository.deleteById(id);
    }

}
