package com.github.martinhilst.comic_book_store.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.github.martinhilst.comic_book_store.dto.pacote.PacoteRequestCreate;
import com.github.martinhilst.comic_book_store.dto.pacote.PacoteResponse;
import com.github.martinhilst.comic_book_store.model.PacoteStatus;
import com.github.martinhilst.comic_book_store.service.PacoteService;

@RestController
@RequestMapping("/api/${api.version}/pacotes")
public class ControllerPacote {

    @Autowired
    private PacoteService pacoteService;

    @PostMapping
    public ResponseEntity<PacoteResponse> create(
                                @RequestBody PacoteRequestCreate dto) {          
        return ResponseEntity
            .status(201)
            .body(new PacoteResponse().toDto(pacoteService.create(dto)));
    }

    @GetMapping("{id}")
    public ResponseEntity<PacoteResponse> findById(@PathVariable Long id){
        return pacoteService.findById(id)
            .map(pacote -> ResponseEntity.ok(new PacoteResponse().toDto(pacote)))
            .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping()
    public ResponseEntity<List<PacoteResponse>> listAll(){
	    return ResponseEntity.ok(pacoteService.findAll().stream()
            .map(pacote -> new PacoteResponse().toDto(pacote))
            .collect(Collectors.toList()));
    }

    // Query Parameter /pacotes/query?status=CANCELADO
    @GetMapping("query")
    public ResponseEntity<List<PacoteResponse>> findByValue(PacoteStatus status){
	    return ResponseEntity.ok(pacoteService.findByStatus(status).stream()
            .map(pacote -> new PacoteResponse().toDto(pacote))
            .collect(Collectors.toList()));
    }
}