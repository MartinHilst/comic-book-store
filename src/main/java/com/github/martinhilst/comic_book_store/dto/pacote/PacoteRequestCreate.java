package com.github.martinhilst.comic_book_store.dto.pacote;

import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonFormat.Shape;
import com.github.martinhilst.comic_book_store.dto.itempacote.ItemPacoteRequestCreate;

public class PacoteRequestCreate { 
    @JsonFormat(shape = Shape.STRING, pattern = "dd-MM-yyyy")
    private LocalDate dataPacote;
    
    @JsonFormat(shape = Shape.STRING, pattern = "dd-MM-yyyy")
    private LocalDate dataEntrega;
    private List<ItemPacoteRequestCreate> items;
   
    public List<ItemPacoteRequestCreate> getItems() {
        return items;
    }

    public void setItems(List<ItemPacoteRequestCreate> items) {
        this.items = items;
    }

    public LocalDate getDataPacote() {
        return dataPacote;
    }

    public void setDataPacote(LocalDate dataPacote) {
        this.dataPacote = dataPacote;
    }

    public LocalDate getDataEntrega() {
        return dataEntrega;
    }

    public void setDataEntrega(LocalDate dataEntrega) {
        this.dataEntrega = dataEntrega;
    }

}