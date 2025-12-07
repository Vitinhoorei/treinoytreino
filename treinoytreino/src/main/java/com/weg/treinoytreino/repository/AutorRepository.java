package com.weg.treinoytreino.repository;

import com.weg.treinoytreino.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AutorRepository extends JpaRepository<Autor, Long> {
    boolean existsByNome(String nome);
}
