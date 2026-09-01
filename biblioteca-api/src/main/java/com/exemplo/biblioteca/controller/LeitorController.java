package com.exemplo.biblioteca.controller;

import com.exemplo.biblioteca.model.Leitor;
import com.exemplo.biblioteca.service.LeitorService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/leitores")
public class LeitorController {

    private final LeitorService leitorService;

    public LeitorController(LeitorService leitorService) {
        this.leitorService = leitorService;
    }

    @GetMapping
    public List<Leitor> listar() {
        return leitorService.listar();
    }

    @GetMapping("/{id}")
    public Leitor buscarPorId(@PathVariable Long id) {
        return leitorService.buscarPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Leitor cadastrar(@Valid @RequestBody Leitor leitor) {
        return leitorService.cadastrar(leitor);
    }

    @PutMapping("/{id}")
    public Leitor atualizar(@PathVariable Long id, @Valid @RequestBody Leitor leitor) {
        return leitorService.atualizar(id, leitor);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        leitorService.remover(id);
        return ResponseEntity.noContent().build();
    }
}
