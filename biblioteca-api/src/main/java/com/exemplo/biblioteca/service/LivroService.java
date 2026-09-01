package com.exemplo.biblioteca.service;

import com.exemplo.biblioteca.model.Livro;
import com.exemplo.biblioteca.repository.LivroRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class LivroService {

    private final LivroRepository livroRepository;

    public LivroService(LivroRepository livroRepository) {
        this.livroRepository = livroRepository;
    }

    public List<Livro> listar() {
        return livroRepository.findAll();
    }

    public Livro buscarPorId(Long id) {
        return livroRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Livro nao encontrado"));
    }

    public Livro cadastrar(Livro livro) {
        livroRepository.findByIsbn(livro.getIsbn()).ifPresent(livroExistente -> {
            throw new IllegalArgumentException("Ja existe livro cadastrado com este ISBN");
        });
        return livroRepository.save(livro);
    }

    public Livro atualizar(Long id, Livro livroAtualizado) {
        Livro livro = buscarPorId(id);

        livroRepository.findByIsbn(livroAtualizado.getIsbn()).ifPresent(livroExistente -> {
            if (!livroExistente.getId().equals(id)) {
                throw new IllegalArgumentException("Ja existe livro cadastrado com este ISBN");
            }
        });

        livro.setTitulo(livroAtualizado.getTitulo());
        livro.setAutor(livroAtualizado.getAutor());
        livro.setIsbn(livroAtualizado.getIsbn());
        livro.setQuantidadeDisponivel(livroAtualizado.getQuantidadeDisponivel());

        return livroRepository.save(livro);
    }

    public void remover(Long id) {
        Livro livro = buscarPorId(id);
        livroRepository.delete(livro);
    }
}
