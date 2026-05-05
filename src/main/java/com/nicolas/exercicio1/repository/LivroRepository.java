package com.nicolas.exercicio1.repository;

import com.nicolas.exercicio1.entity.Livro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroRepository extends JpaRepository<Livro,Long> {
}
