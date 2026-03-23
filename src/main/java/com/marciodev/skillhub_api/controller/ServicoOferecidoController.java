package com.marciodev.skillhub_api.controller;

import com.marciodev.skillhub_api.entity.ServicoOferecido;
import com.marciodev.skillhub_api.service.ServicoOferecidoService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Serviços Oferecidos")
@RestController
@RequestMapping("/servicos-oferecidos")
public class ServicoOferecidoController {

    private final ServicoOferecidoService servicoOferecidoService;

    public ServicoOferecidoController(ServicoOferecidoService servicoOferecidoService) {
        this.servicoOferecidoService = servicoOferecidoService;
    }

    @GetMapping
    public ResponseEntity<List<ServicoOferecido>> findAll() {
        return ResponseEntity.ok(servicoOferecidoService.findAllServicoOferecido());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServicoOferecido> findById(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(servicoOferecidoService.findById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<ServicoOferecido> save(@RequestBody ServicoOferecido servicoOferecido) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(servicoOferecidoService
                        .create(servicoOferecido));
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        servicoOferecidoService.delete(id);
    }
}
