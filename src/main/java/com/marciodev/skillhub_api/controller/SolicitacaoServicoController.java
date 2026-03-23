package com.marciodev.skillhub_api.controller;

import com.marciodev.skillhub_api.entity.SolicitacaoServico;
import com.marciodev.skillhub_api.service.SolicitacaoServicoService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Solicitaçoes Serviços")
@RestController
@RequestMapping("solicitacoes-servicos")
public class SolicitacaoServicoController {

    private final SolicitacaoServicoService solicitacaoServicoService;

    public SolicitacaoServicoController(SolicitacaoServicoService solicitacaoServicoService) {
        this.solicitacaoServicoService = solicitacaoServicoService;
    }

    @GetMapping
    public ResponseEntity<List<SolicitacaoServico>> getSolicitacaoServicos() {
        return ResponseEntity.ok(solicitacaoServicoService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SolicitacaoServico> getSolicitacaoServicoById(@PathVariable Long id) {
        return ResponseEntity.ok(solicitacaoServicoService.findById(id));
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public ResponseEntity<SolicitacaoServico> save(@RequestBody SolicitacaoServico solicitacaoServico) {
        return ResponseEntity.status(HttpStatus.CREATED).body(solicitacaoServicoService.save(solicitacaoServico));
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        solicitacaoServicoService.deleteById(id);
    }
}
