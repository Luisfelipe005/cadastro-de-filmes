package com.luis.felipe.cadastrodefilmes.repository;

import com.luis.felipe.cadastrodefilmes.model.Filme;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface Cadastrorepository extends JpaRepository<Filme, Long> {
    List<Filme> findByTituloContainsIgnoreCase(String titulo);
}
