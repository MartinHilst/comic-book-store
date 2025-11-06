package com.github.martinhilst.comic_book_store.model;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Pacote {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Enumerated(EnumType.STRING)
    private PacoteStatus status;

    private LocalDate dataPacote;

    private LocalDate dataEntrega;

    @OneToMany(mappedBy = "pacote", 
            cascade = CascadeType.ALL, 
            orphanRemoval = true)    
    private List<ItemPacote> itensPacote;

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
   
    public List<ItemPacote> getItensPacote() {
        return itensPacote;
    }
    public void setItensPacote(List<ItemPacote> itensPacote) {
        this.itensPacote = itensPacote;
    }
    public PacoteStatus getStatus() {
        return status;
    }
    public void setStatus(PacoteStatus status) {
        this.status = status;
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