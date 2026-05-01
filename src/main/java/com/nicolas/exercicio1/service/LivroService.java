package com.nicolas.exercicio1.service;


import com.nicolas.exercicio1.models.Livro;
import com.nicolas.exercicio1.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LivroService {

    @Autowired
    private LivroRepository livroRepository;

    public Livro Criar(Livro livro){ // POST
        return livroRepository.save(livro);
    }

    public List<Livro> listar(){  // LIST ALL
        return livroRepository.findAll();
    }

    public Livro buscarPorId(Long id){ // LIST BY ID
        return livroRepository.findById(id).orElse(null);
    }

    public void deletar(Long id){ // DELETE
        livroRepository.deleteById(id);
    }

}
