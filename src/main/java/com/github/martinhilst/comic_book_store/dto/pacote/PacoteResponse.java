package com.github.martinhilst.comic_book_store.dto.pacote;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import com.github.martinhilst.comic_book_store.dto.itempacote.ItemPacoteResponse;
import com.github.martinhilst.comic_book_store.model.Pacote;

public class PacoteResponse {
    private Long id;
    private String status;
    private LocalDate dataEntrega;
    private List<ItemPacoteResponse> items;
    
    public PacoteResponse toDto(Pacote pacote) {
        this.setId(pacote.getId());
        this.setStatus(pacote.getStatus().getMensagem());
        this.setDataEntrega(pacote.getDataEntrega());

        List<ItemPacoteResponse> items = pacote.getItensPacote()
                .stream()
                .map(item -> new ItemPacoteResponse().toDto(item))
                .collect(Collectors.toList());

        this.setItems(items);
        return this;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<ItemPacoteResponse> getItems() {
        return items;
    }

    public void setItems(List<ItemPacoteResponse> items) {
        this.items = items;
    }

    public LocalDate getDataEntrega() {
        return dataEntrega;
    }

    public void setDataEntrega(LocalDate dataEntrega) {
        this.dataEntrega = dataEntrega;
    }
    
}