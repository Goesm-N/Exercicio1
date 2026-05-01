package com.nicolas.exercicio1.controller;

import com.nicolas.exercicio1.models.Livro;
import com.nicolas.exercicio1.service.LivroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Livros")
public class LivroController {

    @Autowired
    private LivroService livroService;

    @PostMapping // POST - CRIAR
    public Livro criar(@RequestBody Livro livro){
        return livroService.Criar(livro);
    }

    @GetMapping // GET - LISTAR ALL
    public List<Livro> listar(){return livroService.listar();}

    @GetMapping("/{id}") // GET - ID
    public Livro buscarPorId(@PathVariable Long id){
        return livroService.buscarPorId(id);

    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id){
        livroService.deletar(id);
    }

}


