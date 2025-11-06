package com.github.martinhilst.comic_book_store.service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.github.martinhilst.comic_book_store.dto.quadrinho.QuadrinhoRequestCreate;
import com.github.martinhilst.comic_book_store.dto.quadrinho.QuadrinhoRequestUpdate;
import com.github.martinhilst.comic_book_store.model.Quadrinho;
import com.github.martinhilst.comic_book_store.repository.QuadrinhoRepository;

@Service
public class QuadrinhoService {
    
    @Autowired
    private QuadrinhoRepository quadrinhoRepository;

    public Quadrinho createQuadrinho(QuadrinhoRequestCreate dto) {
        return quadrinhoRepository.save(dto.toModel());
    }

    public Optional<Quadrinho> updateQuadrinho(
            Long id, QuadrinhoRequestUpdate dto) {

        return quadrinhoRepository.findById(id)
            .map(p -> quadrinhoRepository.save(dto.toModel(p)));
    }

    public Optional<Quadrinho> getQuadrinhoById(Long id) {        
        return quadrinhoRepository.findById(id);
    }

    public List<Quadrinho> getAll() {
        return quadrinhoRepository.findAll();
    }

    public boolean deleteQuadrinho(Long id) { 
        if (quadrinhoRepository.existsById(id)) {
            quadrinhoRepository.deleteById(id);
            return true;
        }

        return false;     
    }
}