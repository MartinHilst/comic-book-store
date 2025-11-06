package com.github.martinhilst.comic_book_store.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.github.martinhilst.comic_book_store.dto.quadrinho.QuadrinhoRequestCreate;
import com.github.martinhilst.comic_book_store.dto.quadrinho.QuadrinhoRequestUpdate;
import com.github.martinhilst.comic_book_store.dto.quadrinho.QuadrinhoResponse;
import com.github.martinhilst.comic_book_store.service.QuadrinhoService;

@RestController
@RequestMapping("/api/${api.version}/quadrinhos")
public class ControllerQuadrinho {

    @Autowired
    private QuadrinhoService quadrinhoService;

    @PostMapping
    public ResponseEntity<QuadrinhoResponse> create(
                                @RequestBody QuadrinhoRequestCreate dto) {                                    
        
        return ResponseEntity.status(201).body(
            new QuadrinhoResponse().toDto(
                quadrinhoService.createQuadrinho(dto)
            )
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        boolean result = quadrinhoService.deleteQuadrinho(id);

        if (result) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }     
    }

    @PutMapping("/{id}")
    public ResponseEntity<QuadrinhoResponse> 
            update(@PathVariable Long id, @RequestBody QuadrinhoRequestUpdate dto) {
        
        return quadrinhoService.updateQuadrinho(id, dto)
            .map(p-> new QuadrinhoResponse().toDto(p))
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/{id}")
    public ResponseEntity<QuadrinhoResponse> findById(@PathVariable Long id) {
        return quadrinhoService.getQuadrinhoById(id)
            .map(p-> new QuadrinhoResponse().toDto(p))
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());     
    }

    @GetMapping
    public ResponseEntity<List<QuadrinhoResponse>> findAll() {
        List<QuadrinhoResponse> response = 
            quadrinhoService.getAll().stream()
            .map(p-> new QuadrinhoResponse().toDto(p))
            .collect(Collectors.toList()); 
        return ResponseEntity.ok(response);
    }
}