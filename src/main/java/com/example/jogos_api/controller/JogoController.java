package com.example.jogos_api.controller;

import com.example.jogos_api.model.Jogo;
import com.example.jogos_api.service.JogoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/jogos")

public class JogoController {
    private final JogoService service;

    public JogoController(JogoService service) {
        this.service = service;
    }

    // GET - listar todos
    @GetMapping
    public ResponseEntity<List<Jogo>> listarTodos() {
        System.out.println("Listando todos os jogos");
        return ResponseEntity.ok(service.listarTodos());
    }

    // GET - buscar por ID
    @GetMapping("/{id}")
    public ResponseEntity<Jogo> buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST - adicionar novo jogo (com validação)
    @PostMapping
    public ResponseEntity<Jogo> criar(@Valid @RequestBody Jogo jogo) {
        System.out.println("Criando o jogo" + jogo);
        Jogo novoJogo = service.salvar(jogo);
        return ResponseEntity.status(201).body(novoJogo);
    }

    // PUT - atualizar jogo
    @PutMapping("/{id}")
    public ResponseEntity<Jogo> atualizar(@PathVariable Long id, @Valid @RequestBody Jogo jogo) {
        System.out.println("Atualizando o jogo" + jogo);
        return service.atualizar(id, jogo)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE - remover jogo
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        System.out.println("Deletando o jogo" + id);
        return service.deletar(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}