package com.github.martinhilst.comic_book_store.dto.itempacote;

import java.math.BigDecimal;

import com.github.martinhilst.comic_book_store.model.ItemPacote;

public class ItemPacoteResponse {
    private Long id;
    private String quadrinho_nome;
    private BigDecimal valor;
    private BigDecimal quantidade;

    public ItemPacoteResponse toDto(ItemPacote item) {
        this.setId(item.getId());
        this.setValor(item.getValor());
        this.setQuantidade(item.getQuantidade());
        this.setQuadrinho_nome(item.getQuadrinho().getNome());        
        return this;
    }


    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getQuadrinho_nome() {
        return quadrinho_nome;
    }
    public void setQuadrinho_nome(String quadrinho_nome) {
        this.quadrinho_nome = quadrinho_nome;
    }
    public BigDecimal getValor() {
        return valor;
    }
    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }
    public BigDecimal getQuantidade() {
        return quantidade;
    }
    public void setQuantidade(BigDecimal quantidade) {
        this.quantidade = quantidade;
    }

}