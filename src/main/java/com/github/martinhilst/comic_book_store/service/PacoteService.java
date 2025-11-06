package com.github.martinhilst.comic_book_store.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.github.martinhilst.comic_book_store.dto.pacote.PacoteRequestCreate;
import com.github.martinhilst.comic_book_store.model.ItemPacote;
import com.github.martinhilst.comic_book_store.model.Pacote;
import com.github.martinhilst.comic_book_store.model.PacoteStatus;
import com.github.martinhilst.comic_book_store.model.Quadrinho;
import com.github.martinhilst.comic_book_store.repository.PacoteRepository;
import com.github.martinhilst.comic_book_store.repository.QuadrinhoRepository;

@Service
public class PacoteService {

    @Autowired
    private PacoteRepository pacoteRepository;
    @Autowired
    private QuadrinhoRepository quadrinhoRepository;

    public Pacote create(PacoteRequestCreate dto) {
        Pacote pacote  = new Pacote();          
        pacote.setStatus(PacoteStatus.ABERTO);
        pacote.setDataEntrega(dto.getDataEntrega());
        pacote.setDataPacote(dto.getDataPacote());
        List<ItemPacote> items = dto.getItems().stream()
                    .map(i -> {
                        ItemPacote item = new ItemPacote();                                                                         
                        Quadrinho quadrinho = quadrinhoRepository
                            .findById(i.getQuadrinho_id())                            
                            .orElseThrow(() -> 
                                new RuntimeException(
                                    "Quadrinho inexistente: " + i.getQuadrinho_id()));

                        item.setQuadrinho(quadrinho);
                        item.setValor(i.getValor());
                        item.setQuantidade(i.getQuantidade());
                        item.setPacote(pacote);                        
                        return item;
                    })
                    .collect(Collectors.toList());
        
        pacote.setItensPacote(items);
        return pacoteRepository.save(pacote);
    }
    // public boolean delete(Long id) {
    //     return false;
    // }
    // public Optional<Pacote> update(Long id, PacoteRequestUpdate dto) {
    //     return pacoteRepository.findById(id)
    //         .map(p -> pacoteRepository.save(p));

    // }
    public Optional<Pacote> findById(Long id) {
        return pacoteRepository.findById(id);
    }

    public List<Pacote> findAll() {
        return pacoteRepository.findAll();
    }

    public List<Pacote> findByStatus(PacoteStatus status) {        
        return pacoteRepository.findByStatus(status);        
    }    
}