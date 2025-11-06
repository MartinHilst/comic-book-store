package com.github.martinhilst.comic_book_store.dto.itempacote;

import java.math.BigDecimal;

public class ItemPacoteRequestCreate {    
    private Long quadrinho_id;
    private BigDecimal valor;
    private BigDecimal quantidade;

    public Long getQuadrinho_id() {
        return quadrinho_id;
    }
    public void setQuadrinho_id(Long quadrinho_id) {
        this.quadrinho_id = quadrinho_id;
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