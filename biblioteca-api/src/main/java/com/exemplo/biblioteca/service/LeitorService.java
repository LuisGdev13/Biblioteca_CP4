package com.exemplo.biblioteca.service;

import com.exemplo.biblioteca.model.Leitor;
import com.exemplo.biblioteca.repository.LeitorRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class LeitorService {

    private final LeitorRepository leitorRepository;

    public LeitorService(LeitorRepository leitorRepository) {
        this.leitorRepository = leitorRepository;
    }

    public List<Leitor> listar() {
        return leitorRepository.findAll();
    }

    public Leitor buscarPorId(Long id) {
        return leitorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Leitor nao encontrado"));
    }

    public Leitor cadastrar(Leitor leitor) {
        leitorRepository.findByEmail(leitor.getEmail()).ifPresent(leitorExistente -> {
            throw new IllegalArgumentException("Ja existe leitor cadastrado com este email");
        });
        return leitorRepository.save(leitor);
    }

    public Leitor atualizar(Long id, Leitor leitorAtualizado) {
        Leitor leitor = buscarPorId(id);

        leitorRepository.findByEmail(leitorAtualizado.getEmail()).ifPresent(leitorExistente -> {
            if (!leitorExistente.getId().equals(id)) {
                throw new IllegalArgumentException("Ja existe leitor cadastrado com este email");
            }
        });

        leitor.setNome(leitorAtualizado.getNome());
        leitor.setEmail(leitorAtualizado.getEmail());
        leitor.setTelefone(leitorAtualizado.getTelefone());

        return leitorRepository.save(leitor);
    }

    public void remover(Long id) {
        Leitor leitor = buscarPorId(id);
        leitorRepository.delete(leitor);
    }
}
