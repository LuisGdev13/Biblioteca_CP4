package com.exemplo.biblioteca.repository;

import com.exemplo.biblioteca.model.Leitor;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LeitorRepository extends JpaRepository<Leitor, Long> {

    Optional<Leitor> findByEmail(String email);
}
