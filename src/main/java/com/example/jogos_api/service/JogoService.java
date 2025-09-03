package com.example.jogos_api.service;

import com.example.jogos_api.model.Jogo;
import com.example.jogos_api.repository.JogoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class JogoService {

    private final JogoRepository repository;

    public JogoService(JogoRepository repository) {
        this.repository = repository;
    }

    public List<Jogo> listarTodos() {
        return repository.findAll();
    }

    public Optional<Jogo> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public Jogo salvar(Jogo jogo) {
        return repository.save(jogo);
    }

    public Optional<Jogo> atualizar(Long id, Jogo jogoAtualizado) {
        return repository.findById(id).map(jogo -> {
            jogo.setNome(jogoAtualizado.getNome());
            jogo.setGenero(jogoAtualizado.getGenero());
            jogo.setNota(jogoAtualizado.getNota());
            jogo.setRecomendacao(jogoAtualizado.getRecomendacao());
            return repository.save(jogo);
        });
    }

    public boolean deletar(Long id) {
        return repository.findById(id).map(jogo -> {
            repository.delete(jogo);
            return true;
        }).orElse(false);
    }
}