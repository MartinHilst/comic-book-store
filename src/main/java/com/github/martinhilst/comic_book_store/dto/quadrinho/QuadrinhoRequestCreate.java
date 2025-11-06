package com.github.martinhilst.comic_book_store.dto.quadrinho;

import java.math.BigDecimal;
import java.util.Random;

import com.github.martinhilst.comic_book_store.model.Quadrinho;

public class QuadrinhoRequestCreate {    
    private String nome;
    private String editora;
   
    public Quadrinho toModel(){
        BigDecimal VALOR_PADRAO = new BigDecimal(1500);        
        
        Quadrinho quadrinho = new Quadrinho();
        quadrinho.setValor(VALOR_PADRAO);
        quadrinho.setNome(this.nome);
        
        if (this.editora == null || this.editora.isEmpty()) {
            quadrinho.setEditora(new Random().nextBoolean() ? "Marvel" : "DC");
        } else {
            quadrinho.setEditora(this.editora);
        }

        return quadrinho;
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEditora() {
        return editora;
    }

    public void setEditora(String editora) {
        this.editora = editora;
    }      

}