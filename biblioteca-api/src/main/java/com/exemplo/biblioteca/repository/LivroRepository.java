package com.exemplo.biblioteca.repository;

import com.exemplo.biblioteca.model.Livro;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroRepository extends JpaRepository<Livro, Long> {

    Optional<Livro> findByIsbn(String isbn);
}
