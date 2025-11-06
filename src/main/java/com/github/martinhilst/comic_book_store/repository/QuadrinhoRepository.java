package com.github.martinhilst.comic_book_store.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.github.martinhilst.comic_book_store.model.Quadrinho;

@Repository
public interface QuadrinhoRepository 
        extends JpaRepository<Quadrinho, Long> {
}