package com.github.martinhilst.comic_book_store.dto.itempacote;

import java.math.BigDecimal;

import com.github.martinhilst.comic_book_store.model.ItemPacote;
import com.github.martinhilst.comic_book_store.model.Pacote;
import com.github.martinhilst.comic_book_store.model.Quadrinho;

public class ItemPacoteRequestUpdate {
    private BigDecimal valor;

    public ItemPacote toModel(Pacote pacote, Quadrinho quadrinho){
            
        ItemPacote item = new ItemPacote();
        item.setValor(this.valor);
        item.setQuadrinho(quadrinho); 
        item.setPacote(pacote);       
        return item;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }
}