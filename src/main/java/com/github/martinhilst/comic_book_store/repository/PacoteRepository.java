package com.github.martinhilst.comic_book_store.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.github.martinhilst.comic_book_store.model.Pacote;
import com.github.martinhilst.comic_book_store.model.PacoteStatus;

@Repository
public interface PacoteRepository extends JpaRepository<Pacote, Long>{

    // select p.* from pedido p where p.status = '?'
    public List<Pacote> findByStatus(PacoteStatus status);

}