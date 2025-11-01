package com.atividade.desafio.model;

import java.math.BigDecimal;

public class Livro {
    private Long id;
    private String titulo;
    private String autor;
    private BigDecimal preco;
    private String urlCapa;

    public Livro(){
    }

    public Livro(Long id, String titulo, String autor, BigDecimal preco, String urlCapa){
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.preco = preco;
        this.urlCapa = urlCapa;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public void setPreco(BigDecimal preco) {
        this.preco = preco;
    }

    public String getUrlCapa() {
        return urlCapa;
    }

    public void setUrlCapa(String urlCapa) {
        this.urlCapa = urlCapa;
    }
}
