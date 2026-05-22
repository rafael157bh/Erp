package com.dev.erp.repository;

import com.dev.erp.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
    long countByAtivoTrue();
    List<Produto> findByAtivoTrue();
}