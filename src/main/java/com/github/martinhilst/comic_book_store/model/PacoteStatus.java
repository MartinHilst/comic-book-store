package com.github.martinhilst.comic_book_store.model;

public enum PacoteStatus {
    ABERTO("Pacote Aberto"), 
    CANCELADO("Pacote Cancelado"), 
    ENTREGUE("Pacote Entregue");
    
    PacoteStatus(String mensagem) {  
        this.mensagem = mensagem;   
    }
    
    private String mensagem;

    public String getMensagem() {
        return mensagem;
    }
    
}