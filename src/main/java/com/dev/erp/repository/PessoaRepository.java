package com.dev.erp.repository;

import com.dev.erp.model.Pessoa;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PessoaRepository extends JpaRepository<Pessoa, Long> {
    long countByTipo(String tipo);
    List<Pessoa> findByTipo(String tipo);
}