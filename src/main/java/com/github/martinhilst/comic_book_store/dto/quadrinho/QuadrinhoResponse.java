package com.github.martinhilst.comic_book_store.dto.quadrinho;

import java.math.BigDecimal;

import com.github.martinhilst.comic_book_store.model.Quadrinho;

public class QuadrinhoResponse {
    private Long id;
    private String nome;
    private String editora;
    private BigDecimal valor;

    public QuadrinhoResponse toDto(Quadrinho quadrinho) {
        this.setId(quadrinho.getId());
        this.setNome(quadrinho.getNome());
        this.setEditora(quadrinho.getEditora());
        this.setValor(quadrinho.getValor());
        return this;
    }
    
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public BigDecimal getValor() {
        return valor;
    }
    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public String getEditora() {
        return editora;
    }

    public void setEditora(String editora) {
        this.editora = editora;
    }
        
}