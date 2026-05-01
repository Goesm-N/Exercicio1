package com.nicolas.exercicio1.models;

import jakarta.persistence.*;

@Entity(name = "livro")
@Table(name = "tb_livro")

public class Livro {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private long id;

    private String titulo;

    @Column(name = "nome_autor")
    private String nomeAutor;

    @Column(name = "ano_publicacao")
    private Integer anoPublicacao;

    // getter e setters


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return nomeAutor;
    }

    public void setAutor(String autor) {
        this.nomeAutor = autor;
    }

    public Integer getAnoPublicacao() {
        return anoPublicacao;
    }

    public void setAnoPublicacao(Integer anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }
}
