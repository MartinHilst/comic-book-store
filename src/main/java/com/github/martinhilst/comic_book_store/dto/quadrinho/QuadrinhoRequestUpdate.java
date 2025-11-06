package com.github.martinhilst.comic_book_store.dto.quadrinho;

import java.math.BigDecimal;

import com.github.martinhilst.comic_book_store.model.Quadrinho;

public class QuadrinhoRequestUpdate {
    private BigDecimal valor;

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public Quadrinho toModel(Quadrinho quadrinho) {
        quadrinho.setValor(this.valor);
        return quadrinho;
    }
}